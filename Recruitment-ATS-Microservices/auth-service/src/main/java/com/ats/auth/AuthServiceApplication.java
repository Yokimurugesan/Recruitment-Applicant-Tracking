package com.ats.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;

@SpringBootApplication(
        exclude = UserDetailsServiceAutoConfiguration.class
)
public class AuthServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuthServiceApplication.class, args);

        System.out.println("----------------------------------------");
        System.out.println("AUTH SERVICE STARTED SUCCESSFULLY");
        System.out.println("Swagger UI: http://localhost:8081/swagger-ui/index.html");
        System.out.println("OpenAPI JSON: http://localhost:8081/v3/api-docs");
        System.out.println("----------------------------------------");
    }
}