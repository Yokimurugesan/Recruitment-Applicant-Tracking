
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OptionalStudentSearch {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Arun", 85));
        students.add(new Student(102, "Priya", 45));
        students.add(new Student(103, "Kavin", 72));
        students.add(new Student(104, "Divya", 38));
        students.add(new Student(105, "Rahul", 90));
        students.add(new Student(106, "Meena", 55));
        students.add(new Student(107, "Vijay", 30));
        students.add(new Student(108, "Anu", 68));
        students.add(new Student(109, "Ravi", 49));
        students.add(new Student(110, "Nila", 95));

        // Search for an existing student
        Optional<Student> foundStudent = findStudentById(students, 103);

        foundStudent.ifPresentOrElse(
                student -> System.out.println(
                        "Student Found: " + student.getName()),
                () -> System.out.println("Student not found.")
        );

        // Search for a student who does not exist
        Optional<Student> missingStudent = findStudentById(students, 999);

        missingStudent.ifPresentOrElse(
                student -> System.out.println(
                        "Student Found: " + student.getName()),
                () -> System.out.println(
                        "Student with ID 999 not found.")
        );
    }

    private static Optional<Student> findStudentById(
            List<Student> students, int studentId) {

        return students.stream()
                .filter(student -> student.getStudentId() == studentId)
                .findFirst();
    }
}
