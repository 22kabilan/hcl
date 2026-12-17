package com.example.studentservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI studentServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student Management REST API")
                        .version("1.0.0")
                        .description("RESTful API for managing student records with validation, centralized error handling, and OpenAPI documentation.")
                        .contact(new Contact()
                                .name("API Support")
                                .email("support@example.com")));
    }
}
