
## Day30 - Validation and Error Handling

### Implemented Features

- Bean Validation using `@NotBlank`, `@Size`, `@Positive`, and `@Pattern`.
- Custom `@ValidIsbn` annotation with ISBN-10 and ISBN-13 checksum validation.
- Validation applied to POST, PUT, and PATCH request DTOs using `@Valid`.
- Global exception handling using `@RestControllerAdvice`.
- RFC 7807 error responses using Spring `ProblemDetail`.
- Field-level validation errors included in the response.
- Handles malformed JSON/XML and application exceptions with appropriate HTTP status codes.

### Validation Test Results

| Test | Expected Result | Status |
|---|---|---|
| Invalid ISBN | HTTP 400 | Passed |
| Negative author ID | HTTP 400 | Passed |
| Blank PATCH title | HTTP 400 | Passed |
| Valid book creation | Successful response | Passed |

### Error Response Samples

See [error-response-samples.md](error-response-samples.md).
