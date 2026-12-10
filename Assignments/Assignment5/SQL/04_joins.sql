USE assignment5_db;

-- INNER JOIN
SELECT
    s.student_id,
    s.first_name,
    s.last_name,
    c.course_name,
    e.enrollment_date,
    e.marks,
    e.status
FROM students s
INNER JOIN enrollments e
    ON s.student_id = e.student_id
INNER JOIN courses c
    ON e.course_id = c.course_id
ORDER BY s.student_id;

-- LEFT JOIN
SELECT
    s.student_id,
    s.first_name,
    s.last_name,
    c.course_name,
    e.marks
FROM students s
LEFT JOIN enrollments e
    ON s.student_id = e.student_id
LEFT JOIN courses c
    ON e.course_id = c.course_id
ORDER BY s.student_id;
