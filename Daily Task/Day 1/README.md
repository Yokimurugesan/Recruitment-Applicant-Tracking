# Day 1 — Java Platform Basics + Agile/Scrum Basics

## Objective
Understand the Java toolchain, how Java code is compiled and executed, and the basics of working in an Agile/Scrum sprint.

## Topics
- JDK, JRE and JVM: differences and roles
- JVM architecture: class loader, runtime data areas, execution engine (interpreter and JIT), garbage collection
- Java workflow: `.java` source → `javac` → bytecode → JVM
- Scrum: sprints, standups, retrospectives, user stories, estimation and Definition of Done (DoD)

## Hands-on Task: `PlatformInfo.java`
Install JDK 21 and write a program that prints:
- `java.version`
- `os.name`
- available processors
- maximum and free heap memory

Compile and run using the terminal (not an IDE). Inspect bytecode with `javap -c` and run with `java -verbose:class`.

## Project Task
Read the project specification and convert its eight Functional Requirements (FRs) into user stories using:
“As a [role], I want [feature], so that [benefit].”
Estimate the stories in story points and define a Definition of Done. Track them on GitHub Projects or Jira.

## Deliverables
- `PlatformInfo.java`
- Bytecode/class-loading inspection evidence
- Backlog containing eight estimated user stories
- Written Definition of Done

## Completion Criteria
- Program compiles and runs from the terminal
- Eight user stories have estimates
- Definition of Done is documented
