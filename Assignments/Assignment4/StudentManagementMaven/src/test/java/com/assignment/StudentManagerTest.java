
package com.assignment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentManagerTest {

    @Test
    void testAddStudent() {

        StudentManager manager = new StudentManager();

        manager.addStudent(new Student(101, "Arun", 85));

        assertEquals(1, manager.getStudentCount());
    }

    @Test
    void testFindStudentById() {

        StudentManager manager = new StudentManager();

        manager.addStudent(new Student(101, "Arun", 85));

        Student student = manager.findStudentById(101);

        assertNotNull(student);
        assertEquals("Arun", student.getName());
    }

    @Test
    void testStudentNotFound() {

        StudentManager manager = new StudentManager();

        assertNull(manager.findStudentById(999));
    }

    @Test
    void testAverageMarks() {

        StudentManager manager = new StudentManager();

        manager.addStudent(new Student(101, "Arun", 85));
        manager.addStudent(new Student(102, "Kavin", 65));

        assertEquals(75.0,
                manager.calculateAverageMarks(),
                0.01);
    }

    @Test
    void testInvalidStudentName() {

        StudentManager manager = new StudentManager();

        Student student = new Student(101, "   ", 85);

        assertThrows(IllegalArgumentException.class,
                () -> manager.addStudent(student));
    }
}
