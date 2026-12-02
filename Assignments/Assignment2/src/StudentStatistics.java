
import java.util.ArrayList;
import java.util.List;

public class StudentStatistics {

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

        long passedCount = students.stream()
                .filter(student -> student.getMarks() >= 50)
                .count();

        double highestMark = students.stream()
                .mapToDouble(Student::getMarks)
                .max()
                .orElse(0);

        double averageMark = students.stream()
                .mapToDouble(Student::getMarks)
                .average()
                .orElse(0);

        System.out.println("===== STUDENT STATISTICS =====");
        System.out.println("Total Students: " + students.size());
        System.out.println("Passed Students: " + passedCount);
        System.out.println("Highest Mark: " + highestMark);
        System.out.println("Average Mark: " + averageMark);
    }
}
