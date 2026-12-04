# Day 16 – Concurrency Essentials

## Overview
This task demonstrates Java concurrency concepts and how asynchronous execution improves performance by running multiple operations simultaneously.

## Concepts Covered

### 1. ExecutorService
- Manages a pool of worker threads.
- Executes multiple tasks concurrently.
- Uses `Callable` to return results.
- Uses `Future` to retrieve results.

### 2. CompletableFuture
- Supports asynchronous programming.
- `supplyAsync()` executes tasks asynchronously.
- `allOf()` waits for multiple asynchronous tasks.
- `thenApply()` transforms a result.
- `thenCombine()` combines two results.
- `exceptionally()` handles errors and provides fallback values.

## Daily Task – Price Aggregator

**File:** `src/concurrency/PriceAggregator.java`

The program simulates fetching prices from three suppliers using:

1. Sequential execution
2. ExecutorService with Callable and Future
3. CompletableFuture

It also demonstrates:
- Applying a 10% discount.
- Combining supplier prices.
- Handling supplier failure with a fallback value.

### Expected Outcome
Concurrent execution should take less time than sequential execution because supplier requests run simultaneously.

## ATS Project Integration

**Project:** Recruitment Applicant Tracking System

**File:** `Project/src/ats/service/RecruitmentService.java`

A parallel job availability check was implemented using `CompletableFuture`.

### Feature
- Checks the availability of multiple jobs concurrently.
- Uses `supplyAsync()` for asynchronous execution.
- Uses `allOf()` to wait for all checks.
- Displays each job's availability status.

### How to Test
Run the ATS application:

```bash
java -cp out ats.app.ATSApplication
```

Select menu option `12 – Check job availability (parallel)`.

### Sample Output

```text
--- Parallel Job Availability Check ---
Java Developer : Available
Backend Developer : Available
Data Analyst : Available
```

## Key Learning
Concurrency allows independent tasks to execute simultaneously, reducing overall execution time and improving application responsiveness.