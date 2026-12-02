
# Explanation - Functional Interfaces and Stream Operations

## 1. Functional Interfaces

A functional interface contains exactly one abstract method. Lambda expressions and method references can be used to implement its behavior.

The assignment uses these functional interfaces:

### Predicate
Predicate<Student> is used by the filter() operation in StudentStatistics to check whether a student's marks are 50 or above. It returns a boolean value.

### ToDoubleFunction
ToDoubleFunction<Student> is used by mapToDouble() with the method reference Student::getMarks. It extracts the marks from each Student object as a double value.

### Function
Function<Student, String> is used in StudentGradeReport to convert each Student object into a formatted grade report line.

## 2. Stream Operations

The Stream API processes collections of data without requiring manual loops.

- filter(): Selects students based on a condition.
- count(): Counts the number of elements.
- mapToDouble(): Converts student objects into a stream of double values.
- max(): Finds the highest mark.
- average(): Calculates the average mark.
- findFirst(): Returns the first matching student.
- map(): Transforms each student into a formatted string.
- collect(): Collects the processed results.
- joining(): Combines multiple strings into one report.

## 3. Optional

Optional represents a value that may or may not be present. The findFirst() operation returns an Optional<Student> during student searching.

The ifPresentOrElse() method handles both cases: when a student is found and when no student is found.

## 4. Modern Java Features

- Text Blocks: Introduced in Java 15 to create readable multiline strings.
- Switch Expressions: Return a grade directly based on the student's marks.
- Lambda Expressions: Provide concise implementations of functional interfaces.
- Method References: Use an existing method such as Student::getMarks without writing a separate lambda.

## Conclusion

This assignment demonstrates modern Java features for efficient data processing, safe handling of missing values, and readable report generation.
