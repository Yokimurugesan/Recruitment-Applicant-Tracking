USE day19_crud_practice;

-- 1. UNIQUE department name
ALTER TABLE departments
ADD CONSTRAINT uq_department_name
UNIQUE (department_name);

-- 2. Email must not be NULL
ALTER TABLE employees
MODIFY email VARCHAR(100) NOT NULL;

-- 3. Salary must be positive
ALTER TABLE employees
ADD CONSTRAINT chk_employee_salary
CHECK (salary > 0);

-- 4. Active status must be 0 or 1
ALTER TABLE employees
ADD CONSTRAINT chk_employee_active
CHECK (is_active IN (0, 1));


-- CONSTRAINT FAILURE TESTS
-- These INSERT statements were tested separately in MySQL Workbench.
-- They are commented out to prevent accidental execution.

-- Duplicate department name
-- INSERT INTO departments VALUES (6, 'IT', 'Delhi');

-- NULL email
-- INSERT INTO employees
-- (employee_id, first_name, last_name, email, salary, department_id)
-- VALUES (131, 'Test', 'User', NULL, 30000, 1);

-- Negative salary
-- INSERT INTO employees
-- (employee_id, first_name, last_name, email, salary, department_id)
-- VALUES (132, 'Test', 'User', 'test132@example.com', -5000, 1);

-- Invalid active status
-- INSERT INTO employees
-- (employee_id, first_name, last_name, email, salary, department_id, is_active)
-- VALUES (133, 'Test', 'User', 'test133@example.com', 30000, 1, 5);


-- ON DELETE CASCADE demonstration
CREATE TABLE cascade_departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(50) NOT NULL
);

CREATE TABLE cascade_employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(50) NOT NULL,
    department_id INT,
    FOREIGN KEY (department_id)
        REFERENCES cascade_departments(department_id)
        ON DELETE CASCADE
);


-- ON DELETE SET NULL demonstration
CREATE TABLE setnull_departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(50) NOT NULL
);

CREATE TABLE setnull_employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(50) NOT NULL,
    department_id INT,
    FOREIGN KEY (department_id)
        REFERENCES setnull_departments(department_id)
        ON DELETE SET NULL
);

-- Existing employees table uses RESTRICT behavior.
-- Test: DELETE FROM departments WHERE department_id = 1;
