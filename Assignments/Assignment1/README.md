# Assignment 1 - Student Management Using Functional Interfaces

## Objective
Create a Student class and store at least ten students in a collection. Use Java functional interfaces to filter, convert, and display student details.

## Requirements
1. Create a Student class with student ID, name, and marks.
2. Store ten students using an ArrayList.
3. Use Predicate to filter students scoring 50 or above.
4. Use Function to convert Student objects into display strings.
5. Use Consumer to print the student details.

## Concepts Covered
- Java Classes and Objects
- ArrayList and List
- Streams API
- Predicate
- Function
- Consumer
- Lambda Expressions
- filter()
- map()
- forEach()

## Project Structure
```text
Assignment1/
|-- src/
|   |-- Student.java
|   |-- StudentAssignment.java
|-- README.md
|-- .gitignore
```

## Compile and Run
```powershell
javac -d out src\Student.java src\StudentAssignment.java
java -cp out StudentAssignment
```

## Expected Result
Display the details of students who scored 50 or above.

## Status
Completed.