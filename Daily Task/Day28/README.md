# Day 28 – RESTful API Development Part 1

## Objective
Develop a RESTful Books API using Spring Boot with in-memory storage.

## Technologies
- Java 21
- Spring Boot
- Spring Web
- Maven
- Postman

## Features
- Create a book
- Retrieve all books
- Retrieve a book by ID
- Search books using query parameters
- Update book details
- Delete a book

## REST API Endpoints

| Method | Endpoint | Status |
|---|---|---|
| POST | /api/books | 201 Created |
| GET | /api/books | 200 OK |
| GET | /api/books/{id} | 200 OK |
| GET | /api/books?title=Java | 200 OK |
| PUT | /api/books/{id} | 200 OK |
| DELETE | /api/books/{id} | 204 No Content |

## Concepts Practiced
- @RestController
- @RequestMapping
- @GetMapping
- @PostMapping
- @PutMapping
- @DeleteMapping
- @PathVariable
- @RequestParam
- @RequestBody
- ResponseEntity
- DTO records
- In-memory storage
- Location response header

## Testing
Postman collection: Books-API.postman_collection.json

## Storage
Books are stored in memory. Data is cleared when the application restarts.

## Deliverables
- Books API implementation
- Postman collection
- API testing results

## Learning Outcome
Learned to build and test RESTful CRUD APIs using Spring Boot, DTOs, HTTP methods and appropriate status codes.

Git Tag: day-28-restful-api-development
