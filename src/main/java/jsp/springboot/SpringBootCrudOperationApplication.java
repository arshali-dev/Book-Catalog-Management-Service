package jsp.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Main class of Spring Boot application
// @SpringBootApplication = combination of:
// 1. @Configuration → defines configuration class
// 2. @EnableAutoConfiguration → auto configures Spring Boot
// 3. @ComponentScan → scans components (Controller, Service, Repository)

@SpringBootApplication
public class SpringBootCrudOperationApplication {
    public static void main(String[] args) {

        // Creates application context and starts embedded server (Tomcat)
        SpringApplication.run(SpringBootCrudOperationApplication.class, args);
    }
}