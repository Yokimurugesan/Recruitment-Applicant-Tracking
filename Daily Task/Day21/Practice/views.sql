USE day19_crud_practice;

-- 1. Employee department reporting view
CREATE OR REPLACE VIEW vw_employee_department_report AS
SELECT
    e.employee_id,
    CONCAT(e.first_name, ' ', e.last_name) AS employee_name,
    e.email,
    d.department_name,
    e.salary,
    e.hire_date,
    e.is_active
FROM employees e
LEFT JOIN departments d
    ON e.department_id = d.department_id;


-- 2. Limited-column employee directory view
-- Excludes email and salary from the displayed columns.
CREATE OR REPLACE VIEW vw_employee_directory AS
SELECT
    e.employee_id,
    CONCAT(e.first_name, ' ', e.last_name) AS employee_name,
    d.department_name,
    e.is_active
FROM employees e
LEFT JOIN departments d
    ON e.department_id = d.department_id;


-- 3. Verify reporting view
SELECT *
FROM vw_employee_department_report;


-- 4. Department-wise employee summary
SELECT
    department_name,
    COUNT(*) AS employee_count,
    AVG(salary) AS average_salary,
    MAX(salary) AS highest_salary
FROM vw_employee_department_report
GROUP BY department_name
ORDER BY average_salary DESC;


-- 5. Verify limited-column directory view
SELECT *
FROM vw_employee_directory;

-- Security note:
-- A view does not automatically secure the underlying tables.
-- Actual access control requires appropriate GRANT privileges.
