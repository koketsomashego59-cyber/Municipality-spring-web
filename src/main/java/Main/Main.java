package Main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"Main", "config", "Controller", "exception", "JDBC", "Model", "RepositoryInterface", "RESTcontroller", "ServiceClass", "View"})
@EnableJpaRepositories(basePackages = "RepositoryInterface")
@EntityScan(basePackages = "Model")
@ServletComponentScan(basePackages = "Controller")
public class Main extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(Main.class);
    }

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(Main.class);
        boolean openBrowser = !"false".equalsIgnoreCase(System.getenv("APP_OPEN_BROWSER"));
        app.setHeadless(!openBrowser);
        app.run(args);
      
    }
}
