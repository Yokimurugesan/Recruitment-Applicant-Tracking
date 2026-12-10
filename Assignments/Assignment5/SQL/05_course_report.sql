USE assignment5_db;

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_students,
    ROUND(AVG(e.marks), 2) AS average_marks
FROM courses c
INNER JOIN enrollments e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) >= 2
ORDER BY c.course_id;
