# Day 21 - Learning Notes

## 1. What is a database constraint?

A constraint is a rule applied to a table to maintain data accuracy and integrity.

Examples:
- PRIMARY KEY: Uniquely identifies each row.
- FOREIGN KEY: Connects related tables.
- UNIQUE: Prevents duplicate values.
- NOT NULL: Prevents missing values.
- DEFAULT: Supplies a value when one is not provided.
- CHECK: Validates values against a condition.

## 2. What is the difference between CASCADE, SET NULL and RESTRICT?

- CASCADE: Deletes child records when the referenced parent is deleted.
- SET NULL: Keeps child records but sets their foreign key to NULL.
- RESTRICT: Prevents deletion of a parent record when child records reference it.

## 3. What is an index?

An index is a data structure that helps MySQL locate rows without scanning the entire table.

Advantages:
- Can improve SELECT query performance.
- Helps filtering, sorting and joining.

Disadvantages:
- Requires additional storage.
- Can slow down INSERT, UPDATE and DELETE operations because indexes must be maintained.

## 4. What is a B-tree index?

A B-tree is a balanced tree structure used by MySQL InnoDB indexes to organize keys and support efficient searching and range queries.

## 5. What is a composite index?

A composite index contains more than one column.

Example:
CREATE INDEX idx_emp_department_salary
ON employees(department_id, salary);

The leftmost-prefix rule matters: this index can support searches using department_id alone or department_id together with salary. It generally cannot efficiently support a search on salary alone.

## 6. What is EXPLAIN?

EXPLAIN displays the execution plan MySQL intends to use for a query.

Important fields:
- type: Access method.
- possible_keys: Indexes MySQL could consider.
- key: Index actually selected.
- rows: Estimated rows examined.
- Extra: Additional execution information.

## 7. What is a SQL view?

A view is a virtual table based on a SELECT query.

Advantages:
- Simplifies complex queries.
- Reuses reporting logic.
- Can expose selected columns instead of the full base-table structure.

A normal view does not automatically provide security. Database permissions must be configured.

## 8. Why might MySQL ignore an index?

MySQL's optimizer chooses the execution plan it estimates to be cheapest.

For a small table, a full table scan can be more efficient than using an index.

## 9. What did I implement?

- Added UNIQUE, NOT NULL and CHECK constraints.
- Tested invalid data rejection.
- Demonstrated RESTRICT, CASCADE and SET NULL.
- Created a composite index and a hire date index.
- Compared query plans using EXPLAIN.
- Created two reporting views.
- Verified both views returned 30 employee records.
