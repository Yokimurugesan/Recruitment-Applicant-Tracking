# Assignment 6 - Student Management REST API

## Overview
Spring Boot REST service for managing student records using layered architecture, Spring Data JPA, H2, Bean Validation, centralized exception handling, and OpenAPI.

## Technology
- Java 21
- Spring Boot 3.5.7
- Spring Web
- Spring Data JPA
- H2 in-memory database
- Jakarta Bean Validation
- springdoc-openapi / Swagger UI
- Maven

## Run
Prerequisites: JDK 21 and Maven.

```powershell
mvn clean test
mvn spring-boot:run
```

## URLs
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- H2 Console: http://localhost:8080/h2-console

H2 JDBC URL: `jdbc:h2:mem:studentsdb`  
Username: `sa`  
Password: leave blank.

## Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/students` | Create student |
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| PUT | `/api/students/{id}` | Replace student |
| PATCH | `/api/students/{id}` | Partially update student |
| DELETE | `/api/students/{id}` | Delete student |

## Example request

```json
{
  "name": "Arun Kumar",
  "email": "arun@example.com",
  "age": 21,
  "department": "Computer Science"
}
```

## Validation
- Name: required, 2-100 characters.
- Email: required, valid email format, unique.
- Age: between 16 and 100.
- Department: required, 2-80 characters.

## Error responses
- `400 Bad Request`: validation errors.
- `404 Not Found`: student ID does not exist.
- `409 Conflict`: email already exists.
- `500 Internal Server Error`: unexpected server error.

Errors use Spring `ProblemDetail` with field-level details for validation failures.

## Architecture
See `../documentation/architecture.md`.

## Postman
Import `../postman/Student-API.postman_collection.json`.
