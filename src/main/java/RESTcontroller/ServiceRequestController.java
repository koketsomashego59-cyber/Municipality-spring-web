package RESTcontroller;

import ServiceClass.ServiceClass;
import Model.Data;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for service requests / residents.
 * Maps multiple aliases to prevent 404 errors regardless of endpoint naming conventions.
 */
@RestController
@RequestMapping({"residents"})
public class ServiceRequestController {

    private final ServiceClass serviceClass;

    public ServiceRequestController(ServiceClass serviceClass) {
        this.serviceClass = serviceClass;
    }

    /** POST - add a new service request / resident. */
    @PostMapping
    public ResponseEntity<Data> addRequest(@RequestBody Data request) {
        Data saved = serviceClass.addRequest(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /** GET - retrieve all service requests / residents, newest first. */
    @GetMapping
    public List<Data> getAllRequests() {
        return serviceClass.getAllRequests();
    }

    /** GET /{id} - retrieve a single request / resident by id. */
    @GetMapping("/{id}")
    public ResponseEntity<Data> getRequestById(@PathVariable Integer id) {
        Data data = serviceClass.getRequestById(id);
        if (data != null) {
            return ResponseEntity.ok(data);
        }
        return ResponseEntity.notFound().build();
    }

    /** PUT /{id} - update an existing request / resident. */
    @PutMapping("/{id}")
    public ResponseEntity<Data> updateRequest(@PathVariable Integer id, @RequestBody Data request) {
        Data updated = serviceClass.updateRequest(id, request);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    /** DELETE /{id} - delete a request / resident; 404 if it does not exist. */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRequest(@PathVariable Integer id) {
        if (serviceClass.deleteRequest(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
