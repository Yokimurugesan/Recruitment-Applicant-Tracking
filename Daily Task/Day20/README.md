# Day20 - Joins and Aggregations

## Objective
Practice SQL joins and aggregate functions using a sample e-commerce database.

## Topics Covered
- INNER JOIN
- LEFT JOIN
- RIGHT JOIN
- FULL OUTER JOIN emulation using UNION
- SELF JOIN
- GROUP BY
- HAVING
- COUNT, SUM, AVG, MIN, MAX
- WHERE vs HAVING
- UNION vs UNION ALL
- Avoiding duplicate rows in joins

## Database
Database name: day20_ecommerce

## Tables
1. customers
2. orders
3. categories
4. suppliers
5. products
6. order_items
7. employees

## Sample Data
- 6 customers
- 6 orders
- 4 categories
- 5 suppliers
- 8 products
- 10 order items
- 5 employees

## Practice Questions
Completed 10 business reporting queries:
1. Customers and their orders.
2. Customers without orders.
3. Revenue per category.
4. Categories with average product price above 2000.
5. Products with categories.
6. Products with suppliers.
7. Full product and supplier list using UNION.
8. Order count per customer.
9. Revenue per customer.
10. Employee-manager pairs using SELF JOIN.

## Files
- Practice/schema.sql - Database and table creation.
- Practice/seed.sql - Sample data.
- Practice/joins.sql - Join and aggregation queries.
- learning-notes.md - Concepts and learning summary.

## Verification
All practice queries executed successfully in MySQL Workbench.
Important row counts and reporting results were verified.

## Learning Outcome
Learned how to combine related tables, summarize business data, filter grouped results, and avoid duplicate rows in SQL reports.
