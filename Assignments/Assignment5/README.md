# Assignment 5 - SQL and Database

## 1. Objective

To design and implement a relational database using MySQL.
This assignment demonstrates table creation, primary keys, foreign keys,
data insertion, filtering, joins, aggregate functions, and transactions.

## 2. Technologies Used

- Database: MySQL 8.0
- Tool: MySQL Workbench
- Language: SQL

## 3. Database Details

Database Name: assignment5_db

### Tables

1. students
   - student_id (Primary Key)
   - first_name
   - last_name
   - email (Unique)
   - city
   - admission_date

2. courses
   - course_id (Primary Key)
   - course_name
   - duration_months
   - fee

3. enrollments
   - enrollment_id (Primary Key)
   - student_id (Foreign Key)
   - course_id (Foreign Key)
   - enrollment_date
   - marks
   - status

## 4. Table Relationships

- One student can enroll in multiple courses.
- One course can have multiple students.
- The enrollments table connects students and courses.
- Each enrollment references one student and one course.
- A unique constraint prevents the same student from enrolling in
  the same course more than once.

## 5. Records Inserted

| Table | Number of Records |
|---|---:|
| Students | 10 |
| Courses | 5 |
| Enrollments | 15 |

## 6. SQL Concepts Implemented

### Filtering
- WHERE: Filters students by city.
- IN: Selects students from Chennai and Salem.
- BETWEEN: Filters courses by fee range.
- LIKE: Finds students whose first name starts with A.

### Joins
- INNER JOIN: Displays students who have enrolled in courses.
- LEFT JOIN: Displays all students, including students without enrollments.

### Aggregate Functions
- GROUP BY: Groups enrollments course-wise.
- COUNT(): Counts enrollments for each course.
- AVG(): Calculates average marks.
- HAVING: Filters courses with at least two enrollments.

## 7. Normalization

Normalization organizes data to reduce duplication and improve
data consistency.

### First Normal Form (1NF)
Each column contains atomic values. There are no repeating groups
or multiple values stored in a single column.

### Second Normal Form (2NF)
The database uses separate tables for students, courses, and enrollments.
Non-key attributes depend on their table's primary key.

### Third Normal Form (3NF)
Student details are stored only in the students table.
Course details are stored only in the courses table.
Enrollment-specific details are stored in the enrollments table.
This avoids unnecessary duplication and transitive dependencies.

## 8. Transaction Management

Transactions were demonstrated using a separate transaction_demo table.

### ROLLBACK
An INSERT statement was executed inside a transaction.
ROLLBACK cancelled the uncommitted insertion.
The inserted record was no longer present.

### COMMIT
Another INSERT statement was executed inside a transaction.
COMMIT permanently saved the insertion.
The committed record remained in the table.

### Transaction Properties
- Atomicity: A transaction is completed fully or rolled back.
- Consistency: Database rules and constraints are maintained.
- Isolation: Concurrent transactions are isolated according to the
  database isolation level.
- Durability: Committed changes are persisted.

## 9. Conclusion

The assignment successfully demonstrates relational database design,
normalization, SQL filtering, INNER JOIN, LEFT JOIN, aggregate functions,
and transaction management using MySQL.
