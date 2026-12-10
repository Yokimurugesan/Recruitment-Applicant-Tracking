# Question 1 – Java Application Development (50 Marks)

## Title: Student Performance Analytics and Management System

### Problem Description

A college wants to develop a Student Performance Analytics System to maintain student details, subject marks, and academic performance. The application should process student records using Java functional programming and the Streams API.

## Requirements

### 1. Create a Student Class

Create a `Student` class with the following attributes:

- Student ID
- Student Name
- Department
- Semester
- Marks in three subjects

### 2. Implement the Following Functionalities

- Add a minimum of 10 student records.
- Display all student details.
- Filter students who scored more than 75% using Predicate and Streams.
- Calculate the average marks using `mapToDouble()` and `average()`.
- Identify the student with the highest total marks.
- Group students based on their departments using `Collectors.groupingBy()`.
- Sort students based on total marks using Comparator.
- Use Optional to handle cases where a student record is unavailable.
- Generate a department-wise student performance report.

### 3. Java Functional Programming

Use lambda expressions and method references wherever appropriate.

### 4. Immutable Collections

Use immutable collections wherever suitable.

### 5. Asynchronous Programming

Implement at least one asynchronous operation using `CompletableFuture` to generate the performance report.

### Expected Output

- Student records
- Filtered results
- Department-wise statistics
- Topper details
- Performance report

---

## Implementation Overview

This Java application manages student academic records and generates performance analytics using modern Java features (Java 8–21).

## Technologies Used

- Java
- Java Records
- Collections Framework
- Functional Interfaces
- Stream API
- Lambda Expressions
- Method References
- Optional
- CompletableFuture

## Project Structure

```text
Question1/
├── Student.java
├── StudentAnalyticsApp.java
├── README.md
├── out/
└── Output/
    ├── req1.jpeg
    ├── req2.jpeg
    └── req3.jpeg
```

## Student Details

The `Student` record stores student ID, name, department, semester, and marks in three subjects. It also provides methods to calculate total marks and percentage.

## Implemented Functionalities

1. Creates 10 student records using `List.of()`.
2. Displays all student details.
3. Filters students scoring above 75% using `Predicate` and Streams.
4. Calculates overall average percentage using `mapToDouble()` and `average()`.
5. Identifies the topper using `Comparator` and `Optional`.
6. Groups students by department using `Collectors.groupingBy()`.
7. Sorts students by total marks in descending order.
8. Searches for a student using `Optional`.
9. Generates a department-wise report containing student count, average percentage, and highest total marks.
10. Generates an asynchronous department-wise report using `CompletableFuture.runAsync()`.

## How to Compile and Run

Run these commands from the `Question1` folder.

### Compile

```powershell
javac -d out Student.java StudentAnalyticsApp.java
```

### Execute

```powershell
java -cp out StudentAnalyticsApp
```

## Output

The application displays student records, filtered results, average percentage, topper details, department-wise grouping, sorted student results, search results, and the asynchronous performance report.

## Screenshots

Execution screenshots are available in the `Output` folder.

## Conclusion

This application demonstrates the use of modern Java features for student record management and academic performance analysis.