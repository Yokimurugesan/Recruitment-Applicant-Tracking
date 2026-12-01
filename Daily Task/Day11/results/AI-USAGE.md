# AI Usage and Code Review Report

## 1. Objective

The objective of this task was to use AI assistance for Java code generation, review the generated code, identify potential problems, and improve the implementation.

AI-generated code was treated as a starting point. The final implementation was reviewed, corrected, and tested.

## 2. AI-Assisted Code Generation

### 2.1 StudentVague.java

**Prompt approach:** A vague prompt requesting a basic Student class with student details and a display method.

**Generated implementation:**
- Public fields for student details.
- Constructor to initialize student information.
- Display method to print student details.

**Issues identified:**
- Fields were public and could be modified directly.
- No encapsulation through private fields and getters/setters.
- No validation for student details.
- No equals(), hashCode(), or toString() methods.

### 2.2 StudentSpecific.java

**Prompt approach:** A detailed prompt requesting a Student class with private fields, constructor, getters, setters, validation, and object methods.

**Review and improvements:**
- Made studentId final to prevent identity changes.
- Added validation for name, age, department, and marks.
- Reviewed equals() and hashCode() to use studentId consistently.

### 2.3 StudentService.java

**Prompt approach:** A prompt requesting a Java service class to manage students with add, retrieve, search, update, and delete operations.

**Issues identified and improvements:**

| Issue | Improvement |
|---|---|
| Duplicate student IDs could be inserted. | Added duplicate ID validation. |
| Search could return null. | Used Optional for search results. |
| ArrayList requires linear search by ID. | Used HashMap for ID-based lookup. |
| Returned list could be modified. | Returned an unmodifiable copy. |

### 2.4 Course.java

**Prompt approach:** A prompt requesting a Course entity with course details, constructors, validation, and object methods.

**Review and improvements:**
- Made courseId final.
- Added validation for course ID, name, duration, and fee.
- Used Double.isFinite() to ensure the fee is finite and positive.
- Reviewed equals() and hashCode() to use courseId consistently.

### 2.5 CourseRepository.java

**Prompt approach:** A prompt requesting a repository to manage Course objects with add, find, list, and delete operations.

**Review and improvements:**
- Added null input validation.
- Added duplicate course ID prevention.
- Used LinkedHashMap to preserve insertion order.
- Changed getAllCourses() to return an unmodifiable copy.

## 3. Important Code Review Findings

1. Improved encapsulation using private fields.
2. Added validation to prevent invalid data.
3. Made entity IDs immutable using final.
4. Prevented duplicate student and course IDs.
5. Used Optional for student search results.
6. Used HashMap for student ID-based lookup.
7. Protected returned lists from structural modification.
8. Improved fee validation using Double.isFinite().
9. Ensured equals() and hashCode() use consistent identity fields.

## 4. Testing and Verification

The following test programs were executed:

- StudentServiceTest.java
- CourseRepositoryTest.java

Tests covered:
- Adding and retrieving records.
- Searching by ID.
- Updating student marks.
- Deleting records.
- Rejecting duplicate IDs.
- Rejecting null input.
- Rejecting invalid marks and fees.
- Preventing modification of returned repository lists.

**Compilation command:**

```powershell
javac -d out app\*.java
```

**Student service test:**

```powershell
java -cp out StudentServiceTest
```

**Course repository test:**

```powershell
java -cp out CourseRepositoryTest
```

## 5. Conclusion

AI assistance helped generate initial Java implementations and accelerate development. However, generated code required human review to identify design weaknesses, validation gaps, and collection-handling issues.

The final code was improved through review and verified using test programs. This demonstrates that AI-generated code should not be accepted without understanding, reviewing, and testing it.