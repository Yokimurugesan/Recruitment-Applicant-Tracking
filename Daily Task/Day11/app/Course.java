import java.util.Objects;

public class Course {

    private int courseId;
    private String courseName;
    private int durationInMonths;
    private double fee;

    public Course(int courseId, String courseName, int durationInMonths, double fee) {
        setCourseId(courseId);
        setCourseName(courseName);
        setDurationInMonths(durationInMonths);
        setFee(fee);
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        if (courseId <= 0) {
            throw new IllegalArgumentException("Course ID must be positive.");
        }
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be null or blank.");
        }
        this.courseName = courseName;
    }

    public int getDurationInMonths() {
        return durationInMonths;
    }

    public void setDurationInMonths(int durationInMonths) {
        if (durationInMonths <= 0) {
            throw new IllegalArgumentException("Duration must be positive.");
        }
        this.durationInMonths = durationInMonths;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        if (!(fee > 0) || Double.isInfinite(fee)) {
            throw new IllegalArgumentException("Fee must be a positive finite value.");
        }
        this.fee = fee;
    }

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

    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }

    @Override
    public String toString() {
        return "Course{courseId=" + courseId
                + ", courseName='" + courseName + '\''
                + ", durationInMonths=" + durationInMonths
                + ", fee=" + fee
                + '}';
    }
}
