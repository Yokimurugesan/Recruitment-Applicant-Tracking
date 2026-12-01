# Day 10 — Memory Management

## Objective
Understand Java's stack and heap, object reachability, garbage collection basics and common memory pitfalls through experiments.

## Topics
- Stack frames and heap objects
- Object reachability
- Young and old generations; minor and major GC concepts
- Growing static collections
- Unclosed resources
- String concatenation in loops
- Integer cache behavior

## Hands-on Task: Memory Lab
Perform and record these experiments:
1. Trigger and compare `StackOverflowError` using different `-Xss` settings.
2. Explore `OutOfMemoryError` with a constrained heap (for example, `-Xmx64m`).
3. Compare repeated `String +=` and `StringBuilder` operations.
4. Observe GC logs with `-Xlog:gc`.
5. Demonstrate the Integer cache `==` pitfall and explain why value comparison is different.

Record the setup, observations and explanation for each experiment.

## Project Task
Review the project for memory pitfalls and draw a stack/heap diagram for one business method.

## Deliverables
- Memory experiment table
- Project review notes
- Stack/heap diagram

## Completion Criteria
- All five experiments are explained in your own words
- Observations are recorded rather than simply copying expected results
