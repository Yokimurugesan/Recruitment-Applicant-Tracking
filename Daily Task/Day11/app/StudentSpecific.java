

import java.util.Objects;

public class StudentSpecific {

    private final int studentId;
    private String name;
    private int age;
    private String department;
    private int marks;

    public StudentSpecific(int studentId, String name, int age,
                           String department, int marks) {

        this.studentId = studentId;
        setName(name);
        setAge(age);
        setDepartment(department);
        setMarks(marks);
    }

    // Getter for studentId
    public int getStudentId() {
        return studentId;
    }

    // Getter and setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Name cannot be null or blank."
            );
        }
        this.name = name;
    }

    // Getter and setter for age
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException(
                "Age must be positive."
            );
        }
        this.age = age;
    }

    // Getter and setter for department
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Department cannot be null or blank."
            );
        }
        this.department = department;
    }

    // Getter and setter for marks
    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                "Marks must be between 0 and 100."
            );
        }
        this.marks = marks;
    }

    // Compare students using studentId
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof StudentSpecific)) {
            return false;
        }

        StudentSpecific other = (StudentSpecific) obj;

        return studentId == other.studentId;
    }

    // Generate hash code using studentId
    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    // Convert object into readable text
    @Override
    public String toString() {
        return "StudentSpecific{" +
                "studentId=" + studentId +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", department='" + department + '\'' +
                ", marks=" + marks +
                '}';
    }

    // Display student details
    public void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);
    }
}
