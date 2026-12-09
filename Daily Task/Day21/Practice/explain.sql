USE day19_crud_practice;

-- ==========================================
-- QUERY 1: Department and salary filtering
-- ==========================================

-- BEFORE composite index
EXPLAIN
SELECT employee_id, first_name, salary
FROM employees
WHERE department_id = 1 AND salary >= 40000;

-- AFTER composite index
EXPLAIN
SELECT employee_id, first_name, salary
FROM employees
WHERE department_id = 1 AND salary >= 40000;


-- ==========================================
-- QUERY 2: Hire date filtering
-- ==========================================

-- BEFORE hire date index
EXPLAIN
SELECT employee_id, first_name, hire_date
FROM employees
WHERE hire_date BETWEEN '2022-01-01' AND '2024-12-31';

-- AFTER hire date index
EXPLAIN
SELECT employee_id, first_name, hire_date
FROM employees
WHERE hire_date BETWEEN '2022-01-01' AND '2024-12-31';

-- Note:
-- Run the BEFORE queries before creating their indexes
-- to reproduce the original execution plans.
-- The AFTER queries show the plans with indexes available.
