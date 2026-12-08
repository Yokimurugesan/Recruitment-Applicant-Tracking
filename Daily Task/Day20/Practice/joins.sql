USE day20_ecommerce;

-- 1. Display all customers and their orders
SELECT c.customer_name, o.order_id, o.order_date
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id;

-- 2. Find customers who have never placed an order
SELECT c.customer_id, c.customer_name
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;

-- 3. Calculate revenue per product category
SELECT c.category_name,
       SUM(oi.quantity * oi.unit_price) AS total_revenue
FROM categories c
INNER JOIN products p
ON c.category_id = p.category_id
INNER JOIN order_items oi
ON p.product_id = oi.product_id
GROUP BY c.category_id, c.category_name;

-- 4. Categories with average product price above 2000
SELECT c.category_name,
       AVG(p.price) AS average_price
FROM categories c
INNER JOIN products p
ON c.category_id = p.category_id
GROUP BY c.category_id, c.category_name
HAVING AVG(p.price) > 2000;

-- 5. Display every product with its category
SELECT p.product_name, c.category_name
FROM products p
LEFT JOIN categories c
ON p.category_id = c.category_id;

-- 6. Display every product with its supplier
SELECT p.product_name, s.supplier_name
FROM products p
LEFT JOIN suppliers s
ON p.supplier_id = s.supplier_id;

-- 7. FULL OUTER JOIN emulation using UNION
SELECT p.product_name, s.supplier_name
FROM products p
LEFT JOIN suppliers s
ON p.supplier_id = s.supplier_id

UNION

SELECT p.product_name, s.supplier_name
FROM products p
RIGHT JOIN suppliers s
ON p.supplier_id = s.supplier_id;

-- 8. Display customer order counts
SELECT c.customer_name,
       COUNT(o.order_id) AS total_orders
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name;

-- 9. Calculate total revenue per customer
SELECT c.customer_name,
       SUM(oi.quantity * oi.unit_price) AS total_revenue
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
INNER JOIN order_items oi
ON o.order_id = oi.order_id
GROUP BY c.customer_id, c.customer_name;

-- 10. Employee-manager self join will be added after
-- creating the employees table.

-- 10. Display employee-manager pairs using SELF JOIN
SELECT
    e.employee_name AS employee,
    e.job_title,
    m.employee_name AS manager
FROM employees e
LEFT JOIN employees m
ON e.manager_id = m.employee_id;
