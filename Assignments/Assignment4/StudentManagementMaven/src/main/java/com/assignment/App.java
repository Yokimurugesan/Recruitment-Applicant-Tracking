
package com.assignment;

public class App {

    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        // Add students
        manager.addStudent(new Student(101, "Arun", 85));
        manager.addStudent(new Student(102, "Kavin", 65));
        manager.addStudent(new Student(103, "Meena", 90));

        // Display students
        manager.displayStudents();

        // Search student
        System.out.println("\n--- Search Student ---");

        Student result = manager.findStudentById(102);

        if (result != null) {
            System.out.println("Student Found: " + result);
        } else {
            System.out.println("Student not found.");
        }

        // Calculate average
        System.out.println("\n--- Average Marks ---");

        System.out.println(
                "Average: " + manager.calculateAverageMarks()
        );
    }
}
