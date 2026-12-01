# Day 8 — Collections Framework, Part 2

## Objective
Use maps, sorting and comparison strategies to build efficient lookup and reporting features.

## Topics
- `HashMap`, `LinkedHashMap` and `TreeMap`
- `Comparable` versus `Comparator`
- `Comparator.comparing()`, `reversed()` and `thenComparing()`
- `equals()` and `hashCode()` contract
- Map lookup and frequency counting with `merge()`

## Hands-on Task: Employee Directory
Use a `HashMap` for employee lookup, `merge()` for a frequency count and a `TreeMap` for a department report. Implement `Comparable` by employee ID and create a Comparator chain to select the top five salaries.

Demonstrate a missing-`hashCode()` problem and correct it.

## Project Task
Switch appropriate lookups to Maps, add a sorted report and two Comparators, and implement FR4–FR6.

## Deliverables
- `EmployeeDirectory.java`
- Sorted reports
- Project implementation

## Completion Criteria
- `equals()` and `hashCode()` work consistently
- Sorting and lookup behavior are demonstrated
