# Day 29 - RESTful API Development (Part 2)

## Objective
Extend the Books REST API with content negotiation, partial updates, nested resources, and API versioning.

## Concepts Implemented

1. **Content Negotiation**
   - Supports JSON and XML responses using the Accept header.
   - Supports JSON and XML request bodies using Content-Type.
   - Uses produces and consumes mappings.

2. **PATCH - Partial Update**
   - Updates only the fields supplied in the request.
   - Preserves fields that are not included in the request.
   - Validates supplied values.

3. **Nested Resources**
   - Retrieves books belonging to a particular author.
   - Endpoint: GET /api/authors/{authorId}/books

4. **API Versioning**
   - Supports the original endpoint: /api/books
   - Supports versioned endpoint: /api/v1/books

## API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | /api/books | Get all books |
| GET | /api/books/{id} | Get a book by ID |
| POST | /api/books | Create a book |
| PUT | /api/books/{id} | Replace a book |
| PATCH | /api/books/{id} | Partially update a book |
| DELETE | /api/books/{id} | Delete a book |
| GET | /api/authors/{authorId}/books | Get books by author |
| GET | /api/v1/books | Get all books using API v1 |

## Testing

The following were tested successfully:

- Created a book using POST.
- Updated only the title using PATCH.
- Retrieved books using the nested author resource.
- Retrieved a book in XML format using the Accept header.
- Verified successful Maven build.

## Postman Collection

File: Books-API.postman_collection.json

The collection includes the original CRUD requests and the four additional Day29 requests.

## Important Note

The application currently uses in-memory storage. Book data is not retained after the application stops.

## Result

Successfully extended the Books API with content negotiation, PATCH updates, nested resources, and URL-based API versioning.