# Day 4 — OOP Concepts + IDE & Debugging

## Objective
Apply object-oriented principles to a small banking model and use an IDE debugger to investigate and fix a bug.

## Topics
- Classes, fields, methods and constructors
- `this`, `super` and constructor chaining (`this()`)
- Encapsulation and access modifiers
- `static` versus instance members
- Packages
- Debugging: breakpoints, conditional breakpoints, logpoints, step in/over/out, watches, call stack and hot code replace

## Hands-on Task: `BankAccount`
Create a class with private fields, a static account counter and three chained constructors. Implement validated deposit and withdrawal methods. Override `equals()` and `hashCode()`.

Organize code into `model`, `service` and `app` packages. Investigate a planted withdrawal bug with a conditional breakpoint and watch expression; fix it and verify the fix.

## Project Task
Create model classes for the project's three main entities.

## Deliverables
- BankAccount implementation
- Entity classes
- UML sketch
- Debugging evidence

## Completion Criteria
- Fields are private
- The planted bug is identified and fixed using the debugger, not just print statements
