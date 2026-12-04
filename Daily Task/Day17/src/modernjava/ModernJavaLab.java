
package modernjava;

import java.util.List;
import java.util.Set;
import java.util.Map;


record Student(int id, String name, double marks) {

    Student {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }

        name = name.strip();
    }
}

sealed interface Shape permits Circle, Rectangle, Triangle {
}

record Circle(double radius) implements Shape {

    Circle {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive");
        }
    }
}

record Rectangle(double length, double width) implements Shape {

    Rectangle {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Dimensions must be positive");
        }
    }
}

record Triangle(double base, double height) implements Shape {

    Triangle {
        if (base <= 0 || height <= 0) {
            throw new IllegalArgumentException("Dimensions must be positive");
        }
    }
}

public class ModernJavaLab {

   
    static double calculateArea(Shape shape) {

        return switch (shape) {

            case Circle c ->
                Math.PI * c.radius() * c.radius();

            case Rectangle r ->
                r.length() * r.width();

            case Triangle t ->
                0.5 * t.base() * t.height();
        };
    }

    public static void main(String[] args) {

     
        Student student = new Student(101, "  Arun  ", 85);

        System.out.println("Student Details");
        System.out.println("ID: " + student.id());
        System.out.println("Name: " + student.name());
        System.out.println("Marks: " + student.marks());

       
        System.out.println("\nShape Areas");

        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(10, 5);
        Shape triangle = new Triangle(8, 6);

        System.out.println("Circle: " + calculateArea(circle));
        System.out.println("Rectangle: " + calculateArea(rectangle));
        System.out.println("Triangle: " + calculateArea(triangle));

      
        var customerName = "  Arun Kumar  ";

        System.out.println("\nModern String Methods");

        String cleanedName = customerName.strip();
        System.out.println("Cleaned Name: " + cleanedName);

        String input = "   ";
        System.out.println("Is input blank? " + input.isBlank());

        String details = "Java\nSQL\nSpring Boot";
        System.out.println("Number of lines: " + details.lines().count());

        System.out.println("Separator: " + "-".repeat(30));

        
        String invoiceEmail = """
                Hello %s,

                Your invoice has been generated successfully.

                Invoice Number: INV-101
                Amount: Rs. 2500

                Thank you for your purchase!
                """.formatted(cleanedName);

        System.out.println("\nInvoice Email");
        System.out.println(invoiceEmail);

       
        System.out.println("\nImmutable Collections");

        
        List<String> subjects = List.of("Java", "SQL", "DBMS");
        System.out.println("Subjects: " + subjects);

        Set<Integer> numbers = Set.of(10, 20, 30);
        System.out.println("Numbers: " + numbers);

      
        Map<Integer, String> students = Map.of(
                101, "Arun",
                102, "Kavin",
                103, "Meena"
        );

        System.out.println("Students: " + students);

        try {
            subjects.add("Python");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify immutable List!");
        }
    }
}
