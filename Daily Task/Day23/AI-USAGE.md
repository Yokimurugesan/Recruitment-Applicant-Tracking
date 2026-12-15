# Day 23 – AI Usage and Validation Log

## Objective
Use GitHub Copilot to generate Java Stream pipelines and SQL reports, then validate the output against known expected results.

## 1. Java Stream Validation

### Pipeline 1 – Count completed orders
- Requirement: Count orders with status `COMPLETED`.
- Expected result: 5.
- Validation: Compared the generated result with the sample dataset.

### Pipeline 2 – Calculate category revenue
- Requirement: Calculate completed revenue grouped by category.
- Expected results:
  - Electronics: 2200
  - Books: 1200
  - Clothing: 1500.
- Correction 1: Ensure pending orders are filtered out before calculating revenue.

### Pipeline 3 – Filter high-value completed orders
- Requirement: Find completed orders with amount greater than or equal to 1000.
- Expected result: 3.
- Correction 2: Use `>= 1000`, not `> 1000`, because the order worth exactly 1000 must be included.

## 2. SQL Report Validation

### Report 1 – Revenue by category
- Expected: Electronics 2200, Books 1200, Clothing 1500.
- Validation: Compare grouped totals with the Java dataset.

### Report 2 – Completed orders by customer
- Requirement: Count completed orders for each customer.
- Validation: Check join conditions and exclude non-completed orders.

### Report 3 – Categories with revenue above 1000
- Requirement: Group revenue by category and filter using `HAVING`.
- Correction 3: Use `HAVING SUM(amount) > 1000` instead of `WHERE SUM(amount) > 1000`.

### SQL correction 4
- Ensure the join uses the correct key between orders and order items. An incorrect join can duplicate rows and inflate revenue.

## 3. Validation Principles
- Verify every generated result against known expected values.
- Check filters, collectors, joins, and aggregation logic.
- Do not trust AI-generated code without testing.
- Correct errors before integrating generated code into a project.

## Conclusion
AI tools accelerate development, but generated code must be tested and reviewed before use.