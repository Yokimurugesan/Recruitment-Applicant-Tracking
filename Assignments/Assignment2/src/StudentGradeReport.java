
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StudentGradeReport {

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

        
        Function<Student, String> gradeFormatter = student ->
                String.format(
                        "ID: %d | Name: %-6s | Marks: %.1f | Grade: %s",
                        student.getStudentId(),
                        student.getName(),
                        student.getMarks(),
                        getGrade(student.getMarks())
                );

        String gradeDetails = students.stream()
                .map(gradeFormatter)
                .collect(Collectors.joining("\n"));

        String report = """
                ======================================
                     STUDENT PERFORMANCE REPORT
                ======================================
                Total Students: %d

                STUDENT GRADES
                --------------------------------------
                %s
                ======================================
                """.formatted(students.size(), gradeDetails);

        System.out.println(report);
    }

  
    private static String getGrade(double marks) {

        return switch ((int) marks / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            case 5 -> "E";
            default -> "F";
        };
    }
}
