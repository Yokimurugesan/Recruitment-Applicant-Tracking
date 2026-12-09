# Day 21 - Views, Indexing and Constraints

## Topics Covered

1. Primary Key and Foreign Key
2. UNIQUE, NOT NULL, DEFAULT and CHECK constraints
3. Foreign key delete rules:
   - RESTRICT
   - CASCADE
   - SET NULL
4. B-tree indexes
5. Composite indexes
6. EXPLAIN query execution plans
7. SQL views for reporting and restricted-column output

## Database Used

Database: day19_crud_practice

Tables:
- departments
- employees

Initial employee records: 30

## Constraints Implemented

| Constraint | Purpose |
|---|---|
| PRIMARY KEY | Uniquely identifies each record |
| FOREIGN KEY | Maintains relationships between tables |
| UNIQUE | Prevents duplicate department names and emails |
| NOT NULL | Ensures required employee fields are provided |
| CHECK salary > 0 | Prevents invalid salary values |
| CHECK is_active IN (0,1) | Restricts active status to valid values |

## Foreign Key Delete Rules Tested

- RESTRICT: Prevented deleting a department referenced by employees.
- CASCADE: Deleting a department automatically deleted its related demo employees.
- SET NULL: Deleting a department retained demo employees and set their department_id to NULL.

## Indexing

Indexes created:
- idx_emp_department_salary (department_id, salary)
- idx_emp_hire_date (hire_date)

The composite index improved the optimizer's estimated rows from 8 to 4 for the tested query.

The hire date index was available, but MySQL still selected a full table scan for the small 30-row table.

## Views Created

1. vw_employee_department_report
   - Combines employee and department information.
   - Supports department-wise reporting.

2. vw_employee_directory
   - Displays employee ID, employee name, department and active status.
   - Excludes email and salary from the view output.

Both views were verified and returned 30 employees.

Note: A view alone does not enforce access security. Appropriate database privileges are also required.

## Practice Files

- constraints.sql
- indexes.sql
- explain.sql
- views.sql

## Learning Outcome

Understood how database constraints enforce data integrity, how foreign key delete rules affect related records, how indexes influence query execution plans, and how views simplify reporting and control the columns exposed through a database view.
