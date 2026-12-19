package config;

import JDBC.municipalSystem;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;

/**
 * Connects Spring Boot's configured DataSource (MySQL or H2) to the legacy JDBC helper.
 */
@Component
@Lazy(false)
public class JdbcDataSourceBridge {

    private final DataSource dataSource;

    public JdbcDataSourceBridge(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @PostConstruct
    public void register() {
        municipalSystem.setDataSource(dataSource);
    }
}
