
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;

public class StudentAssignment {

    public static void main(String[] args) {

        // Step 1: Store 10 students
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

        System.out.println("Total Students: " + students.size());

        // Step 2: Predicate - Filter students scoring 50 or above
        Predicate<Student> passedStudents =
                student -> student.getMarks() >= 50;

        // Step 3: Function - Convert Student into display String
        Function<Student, String> studentDisplay =
                student -> "ID: " + student.getStudentId()
                        + " | Name: " + student.getName()
                        + " | Marks: " + student.getMarks();

        // Step 4: Consumer - Print the display String
        Consumer<String> printStudent =
                display -> System.out.println(display);

        // Step 5: Execute the stream pipeline
        System.out.println("\nStudents who scored 50 or above:");

        students.stream()
                .filter(passedStudents)
                .map(studentDisplay)
                .forEach(printStudent);
    }
}
