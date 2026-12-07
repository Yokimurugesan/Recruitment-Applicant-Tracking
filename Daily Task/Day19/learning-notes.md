# Day19 - CRUD Operations

## 1. DDL vs DML

DDL (Data Definition Language) defines database structures.
Examples: CREATE, ALTER, DROP, TRUNCATE.

DML (Data Manipulation Language) modifies table data.
Examples: INSERT, UPDATE, DELETE.

SELECT is commonly classified separately as DQL (Data Query Language).

## 2. CRUD Operations

- CREATE: Create database objects using CREATE TABLE.
- INSERT: Add records using INSERT INTO.
- READ: Retrieve records using SELECT.
- UPDATE: Modify existing records using UPDATE.
- DELETE: Remove records using DELETE.

## 3. SQL Data Types

- INT: Whole numbers.
- VARCHAR(n): Variable-length text.
- DECIMAL(p,s): Exact decimal values, useful for salary.
- DATE: Stores dates.
- DATETIME: Stores date and time.
- BOOLEAN: Stores TRUE or FALSE.

## 4. Filtering

- WHERE: Filters records based on a condition.
- IN: Matches any value in a given list.
- BETWEEN: Selects values within a range, including endpoints.
- LIKE: Matches text patterns.
- IS NULL: Finds missing values.

## 5. Sorting and Limiting

- ORDER BY ASC: Sorts in ascending order.
- ORDER BY DESC: Sorts in descending order.
- LIMIT: Restricts the number of returned rows.

## 6. Safe UPDATE and DELETE

Always use WHERE when updating or deleting selected records.

Without WHERE, UPDATE or DELETE can affect every row in the table.

## 7. Transactions

- START TRANSACTION: Begins a transaction.
- COMMIT: Saves changes permanently.
- ROLLBACK: Cancels uncommitted changes.

## 8. Practical Work Completed

- Created Employees and Departments tables.
- Inserted 5 departments and 30 employees.
- Practised 12 filtering and sorting queries.
- Tested UPDATE inside a transaction.
- Used ROLLBACK to restore the original salary.
