# Day20 - Joins and Aggregations

## 1. SQL Joins

Joins combine rows from multiple tables using related columns.

### INNER JOIN
Returns only matching records from both tables.

### LEFT JOIN
Returns all records from the left table and matching records from the right table. Unmatched right-side values are NULL.

### RIGHT JOIN
Returns all records from the right table and matching records from the left table.

### FULL OUTER JOIN
Returns matching and non-matching records from both tables.
MySQL does not directly support FULL OUTER JOIN. It can be emulated using LEFT JOIN, RIGHT JOIN, and UNION.

### SELF JOIN
Joins a table with itself. Useful for employee-manager relationships.

## 2. Aggregate Functions

- COUNT(*) - Counts all rows.
- COUNT(column) - Counts non-NULL values in a column.
- SUM(column) - Calculates the total.
- AVG(column) - Calculates the average.
- MIN(column) - Finds the minimum value.
- MAX(column) - Finds the maximum value.

## 3. GROUP BY

GROUP BY groups rows with the same values so aggregate functions can calculate results for each group.

Example:
SELECT department_id, COUNT(*)
FROM employees
GROUP BY department_id;

## 4. HAVING vs WHERE

- WHERE filters individual rows before grouping.
- HAVING filters groups after GROUP BY.

Example:
SELECT category_id, AVG(price)
FROM products
GROUP BY category_id
HAVING AVG(price) > 2000;

## 5. UNION

UNION combines the results of two SELECT statements and removes duplicate rows.

UNION ALL combines results without removing duplicates.

## 6. Avoiding Duplicate Rows

Joining one-to-many relationships can produce multiple rows for a parent record.

Use correct join conditions and aggregate at the correct level.

For example, an order containing multiple products produces multiple order-item rows.

## 7. Business Reporting Practice

Completed reports:
1. Customers and their orders.
2. Customers who have never placed an order.
3. Revenue per product category.
4. Categories with average product price above 2000.
5. Products with their categories.
6. Products with their suppliers.
7. Full product and supplier list using UNION.
8. Order count per customer.
9. Revenue per customer.
10. Employee-manager relationships using SELF JOIN.

## Learning Outcome

Practiced INNER JOIN, LEFT JOIN, RIGHT JOIN, SELF JOIN, FULL OUTER JOIN emulation, GROUP BY, HAVING, aggregate functions, and UNION using a MySQL e-commerce database.
