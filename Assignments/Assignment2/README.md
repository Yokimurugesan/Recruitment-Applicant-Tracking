
# Assignment 2 - Modern Java (8-21)

## Objective
Demonstrate modern Java features including Stream API, Optional,
Text Blocks, Switch Expressions, and Functional Interfaces.

## Project Structure

```text
Assignment2/
├── src/
│   ├── Student.java
│   ├── StudentStatistics.java
│   ├── OptionalStudentSearch.java
│   └── StudentGradeReport.java
├── sample-output.txt
├── Explanation.md
├── README.md
└── .gitignore
```

## Tasks

### Task 1: Student Statistics
Uses the Stream API to calculate:
- Number of passed students
- Highest mark
- Average mark

### Task 2: Optional Student Search
Uses Optional to safely search for a student by ID.
Handles both existing and missing student records.

### Task 3: Student Grade Report
Uses Java Text Blocks to generate a formatted report
and Switch Expressions to assign grades based on marks.

## Concepts Used
- Stream API
- Lambda Expressions
- Method References
- Optional
- Functional Interfaces
- Text Blocks
- Switch Expressions
- Collectors

## How to Compile and Run

Open PowerShell inside the Assignment2 folder.

Compile all source files:

```powershell
javac -d out src\*.java
```

Run Task 1:

```powershell
java -cp out StudentStatistics
```

Run Task 2:

```powershell
java -cp out OptionalStudentSearch
```

Run Task 3:

```powershell
java -cp out StudentGradeReport
```

## Java Version
Java 17 or later.
