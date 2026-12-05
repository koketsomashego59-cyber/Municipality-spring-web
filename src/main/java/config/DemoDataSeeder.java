package config;

import Model.Data;
import RepositoryInterface.ServiceRequestRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Seeds sample resident requests on startup when running with the embedded H2 demo profile
 * and the residents table is empty.
 */
@Component
@Profile("h2")
public class DemoDataSeeder implements ApplicationRunner {

    private final ServiceRequestRepository repository;

    public DemoDataSeeder(ServiceRequestRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (repository.count() > 0) {
            return;
        }
        repository.saveAll(List.of(
                new Data(null, "Thabo", "Mokoena", "Property Rates", "Rates account balance inquiry.", "In Progress"),
                new Data(null, "Sarah", "Jenkins", "Infrastructure", "Reporting cable theft.", "In Progress"),
                new Data(null, "Liam", "Naidoo", "Other", "Inquiring a statement please.", "Successful"),
                new Data(null, "Nico", "Mashego", "Property Rates", "Requesting proof of payment for rates and taxes", "Successful")
        ));
    }
}
