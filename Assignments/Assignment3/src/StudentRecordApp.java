
import java.util.ArrayList;
import java.util.Scanner;

public class StudentRecordApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<String> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT RECORD APPLICATION =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. View Student Count");
            System.out.println("4. Search Student");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();

                    if (name.isBlank()) {
                        System.out.println("Student name cannot be empty.");
                    } else {
                        students.add(name);
                        System.out.println("Student added successfully.");
                    }
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        System.out.println("\nStudent Records:");

                        for (int i = 0; i < students.size(); i++) {
                            System.out.println((i + 1) + ". " + students.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.println("Total Students: " + students.size());
                    break;

                case 4:
                    System.out.print("Enter student name to search: ");
                    String searchName = scanner.nextLine();

                    if (students.contains(searchName)) {
                        System.out.println("Student found: " + searchName);
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 0:
                    System.out.println("Exiting application.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        scanner.close();
    }
}
