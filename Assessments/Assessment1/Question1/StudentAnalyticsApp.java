
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StudentAnalyticsApp {

    public static void main(String[] args) {

        // 1. Create at least 10 student records
        List<Student> students = List.of(
                new Student(101, "Arun", "CSE", 5, 85, 90, 88),
                new Student(102, "Priya", "ECE", 5, 78, 82, 80),
                new Student(103, "Kavin", "CSE", 5, 65, 70, 72),
                new Student(104, "Divya", "IT", 5, 92, 95, 94),
                new Student(105, "Rahul", "ECE", 5, 88, 84, 86),
                new Student(106, "Anitha", "IT", 5, 75, 80, 78),
                new Student(107, "Vijay", "CSE", 5, 90, 91, 89),
                new Student(108, "Meena", "AIDS", 5, 82, 85, 87),
                new Student(109, "Sanjay", "AIDS", 5, 68, 72, 70),
                new Student(110, "Nithya", "IT", 5, 95, 93, 96)
        );

        System.out.println("STUDENT PERFORMANCE ANALYTICS");
        System.out.println("==============================");

        // 2. Display all students
        System.out.println("\n1. ALL STUDENTS");

        students.forEach(System.out::println);

        // 3. Filter students scoring above 75%
        System.out.println("\n2. STUDENTS ABOVE 75%");

        Predicate<Student> above75 =
                student -> student.percentage() > 75;

        students.stream()
                .filter(above75)
                .forEach(System.out::println);

        // 4. Calculate average percentage
        System.out.println("\n3. OVERALL AVERAGE");

        double averagePercentage = students.stream()
                .mapToDouble(Student::percentage)
                .average()
                .orElse(0.0);

        System.out.printf("Average Percentage: %.2f%%\n",
                averagePercentage);

        // 5. Find student with highest total marks
        System.out.println("\n4. TOPPER");

        Optional<Student> topper = students.stream()
                .max(Comparator.comparingDouble(Student::totalMarks));

        topper.ifPresentOrElse(
                student -> System.out.println(student),
                () -> System.out.println("No student records available.")
        );

        // 6. Group students by department
        System.out.println("\n5. STUDENTS GROUPED BY DEPARTMENT");

        Map<String, List<Student>> departmentGroups =
                students.stream()
                        .collect(Collectors.groupingBy(Student::department));

        departmentGroups.forEach((department, studentList) -> {
            System.out.println("\nDepartment: " + department);
            studentList.forEach(System.out::println);
        });

        // 7. Sort students by total marks in descending order
        System.out.println("\n6. STUDENTS SORTED BY TOTAL MARKS");

        students.stream()
                .sorted(Comparator.comparingDouble(Student::totalMarks)
                        .reversed())
                .forEach(student ->
                        System.out.println(student.studentName()
                                + " - Total Marks: " + student.totalMarks()));

        // 8. Search student using Optional
        System.out.println("\n7. STUDENT SEARCH");

        int searchId = 999;

        Optional<Student> searchedStudent = students.stream()
                .filter(student -> student.studentId() == searchId)
                .findFirst();

        searchedStudent.ifPresentOrElse(
                student -> System.out.println("Student Found: " + student),
                () -> System.out.println(
                        "Student with ID " + searchId + " not found.")
        );

        // 9. Department-wise performance report
        System.out.println("\n8. DEPARTMENT-WISE PERFORMANCE REPORT");

        departmentGroups.forEach((department, studentList) -> {

            double departmentAverage = studentList.stream()
                    .mapToDouble(Student::percentage)
                    .average()
                    .orElse(0.0);

            double highestTotal = studentList.stream()
                    .mapToDouble(Student::totalMarks)
                    .max()
                    .orElse(0.0);

            System.out.println("\nDepartment: " + department);
            System.out.println("Number of Students: " + studentList.size());

            System.out.printf("Average Percentage: %.2f%%\n",
                    departmentAverage);

            System.out.println("Highest Total Marks: " + highestTotal);
        });

        // 10. Generate performance report asynchronously
        System.out.println("\n9. ASYNCHRONOUS PERFORMANCE REPORT");

        CompletableFuture<Void> reportFuture =
                CompletableFuture.runAsync(() -> {

                    System.out.println(
                            "Generating report in background...");

                    departmentGroups.forEach((department, studentList) -> {

                        double average = studentList.stream()
                                .mapToDouble(Student::percentage)
                                .average()
                                .orElse(0.0);

                        System.out.printf(
                                "%s Department - Average: %.2f%%\n",
                                department, average);
                    });
                });

        reportFuture.join();

        System.out.println(
                "Asynchronous report generation completed.");
    }
}
