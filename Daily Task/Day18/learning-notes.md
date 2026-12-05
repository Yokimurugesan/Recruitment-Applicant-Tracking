# Day 18 – Relational Database Concepts

## 1. What is a Relational Database?

A relational database stores data in tables consisting of rows and columns.

Example: Student table

| Student_ID | Student_Name | Department |
|---|---|---|
| 101 | Arun | AIDS |
| 102 | Kavin | CSE |
| 103 | Meena | IT |

- Row: One complete record.
- Column: One attribute of the record.
- Table: Collection of related records.

## 2. Keys in a Relational Database

### Primary Key
A column or combination of columns that uniquely identifies each row.

Example: Student_ID in the Student table.

Rules:
- Must be unique.
- Cannot contain NULL.
- Only one primary key constraint per table.

### Candidate Key
A minimal column or combination of columns that can uniquely identify a row.

Example:
- Student_ID
- Email

Both can uniquely identify a student. Either can be selected as the primary key.

### Foreign Key
A column that references a primary key or candidate key in another table.

Example:

Student table:

| Student_ID | Student_Name |
|---|---|
| 101 | Arun |
| 102 | Kavin |

Registration table:

| Registration_ID | Student_ID |
|---|---|
| 1 | 101 |
| 2 | 102 |

Student_ID in Registration is a foreign key referencing Student.

## 3. Types of Relationships

### One-to-One (1:1)
One record in Table A is related to only one record in Table B.

Example: Person and Passport.

### One-to-Many (1:N)
One record in Table A can be related to multiple records in Table B.

Example: One department has many students.

### Many-to-Many (M:N)
Multiple records in Table A can be related to multiple records in Table B.

Example: Students can enroll in multiple courses, and each course can have multiple students.

A junction table is used to implement this relationship.

Example: Student_Course

| Student_ID | Course_ID |
|---|---|
| 101 | C01 |
| 101 | C02 |
| 102 | C01 |

## 4. RDBMS vs NoSQL

### RDBMS
- Stores data in related tables.
- Uses structured schemas.
- Supports SQL.
- Supports relationships and transactions.
- Suitable for structured data.

Examples: MySQL, PostgreSQL, Oracle.

### NoSQL
- Supports document, key-value, graph and other data models.
- Often supports flexible schemas.
- Useful for large-scale or rapidly changing data structures.

Examples: MongoDB, Redis, Cassandra.

## 5. When to Use RDBMS

Use an RDBMS when:
- Data has clear relationships.
- Data consistency is important.
- Transactions must be reliable.
- Structured queries and joins are required.

Use NoSQL when:
- Data structure changes frequently.
- Flexible document storage is useful.
- The application needs a suitable NoSQL scaling or data model.

## Learning Outcome

Learned relational tables, database keys, relationship cardinalities, and the differences between RDBMS and NoSQL.