# Day 6 — Exception Handling + AI-assisted Debugging

## Objective
Handle failures intentionally with Java exceptions and critically evaluate AI explanations of stack traces.

## Topics
- `try`, `catch`, `finally`
- `throw` versus `throws`
- Checked and unchecked exceptions
- Custom exceptions
- Multi-catch and exception chaining
- `finally` semantics
- Reading stack traces
- Using Copilot Chat for debugging assistance and verifying its suggestions

## Hands-on Task: Order Processor
Create an order processor using a checked `InsufficientStockException` and an unchecked `InvalidQuantityException`. Demonstrate exception chaining, multi-catch and a `finally` audit message.

Paste two stack traces into Copilot Chat, record its explanation and verify which parts are correct.

## Project Task
Add an exception package to the project and enforce two business rules. Ensure the console menu recovers after an error.

## Deliverables
- Order Processor
- Custom exception classes
- AI stack-trace analysis notes

## Completion Criteria
- No empty catch blocks
- Original cause is preserved when chaining
- AI explanations are checked against the actual code and stack trace
