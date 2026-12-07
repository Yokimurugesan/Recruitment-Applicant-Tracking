USE day19_crud_practice;

-- 1. Display all employees
SELECT * FROM employees;

-- 2. Employees earning more than 50000
SELECT * FROM employees
WHERE salary > 50000;

-- 3. Employees earning between 40000 and 60000
SELECT * FROM employees
WHERE salary BETWEEN 40000 AND 60000;

-- 4. Employees whose first name starts with A
SELECT * FROM employees
WHERE first_name LIKE 'A%';

-- 5. Employees belonging to departments 1, 3, or 5
SELECT * FROM employees
WHERE department_id IN (1, 3, 5);

-- 6. Employees hired after 2022-01-01
SELECT * FROM employees
WHERE hire_date > '2022-01-01';

-- 7. Employees whose salary is below 40000
SELECT * FROM employees
WHERE salary < 40000;

-- 8. Employees whose last name contains the letter K
SELECT * FROM employees
WHERE last_name LIKE '%K%';

-- 9. Employees without a department
SELECT * FROM employees
WHERE department_id IS NULL;

-- 10. Display employees in descending salary order
SELECT * FROM employees
ORDER BY salary DESC;

-- 11. Display the five highest-paid employees
SELECT * FROM employees
ORDER BY salary DESC
LIMIT 5;

-- 12. Display active employees earning at least 50000
SELECT * FROM employees
WHERE is_active = TRUE AND salary >= 50000
ORDER BY salary DESC;
