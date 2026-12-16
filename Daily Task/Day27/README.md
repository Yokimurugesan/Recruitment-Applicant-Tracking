# Day 27 – REST Design Principles

## Objective
To understand REST API design principles, HTTP methods, status codes, resource naming, idempotency, statelessness, and HATEOAS.

## Topics Covered
- REST resource-based URL design
- HTTP methods: GET, POST, PUT, PATCH, DELETE
- Safe and idempotent methods
- HTTP status codes: 200, 201, 204, 400, 401, 403, 404, 409, 422, 500
- Resource naming using plural nouns
- Nested resources and API versioning
- Stateless communication
- HATEOAS awareness

## Practical Tasks Completed

### 1. School Library API Design
Designed REST endpoints for:
- Books
- Members
- Loans

Documented HTTP methods, URLs, purposes, and expected status codes.

### 2. REST Endpoint Review
Reviewed 10 badly designed REST endpoints and corrected them using resource-based URLs and appropriate HTTP methods.

### 3. Job Service API Design
Created a complete API design table for the existing Job Service, documenting:
- Resource names
- HTTP methods
- Endpoint URLs
- Request formats
- Response formats
- Expected HTTP status codes

Also identified API versioning and PATCH as recommended design improvements.

## Deliverable

`REST-Design-Principles.md`

Contains the REST principles, School Library API design, endpoint corrections, and Job Service API design table.

## Learning Outcome
Understood how to design consistent REST APIs using appropriate resource names, HTTP methods, status codes, idempotency, and stateless communication.

**Git Tag:** `day-27-rest-design-principles`