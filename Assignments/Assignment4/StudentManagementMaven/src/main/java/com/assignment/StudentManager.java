
package com.assignment;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

public class StudentManager {

    private List<Student> students = new ArrayList<>();

    // Add a student
    public void addStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException(
                    "Student cannot be null.");
        }

        if (StringUtils.isBlank(student.getName())) {
            throw new IllegalArgumentException(
                    "Student name cannot be empty.");
        }

        if (student.getMarks() < 0 || student.getMarks() > 100) {
            throw new IllegalArgumentException(
                    "Marks must be between 0 and 100.");
        }

        students.add(student);

        System.out.println("Student added successfully.");
    }

    // Display all students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n--- Student Details ---");

        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Search student by ID
    public Student findStudentById(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    // Calculate average marks
    public double calculateAverageMarks() {

        if (students.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (Student student : students) {
            total += student.getMarks();
        }

        // Intentional logical defect for debugging practice
        return total / (students.size());

    }

    public int getStudentCount() {
        return students.size();
    }
}
