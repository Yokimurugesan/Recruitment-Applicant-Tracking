USE online_course_db;

-- Task 10: Create VIEW for student, course and payment details
CREATE OR REPLACE VIEW StudentCoursePaymentView AS
SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.payment_status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
LEFT JOIN Payment p
    ON e.enrollment_id = p.enrollment_id;


-- Display VIEW records
SELECT * FROM StudentCoursePaymentView;


-- Task 11: Create INDEX on student_id in Enrollment table
CREATE INDEX idx_enrollment_student_id
ON Enrollment(student_id);


-- Verify INDEX
SHOW INDEX FROM Enrollment;
