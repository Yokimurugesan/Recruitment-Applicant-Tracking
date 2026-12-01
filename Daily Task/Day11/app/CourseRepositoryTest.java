public class CourseRepositoryTest {

    public static void main(String[] args) {

        CourseRepository repository = new CourseRepository();

        // 1. Add courses
        Course course1 = new Course(101, "Java", 3, 5000);
        Course course2 = new Course(102, "Python", 2, 4000);
        Course course3 = new Course(103, "SQL", 1, 2000);

        repository.addCourse(course1);
        repository.addCourse(course2);
        repository.addCourse(course3);

        System.out.println("Courses added successfully.");

        // 2. Display all courses
        System.out.println("\nAll Courses:");
        for (Course course : repository.getAllCourses()) {
            System.out.println(course);
        }

        // 3. Find course by ID
        System.out.println("\nSearching Course ID 102:");
        Course found = repository.findCourseById(102);

        if (found != null) {
            System.out.println(found);
        } else {
            System.out.println("Course not found.");
        }

        // 4. Delete course
        System.out.println("\nDeleting Course ID 103:");
        System.out.println("Deleted: " +
                repository.deleteCourseById(103));

        // 5. Test duplicate ID
        System.out.println("\nTesting duplicate ID:");
        try {
            repository.addCourse(
                new Course(101, "Java Advanced", 4, 7000)
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Duplicate rejected: " + e.getMessage());
        }

        // 6. Test null course
        System.out.println("\nTesting null course:");
        try {
            repository.addCourse(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Null rejected: " + e.getMessage());
        }

        // 7. Test invalid fee
        System.out.println("\nTesting invalid fee:");
        try {
            new Course(104, "Testing", 2, Double.NaN);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid fee rejected: " + e.getMessage());
        }

        // 8. Test unmodifiable list
        System.out.println("\nTesting list protection:");
        try {
            repository.getAllCourses().add(
                new Course(105, "C++", 2, 3000)
            );
        } catch (UnsupportedOperationException e) {
            System.out.println("Modification rejected.");
        }
    }
}