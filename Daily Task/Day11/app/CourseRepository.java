import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CourseRepository {

    private final Map<Integer, Course> courses = new LinkedHashMap<>();

    public void addCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null.");
        }

        if (courses.containsKey(course.getCourseId())) {
            throw new IllegalArgumentException(
                "A course with ID " + course.getCourseId() + " already exists."
            );
        }

        courses.put(course.getCourseId(), course);
    }

    public Course findCourseById(int courseId) {
        return courses.get(courseId);
    }

    public List<Course> getAllCourses() {
        return Collections.unmodifiableList(
            new ArrayList<>(courses.values())
        );
    }

    public boolean deleteCourseById(int courseId) {
        return courses.remove(courseId) != null;
    }
}