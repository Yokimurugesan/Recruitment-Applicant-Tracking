# Day 17 – Modern Java Features (Java 9–21)

## Objective

Explore modern Java features introduced between Java 9 and Java 21 and apply them to practical programming tasks.

## Concepts Practiced

- Records
- Sealed interfaces
- Pattern matching
- Switch expressions
- Text blocks
- Local variable type inference (`var`)
- Immutable collections
- Modern String methods

## Task 1 – Modern Java Lab

Implemented a Java program demonstrating modern language features.

### Features

**1. Records**
- Created a Student record.
- Used a compact constructor for validation.
- Validated student ID, name, and marks.

**2. Sealed Interfaces**
- Created a sealed Shape interface.
- Permitted Circle, Rectangle, and Triangle implementations.
- Used records for the individual shapes.

**3. Pattern Matching and Switch Expressions**
- Calculated shape areas using pattern matching in a switch expression.

**4. Text Blocks**
- Created a formatted invoice email template.

**5. var**
- Used local variable type inference.

**6. Immutable Collections**
- Practiced `List.of()`, `Set.of()`, and `Map.of()`.
- Demonstrated `UnsupportedOperationException` when attempting to modify an immutable list.

**7. Modern String Methods**
- `strip()`
- `isBlank()`
- `lines()`
- `repeat()`

### Source File

`src/modernjava/ModernJavaLab.java`

## Task 2 – ATS Project Integration

Introduced an immutable ApplicationStatus record into the ATS project.

### Implementation

- Created `ApplicationStatus` as a Java record.
- Added validation using a compact constructor.
- Used record accessor methods to retrieve application status information.
- Updated application status tracking to create and display immutable status objects.

### Integrated File

`Project/src/ats/model/ApplicationStatus.java`

`Project/src/ats/service/RecruitmentService.java`

## Compilation and Execution

Navigate to the Day17 folder:

```powershell
cd "C:\Users\YOGESWARI\Documents\JavaDay1\Daily Task\Day17"
```

Compile:

```powershell
javac -d out src\modernjava\ModernJavaLab.java
```

Run:

```powershell
java -cp out modernjava.ModernJavaLab
```

## Expected Learning Outcome

Understand modern Java language features and use records, sealed interfaces, pattern matching, switch expressions, text blocks, and immutable collections in practical applications.