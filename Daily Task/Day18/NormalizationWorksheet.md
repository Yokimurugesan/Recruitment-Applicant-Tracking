# Day 18 – Normalization Workshop

## 1. Problem Statement

A college registration spreadsheet stores student, course, faculty and fee details in a single table. This creates duplicate data and data anomalies.

## 2. Unnormalized Table (UNF)

| Student_ID | Student_Name | Course_IDs | Course_Names | Faculty |
|---|---|---|---|---|
| 101 | Arun | C01, C02 | Java, SQL | Ravi, Kumar |
| 102 | Meena | C01 | Java | Ravi |
| 103 | Kavin | C02 | SQL | Kumar |

Problem: Multiple course values are stored in a single cell.

## 3. First Normal Form (1NF)

Rule:
- Each cell must contain a single atomic value.
- No repeating groups.

| Student_ID | Student_Name | Course_ID | Course_Name | Faculty |
|---|---|---|---|---|
| 101 | Arun | C01 | Java | Ravi |
| 101 | Arun | C02 | SQL | Kumar |
| 102 | Meena | C01 | Java | Ravi |
| 103 | Kavin | C02 | SQL | Kumar |

Primary key: (Student_ID, Course_ID)

## 4. Second Normal Form (2NF)

Rule:
- Must satisfy 1NF.
- No partial dependency on a part of a composite primary key.

Student details depend only on Student_ID. Course details depend only on Course_ID.

### Student Table

| Student_ID (PK) | Student_Name |
|---|---|
| 101 | Arun |
| 102 | Meena |
| 103 | Kavin |

### Course Table

| Course_ID (PK) | Course_Name | Faculty |
|---|---|---|
| C01 | Java | Ravi |
| C02 | SQL | Kumar |

### Registration Table

| Student_ID (FK) | Course_ID (FK) |
|---|---|
| 101 | C01 |
| 101 | C02 |
| 102 | C01 |
| 103 | C02 |

Composite primary key: (Student_ID, Course_ID)

## 5. Third Normal Form (3NF)

Rule:
- Must satisfy 2NF.
- No transitive dependency.
- Non-key attributes must depend on the key, the whole key, and nothing but the key.

In the Course table, faculty details should be stored separately because faculty information belongs to the faculty entity.

### Final 3NF Tables

**Student**

| Student_ID (PK) | Student_Name |
|---|---|
| 101 | Arun |
| 102 | Meena |
| 103 | Kavin |

**Faculty**

| Faculty_ID (PK) | Faculty_Name |
|---|---|
| F01 | Ravi |
| F02 | Kumar |

**Course**

| Course_ID (PK) | Course_Name | Faculty_ID (FK) | Fee |
|---|---|---|---|
| C01 | Java | F01 | 3000 |
| C02 | SQL | F02 | 2500 |

**Registration**

| Student_ID (PK, FK) | Course_ID (PK, FK) |
|---|---|
| 101 | C01 |
| 101 | C02 |
| 102 | C01 |
| 103 | C02 |

## 6. Database Anomalies

- Insertion anomaly: Cannot add a course without registering a student in the original combined table.
- Update anomaly: Changing faculty details requires updating multiple rows.
- Deletion anomaly: Deleting the only registration for a course may also remove course information.

Normalization reduces these problems.

## 7. Key Justification

- Student_ID uniquely identifies each student.
- Course_ID uniquely identifies each course.
- Faculty_ID uniquely identifies each faculty member.
- Registration uses a composite primary key (Student_ID, Course_ID) to prevent duplicate registrations.
- Foreign keys maintain referential integrity.

## 8. Conclusion

The original table was converted into 1NF, 2NF and 3NF. The final design separates student, course, faculty and registration information to reduce duplication and anomalies.