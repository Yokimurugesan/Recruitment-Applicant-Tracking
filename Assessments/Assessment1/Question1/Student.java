public record Student(
        int studentId,
        String studentName,
        String department,
        int semester,
        double subject1Marks,
        double subject2Marks,
        double subject3Marks
) {

    // Calculate total marks
    public double totalMarks() {
        return subject1Marks + subject2Marks + subject3Marks;
    }

    // Calculate percentage
    public double percentage() {
        return totalMarks() / 3.0;
    }
}