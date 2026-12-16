# Day30 - Validation and Error Handling

## 1. Invalid ISBN

HTTP Status: 400 Bad Request
Content-Type: application/problem+json

{
  "detail": "One or more fields contain invalid values.",
  "status": 400,
  "title": "Validation Failed",
  "errors": [
    {
      "message": "ISBN must be a valid ISBN-10 or ISBN-13.",
      "field": "isbn"
    }
  ]
}

## 2. Negative Author ID

HTTP Status: 400 Bad Request
Content-Type: application/problem+json

{
  "detail": "One or more fields contain invalid values.",
  "status": 400,
  "title": "Validation Failed",
  "errors": [
    {
      "message": "Author ID must be positive.",
      "field": "authorId"
    }
  ]
}

## 3. Blank PATCH Title

HTTP Status: 400 Bad Request
Content-Type: application/problem+json

{
  "detail": "One or more fields contain invalid values.",
  "status": 400,
  "title": "Validation Failed",
  "errors": [
    {
      "message": "Title cannot be blank.",
      "field": "title"
    }
  ]
}

## 4. Successful Book Creation

HTTP Status: 200 OK or 201 Created

{
  "id": 1,
  "title": "Java Programming",
  "author": "James Gosling",
  "authorId": 101,
  "isbn": "9780306406157",
  "category": "Programming"
}