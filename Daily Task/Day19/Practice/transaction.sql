USE day19_crud_practice;

START TRANSACTION;

UPDATE employees
SET salary = 50000
WHERE employee_id = 101;

SELECT employee_id, first_name, salary
FROM employees
WHERE employee_id = 101;

ROLLBACK;

SELECT employee_id, first_name, salary
FROM employees
WHERE employee_id = 101;
