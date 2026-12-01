import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class StudentService {

    private final Map<Integer, StudentSpecific> students = new HashMap<>();

    public void addStudent(StudentSpecific student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }

        int id = student.getStudentId();

        if (students.containsKey(id)) {
            throw new IllegalArgumentException("Student ID already exists.");
        }

        students.put(id, student);
    }

    public List<StudentSpecific> getAllStudents() {
        return Collections.unmodifiableList(
            new ArrayList<>(students.values())
        );
    }

    public Optional<StudentSpecific> findStudentById(int studentId) {
        return Optional.ofNullable(students.get(studentId));
    }

    public boolean updateStudentMarks(int studentId, int marks) {
        StudentSpecific student = students.get(studentId);

        if (student == null) {
            return false;
        }

        student.setMarks(marks);
        return true;
    }

    public boolean deleteStudentById(int studentId) {
        return students.remove(studentId) != null;
    }
}