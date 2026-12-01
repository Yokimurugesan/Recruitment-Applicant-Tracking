

public class StudentVague {

    public String name;
    public int age;
    public String department;
    public int marks;

    public StudentVague(String name, int age, String department, int marks) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.marks = marks;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);
    }
}