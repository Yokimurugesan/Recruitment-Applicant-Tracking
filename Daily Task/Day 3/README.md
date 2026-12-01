# Day 3 — Control Flow + Maven

## Objective
Use Java control-flow constructs to build a robust menu-driven console program and understand the Maven project structure and build lifecycle.

## Topics
- `if/else`, `switch`
- `while`, `do-while`, `for`, enhanced `for`
- `break`, `continue`, labelled break
- Maven standard directory layout and POM coordinates
- Dependencies and dependency scopes
- Lifecycle: validate, compile, test, package and install
- Maven profiles

## Hands-on Task: ATM Simulator
Implement a menu using `do-while` and `switch`. Validate input, limit PIN attempts to three, use `break` appropriately, and handle invalid entries without terminating unexpectedly. Include an enhanced-for mini-statement.

Convert the program into a Maven project and run `mvn clean package`. Create development and production profiles that change a property.

## Project Task
Convert the project into a Maven project (with a parent POM ready for modules) and create a console menu with one option per Functional Requirement.

## Deliverables
- ATM Simulator
- Maven `pom.xml`
- Dev/prod profiles
- Build evidence

## Completion Criteria
- Maven package succeeds
- Menu handles invalid input without crashing
