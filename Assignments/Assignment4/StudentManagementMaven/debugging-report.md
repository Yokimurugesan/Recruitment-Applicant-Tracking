# Debugging Report – Assignment 4

## 1. Logical Error

The calculateAverageMarks() method initially contained this incorrect statement:

return total / (students.size() - 1);

This caused the average marks calculation to produce an incorrect result.

## 2. Debugging Process

- Set a breakpoint in calculateAverageMarks().
- Started the application using the debugger.
- Inspected the local variables.
- Observed total = 240.0 and students.size() = 3.
- The incorrect denominator was 2 instead of 3.
- Identified the logical error.

## 3. Correction

Changed the statement to:

return total / students.size();

The average calculation then produced the correct result.

## 4. Test Results

Initially, the test failed:

Expected: 75.0
Actual: 150.0

After correcting the calculation, all StudentManager tests passed.

## 5. Stack Trace Analysis

Exception: NumberFormatException

Invalid input: ABC123

Cause:
Integer.parseInt() cannot convert the alphanumeric
string "ABC123" into an integer.

Error location:
StackTraceDemo.java, line 19

Method:
convertToInteger()

Next debugging step:
Inspect the value variable and validate the input
before parsing. Handle invalid input using try-catch.

## 6. Learning Outcome

Learned how to use breakpoints and variable inspection
to identify logical errors, interpret Java stack traces,
and use Maven to compile, test, and package a Java project.