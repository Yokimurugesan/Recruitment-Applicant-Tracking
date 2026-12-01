# Day 9 — Generics

## Objective
Write reusable, type-safe Java code using generics, bounds, wildcards and resource management.

## Topics
- Generic classes and methods
- Bounded type parameters
- Wildcards: `? extends` and `? super` (PECS)
- Type erasure
- `try-with-resources`
- `AutoCloseable`

## Hands-on Task: Generic Toolkit
Implement `Pair<K,V>`, `Box<T extends Number>` and a generic `max()` method bounded by `Comparable`. Write wildcard methods that demonstrate PECS.

Read `products.csv` using `try-with-resources`. Create a custom `AutoCloseable` resource and demonstrate its close order.

## Project Task
Create a generic `CrudRepository<T, ID>` and reusable `InMemoryRepository`. Use the repository for entities and load seed data from CSV.

## Deliverables
- Generic Toolkit
- CSV reading example
- Generic repository implementation

## Completion Criteria
- No raw types
- No unchecked warnings in the intended implementation
