# Student Management REST API (Assignment 6)

Spring Boot 3 REST service for managing student records with layered architecture, Bean Validation, centralized `@RestControllerAdvice` error handling, and OpenAPI (Swagger UI) documentation.

## Prerequisites
- Java 17 or higher
- Maven 3.8 or higher

## How to Run
```bash
mvn spring-boot:run
```

## Useful URLs
- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- H2 Console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:studentdb`, User: `sa`, Password: empty)
