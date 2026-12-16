# Assignment 6 - Architecture Explanation

## Layered architecture

1. **Controller** (`StudentController`): exposes REST endpoints, receives requests, applies `@Valid`, and returns HTTP responses. It contains no database logic.
2. **Service** (`StudentService`): applies business rules, normalizes values, checks duplicate emails, and coordinates repository operations.
3. **Repository** (`StudentRepository`): extends Spring Data JPA `JpaRepository` for persistence operations.
4. **Entity** (`Student`): maps student data to the `students` database table.
5. **DTOs** (`StudentRequest`, `StudentPatchRequest`, `StudentResponse`): define API input/output contracts and keep JPA entities out of the API.
6. **Exception handling** (`GlobalExceptionHandler`): converts validation, not-found, duplicate-email, and unexpected exceptions into consistent ProblemDetail responses.
7. **OpenAPI configuration** (`OpenApiConfig`): defines API metadata. Controller annotations document operations, examples, and response codes.

## Request flow

Client -> StudentController -> StudentService -> StudentRepository -> H2 Database

Responses return through the service and controller using `StudentResponse`.

## Design decisions
- Constructor injection is used.
- Spring Data JPA handles persistence.
- DTOs separate API contracts from database entities.
- `@Valid` and Jakarta constraints reject invalid input.
- PATCH updates only supplied non-null fields.
- Email uniqueness is checked by the service and enforced by a database unique constraint.
- H2 allows local execution without installing a separate database server.
