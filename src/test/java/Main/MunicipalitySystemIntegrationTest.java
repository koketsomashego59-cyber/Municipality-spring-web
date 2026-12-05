package Main;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.TestPropertySource;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:municipalsystem_test;MODE=MySQL;DATABASE_TO_LOWER=TRUE;CASE_INSENSITIVE_IDENTIFIERS=TRUE;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "app.open-browser=false"
})
class MunicipalitySystemIntegrationTest {

    @LocalServerPort
    private int port;

    private RestClient client() {
        return RestClient.create("http://localhost:" + port);
    }

    @Test
    void restApiAndServletJdbcWorkEndToEnd() {
        RestClient rest = client();

        // 1. Create via REST API
        Map<String, Object> payload = Map.of(
                "citizenFirstName", "Nico",
                "citizenLastName", "Mashego",
                "requestType", "Property Rates",
                "description", "Integration test request"
        );
        ResponseEntity<Map> created = rest.post()
                .uri("/residents")
                .contentType(MediaType.APPLICATION_JSON)
                .body(payload)
                .retrieve()
                .toEntity(Map.class);
        assertEquals(HttpStatus.CREATED, created.getStatusCode());
        assertNotNull(created.getBody());
        Integer id = (Integer) created.getBody().get("requestId");
        assertNotNull(id);

        // 2. Read via REST API
        List<?> all = rest.get().uri("/residents").retrieve().body(List.class);
        assertNotNull(all);
        assertFalse(all.isEmpty());

        // 3. Submit via Servlet/JDBC form POST and verify it appears in GET /LogRequestServlet
        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("citizenFirstName", "Sarah");
        form.add("citizenLastName", "Jenkins");
        form.add("requestType", "Infrastructure");
        form.add("description", "Streetlight outage");
        form.add("status", "Pending");

        ResponseEntity<String> formResp = rest.post()
                .uri("/LogRequestServlet")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(form)
                .retrieve()
                .toEntity(String.class);
        assertTrue(formResp.getStatusCode().is2xxSuccessful() || formResp.getStatusCode().is3xxRedirection());

        String listPage = rest.get().uri("/LogRequestServlet").retrieve().body(String.class);
        assertNotNull(listPage);
        assertTrue(listPage.contains("Sarah"));
        assertTrue(listPage.contains("Nico"));

        // 4. Delete via REST API
        ResponseEntity<Void> deleted = rest.delete()
                .uri("/residents/" + id)
                .retrieve()
                .toBodilessEntity();
        assertEquals(HttpStatus.NO_CONTENT, deleted.getStatusCode());
    }
}
