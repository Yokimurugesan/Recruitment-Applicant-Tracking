# Day 27 – REST Design Principles

## 1. Objective

Understand REST API design principles, HTTP methods, status codes, resource naming, idempotency, statelessness, and HATEOAS.

## 2. REST Design Principles

### 2.1 Resource-Based URLs

- URLs should represent resources, not actions.
- Use nouns instead of verbs.
- Prefer plural resource names.
- Use nested URLs when resources have a clear relationship.
- Use API versioning when introducing major changes.

Examples:

| Bad URL | Correct URL |
|---|---|
| `/getJobs` | `/api/v1/jobs` |
| `/createJob` | `/api/v1/jobs` |
| `/deleteJob?id=5` | `/api/v1/jobs/5` |
| `/updateJob/5` | `/api/v1/jobs/5` |
| `/getCandidates` | `/api/v1/candidates` |

### 2.2 HTTP Methods

| Method | Purpose | Safe? | Idempotent? |
|---|---|---|---|
| GET | Retrieve a resource | Yes | Yes |
| POST | Create a resource or process a request | No | No |
| PUT | Replace a resource | No | Yes |
| PATCH | Partially update a resource | No | Not necessarily |
| DELETE | Delete a resource | No | Yes |

**Safe:** The request does not intend to change server state.

**Idempotent:** Repeating the same request has the same intended effect on server state as making it once.

### 2.3 HTTP Status Codes

| Status | Meaning | Example |
|---|---|---|
| 200 OK | Request successful | Fetch or update a job |
| 201 Created | Resource created | Create a new job |
| 204 No Content | Successful request with no response body | Delete a job |
| 400 Bad Request | Invalid request data | Malformed JSON |
| 401 Unauthorized | Authentication required or invalid | Missing or invalid token |
| 403 Forbidden | User is not allowed to perform the action | Candidate tries an admin-only operation |
| 404 Not Found | Resource does not exist | Job ID not found |
| 409 Conflict | Conflict with the current resource state | Duplicate resource |
| 422 Unprocessable Content | Request is syntactically valid but semantically invalid | Invalid business data |
| 500 Internal Server Error | Unexpected server error | Unhandled server exception |

### 2.4 Idempotency

An operation is idempotent when repeating the same request does not create additional changes beyond the first successful request.

Examples:
- GET: Repeated requests retrieve the resource without changing it.
- PUT: Replacing a job with the same data repeatedly produces the same final state.
- DELETE: Deleting an already deleted resource does not cause an additional deletion.
- POST: Repeated creation requests may create multiple resources.

### 2.5 Statelessness

REST APIs should be stateless.

- Each request must contain the information required to process it.
- The server should not depend on stored client session state between requests.
- Authentication information can be sent through an Authorization header.
- Statelessness makes APIs easier to scale and manage.

### 2.6 HATEOAS Awareness

HATEOAS stands for Hypermedia as the Engine of Application State.

An API response can include links that help clients discover related actions.

Example:

```json
{
  "id": 1,
  "title": "Java Developer",
  "status": "OPEN",
  "_links": {
    "self": "/api/v1/jobs/1",
    "allJobs": "/api/v1/jobs"
  }
}
```

HATEOAS helps clients discover available navigation links from API responses.

## 3. School Library REST API Design

The main resources are Books, Members, and Loans.

| Resource | HTTP Method | URL | Purpose | Status Code |
|---|---|---|---|---|
| Books | GET | `/api/v1/books` | Get all books | 200 |
| Books | GET | `/api/v1/books/1` | Get a book by ID | 200, 404 |
| Books | POST | `/api/v1/books` | Add a book | 201, 400 |
| Books | PUT | `/api/v1/books/1` | Replace book details | 200, 404, 400 |
| Books | PATCH | `/api/v1/books/1` | Update selected book details | 200, 404, 400 |
| Books | DELETE | `/api/v1/books/1` | Delete a book | 204, 404 |
| Members | GET | `/api/v1/members` | Get all members | 200 |
| Members | POST | `/api/v1/members` | Register a member | 201, 400 |
| Members | GET | `/api/v1/members/1` | Get member details | 200, 404 |
| Loans | POST | `/api/v1/loans` | Borrow a book | 201, 404, 409 |
| Loans | GET | `/api/v1/loans/1` | Get loan details | 200, 404 |
| Loans | DELETE | `/api/v1/loans/1` | Cancel a loan, if permitted | 204, 404 |

### Example: Create a Book

Request:

```http
POST /api/v1/books
Content-Type: application/json
```

```json
{
  "title": "Java Programming",
  "author": "James Gosling",
  "isbn": "9781234567890"
}
```

Response: `201 Created`

```json
{
  "id": 1,
  "title": "Java Programming",
  "author": "James Gosling",
  "isbn": "9781234567890"
}
```

## 4. Critique of 10 Badly Designed Endpoints

| No. | Bad Endpoint | Problem | Correct Design |
|---|---|---|---|
| 1 | `GET /deleteBook?id=5` | Uses GET for deletion | `DELETE /api/v1/books/5` |
| 2 | `GET /getBooks` | Uses an action in URL | `GET /api/v1/books` |
| 3 | `POST /createStudent` | Uses an action in URL | `POST /api/v1/students` |
| 4 | `GET /updateBook/5` | GET should not update data | `PUT /api/v1/books/5` |
| 5 | `POST /getStudent/10` | Uses POST for simple retrieval | `GET /api/v1/students/10` |
| 6 | `DELETE /removeAllBooks` | Uses action-based naming and unclear scope | `DELETE /api/v1/books` |
| 7 | `GET /book?id=5` | Singular resource and query for a single item | `GET /api/v1/books/5` |
| 8 | `POST /books/5/updatePrice` | Uses action-oriented URL | `PATCH /api/v1/books/5` |
| 9 | `GET /students/5/delete` | Uses GET and action in URL | `DELETE /api/v1/students/5` |
| 10 | `GET /api/books` | No explicit versioning | `GET /api/v1/books` |

## 5. Job Service API Design Table

The following design documents the existing Job Service CRUD API. The `/api/v1` prefix is a proposed versioned naming convention for the design; the existing implementation currently uses `/api/jobs`.

| Resource | Method | URL | Request | Response | Status Codes |
|---|---|---|---|---|---|
| Jobs | POST | `/api/v1/jobs` | Job JSON | Created job details | 201, 400 |
| Jobs | GET | `/api/v1/jobs` | No body | List of jobs | 200 |
| Job | GET | `/api/v1/jobs/{id}` | Job ID | Job details | 200, 404 |
| Job | PUT | `/api/v1/jobs/{id}` | Complete updated job JSON | Updated job details | 200, 400, 404 |
| Job | PATCH | `/api/v1/jobs/{id}` | Partial job JSON | Updated job details | Proposed; not implemented |
| Job | DELETE | `/api/v1/jobs/{id}` | Job ID | Empty response | 204, 404 |

### Job JSON Request Example

```json
{
  "title": "Java Backend Developer",
  "description": "Looking for a Java developer with Spring Boot knowledge.",
  "location": "Bangalore",
  "employmentType": "FULL_TIME",
  "salaryMin": 400000,
  "salaryMax": 800000,
  "status": "OPEN"
}
```

### Job JSON Response Example

```json
{
  "id": 1,
  "title": "Java Backend Developer",
  "description": "Looking for a Java developer with Spring Boot knowledge.",
  "location": "Bangalore",
  "employmentType": "FULL_TIME",
  "salaryMin": 400000,
  "salaryMax": 800000,
  "status": "OPEN",
  "createdAt": "2026-12-16T10:00:00",
  "updatedAt": "2026-12-16T10:00:00"
}
```

### Job Service Design Observations

1. Resource names use nouns.
2. Collection URLs use plural names.
3. GET retrieves job information.
4. POST creates a new job.
5. PUT replaces job information.
6. DELETE removes a job.
7. A missing job should return 404.
8. A successful creation should return 201.
9. A successful deletion should return 204 without a response body.
10. API versioning is recommended for future API evolution.

## 6. Conclusion

REST API design uses resource-based URLs, appropriate HTTP methods, standard status codes, idempotency, and stateless communication. Following these principles makes APIs consistent, understandable, maintainable, and easier for clients to use.

**Day 27 Deliverable:** API design table and REST design principles documentation.