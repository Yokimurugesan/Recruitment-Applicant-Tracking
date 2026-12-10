# Assessment 2 – Online Course Enrollment and Analytics Management System

## Overview
This project implements an Online Course Enrollment and Analytics Management System using MySQL. It manages student details, course information, enrollments, and payment records.

## Technologies Used
- MySQL
- MySQL Workbench
- SQL

## Database Name
`online_course_db`

## Database Tables

1. **Student** – Stores student ID, name, department, email, and admission date.
2. **Course** – Stores course ID, course name, category, and course fee.
3. **Enrollment** – Stores student enrollment details, course ID, enrollment date, and status.
4. **Payment** – Stores payment ID, enrollment ID, amount, payment date, and payment status.

## SQL Concepts Implemented

- CREATE DATABASE and CREATE TABLE
- Primary Key and Foreign Key constraints
- UNIQUE, NOT NULL, and CHECK constraints
- INSERT statements
- WHERE and BETWEEN clauses
- INNER JOIN and LEFT JOIN
- GROUP BY and HAVING clauses
- Aggregate function: SUM() and COUNT()
- Views
- Indexes
- Transactions using COMMIT and ROLLBACK

## Tasks Completed

| Task | Description |
|---|---|
| 1 | Created four tables with constraints |
| 2 | Inserted 10 students, 5 courses, 15 enrollments, and 15 payment records |
| 3 | Retrieved students by department |
| 4 | Retrieved courses within a fee range |
| 5 | Identified students enrolled in multiple courses |
| 6 | Displayed all students using LEFT JOIN |
| 7 | Generated course-wise enrollment reports |
| 8 | Retrieved courses with more than 3 enrollments |
| 9 | Calculated total successful payment revenue |
| 10 | Created a student-course-payment VIEW |
| 11 | Created an INDEX on student_id in Enrollment |
| 12 | Demonstrated COMMIT and ROLLBACK |
| 13 | Identified students with incomplete payments |

## SQL Files

| File | Purpose |
|---|---|
| 01_create_tables.sql | Creates the database and four tables |
| 02_insert_data.sql | Inserts sample records |
| 03_queries.sql | Executes data retrieval and analytical queries |
| 04_view_and_index.sql | Creates a VIEW and INDEX |
| 05_transactions.sql | Demonstrates COMMIT and ROLLBACK |

## Execution Order

Execute the SQL files in MySQL Workbench in this order:

1. `01_create_tables.sql`
2. `02_insert_data.sql`
3. `03_queries.sql`
4. `04_view_and_index.sql`
5. `05_transactions.sql`

**Note:** Execute the INSERT statements only once on a fresh database to avoid duplicate primary key errors.

## Sample Data Summary

- Students: 10
- Courses: 5
- Enrollments: 15
- Payment Records: 15

## Expected Analytical Result

Total successful payment revenue: **₹60,000**

## Output Screenshots

The `Output` folder contains screenshots of SQL execution and query results.

## Conclusion

This assessment demonstrates relational database design, data manipulation, joins, aggregate functions, views, indexing, and transaction management using MySQL.
