USE online_course_db;

-- Task 3: Students from CSE department
SELECT *
FROM Student
WHERE department = 'CSE';


-- Task 4: Courses with fees between 5000 and 20000
SELECT *
FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;


-- Task 5: Students enrolled in multiple courses using INNER JOIN
SELECT
    s.student_id,
    s.student_name,
    COUNT(e.enrollment_id) AS total_courses
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(e.enrollment_id) > 1;


-- Task 6: All students including those without enrollments
SELECT
    s.student_id,
    s.student_name,
    e.enrollment_id,
    e.course_id
FROM Student s
LEFT JOIN Enrollment e
    ON s.student_id = e.student_id;


-- Task 7: Course-wise enrollment count
SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
LEFT JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;


-- Task 8: Courses with more than 3 enrollments
SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
INNER JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;


-- Task 9: Total successful payment revenue
SELECT
    SUM(amount) AS total_successful_revenue
FROM Payment
WHERE payment_status = 'Successful';


-- Task 13: Students with incomplete payments
SELECT
    s.student_id,
    s.student_name,
    e.enrollment_id,
    p.payment_status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
LEFT JOIN Payment p
    ON e.enrollment_id = p.enrollment_id
WHERE p.payment_status IS NULL
   OR p.payment_status IN ('Pending', 'Failed');
