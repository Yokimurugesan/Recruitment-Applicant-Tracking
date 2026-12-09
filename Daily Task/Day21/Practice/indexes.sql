USE day19_crud_practice;

-- Composite index for department and salary filtering
CREATE INDEX idx_emp_department_salary
ON employees(department_id, salary);

-- Index for hire date filtering
CREATE INDEX idx_emp_hire_date
ON employees(hire_date);

-- Verify indexes
SHOW INDEX FROM employees;
