
import java.util.ArrayList;
import java.util.List;

public class StudentRecordApp {

    public static void main(String[] args) {

        List<String> students = new ArrayList<>();

        students.add("Arun");
        students.add("Priya");
        students.add("Kavin");

        System.out.println("===== STUDENT RECORD APPLICATION =====");

        System.out.println("Student Records:");

        for (String student : students) {
            System.out.println(student);
        }

        System.out.println("Total Students: " + students.size());
        System.out.println("Student count feature implemented successfully.");
    }
}
