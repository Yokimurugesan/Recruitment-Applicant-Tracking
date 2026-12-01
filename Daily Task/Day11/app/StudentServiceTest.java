
import java.util.List;
import java.util.Optional;

public class StudentServiceTest {

    public static void main(String[] args) {

        StudentService service = new StudentService();

        // 1. Add students
        StudentSpecific s1 = new StudentSpecific(
            101, "Arun", 20, "AIDS", 85
        );

        StudentSpecific s2 = new StudentSpecific(
            102, "Priya", 21, "CSE", 90
        );

        service.addStudent(s1);
        service.addStudent(s2);

        System.out.println("Students added successfully.");

        // 2. Display all students
        List<StudentSpecific> students = service.getAllStudents();

        System.out.println("\nAll Students:");
        for (StudentSpecific student : students) {
            System.out.println(student);
        }

        // 3. Find student by ID
        Optional<StudentSpecific> result =
            service.findStudentById(101);

        System.out.println("\nSearch Student ID 101:");
        System.out.println(result.orElse(null));

        // 4. Update marks
        boolean updated = service.updateStudentMarks(101, 95);

        System.out.println("\nMarks updated: " + updated);
        System.out.println(service.findStudentById(101).orElse(null));

        // 5. Delete student
        boolean deleted = service.deleteStudentById(102);

        System.out.println("\nStudent deleted: " + deleted);

        // 6. Check remaining students
        System.out.println("\nRemaining Students:");
        for (StudentSpecific student : service.getAllStudents()) {
            System.out.println(student);
        }

        // 7. Test duplicate ID
        System.out.println("\nTesting duplicate ID:");

        try {
            service.addStudent(
                new StudentSpecific(101, "Kumar", 22, "IT", 75)
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Duplicate rejected: " + e.getMessage());
        }

        // 8. Test invalid marks
        System.out.println("\nTesting invalid marks:");

        try {
            service.updateStudentMarks(101, 150);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid marks rejected: " + e.getMessage());
        }
    }
}
