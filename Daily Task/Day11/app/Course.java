
import java.util.Objects;

public class Course {

    private final int courseId;
    private String courseName;
    private int durationInMonths;
    private double fee;

    public Course(int courseId, String courseName,
                  int durationInMonths, double fee) {

        if (courseId <= 0) {
            throw new IllegalArgumentException(
                "Course ID must be positive."
            );
        }

        this.courseId = courseId;
        setCourseName(courseName);
        setDurationInMonths(durationInMonths);
        setFee(fee);
    }

    // Getter for courseId
    public int getCourseId() {
        return courseId;
    }

    // Getter and setter for courseName
    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Course name cannot be null or blank."
            );
        }
        this.courseName = courseName;
    }

    // Getter and setter for duration
    public int getDurationInMonths() {
        return durationInMonths;
    }

    public void setDurationInMonths(int durationInMonths) {
        if (durationInMonths <= 0) {
            throw new IllegalArgumentException(
                "Duration must be positive."
            );
        }
        this.durationInMonths = durationInMonths;
    }

    // Getter and setter for fee
    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        if (!Double.isFinite(fee) || fee <= 0) {
            throw new IllegalArgumentException(
                "Fee must be a positive finite value."
            );
        }
        this.fee = fee;
    }

    // Compare courses using courseId
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Course)) {
            return false;
        }

        Course other = (Course) obj;

        return courseId == other.courseId;
    }

    // Generate hash code
    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }

    // Convert object into readable text
    @Override
    public String toString() {
        return "Course{" +
                "courseId=" + courseId +
                ", courseName='" + courseName + '\'' +
                ", durationInMonths=" + durationInMonths +
                ", fee=" + fee +
                '}';
    }
}
