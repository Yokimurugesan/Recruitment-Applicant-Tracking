# Day14 – Streams API

## Overview

This project demonstrates Java Stream API concepts through a Sales Analytics application that processes 1,000 sample orders.

## Features

- Revenue calculation by product category.
- Top 3 customers based on spending.
- Order partitioning by delivery status.
- Average basket size calculation.
- Unique product list generation.
- Total revenue calculation.
- Sequential and parallel stream performance comparison.

## Concepts Covered

- Stream creation
- Intermediate operations: filter, map, flatMap, sorted, distinct, limit
- Terminal operations: collect, reduce, count, anyMatch, forEach
- Collectors API:
  - groupingBy
  - partitioningBy
  - toMap
  - joining
  - summarizingDouble
- Stream laziness
- Sequential and parallel streams
- Method references and lambda expressions

## Project Structure

```text
Day14/
├── src/
│   └── streams/
│       └── SalesAnalytics.java
├── README.md
└── .gitignore
```

## Run Instructions

```powershell
javac -d out src\streams\SalesAnalytics.java
java -cp out streams.SalesAnalytics
```

## Testing

Successfully tested with 1,000 orders.

- Total revenue: Rs.4,375,000
- Average basket size: 2.0
- Delivered orders: 333
- Sequential and parallel results match.

## Status

Completed and tested.
