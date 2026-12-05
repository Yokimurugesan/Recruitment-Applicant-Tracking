
package com.assignment;

public class StackTraceDemo {

    public static void main(String[] args) {

        System.out.println("Starting Stack Trace Demo...");

        String studentId = "ABC123";

        int id = convertToInteger(studentId);

        System.out.println("Student ID: " + id);
    }

    public static int convertToInteger(String value) {

        return Integer.parseInt(value);
    }
}
