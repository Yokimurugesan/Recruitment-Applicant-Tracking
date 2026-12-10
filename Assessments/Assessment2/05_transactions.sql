USE online_course_db;

-- Task 12A: Demonstrate COMMIT

START TRANSACTION;

INSERT INTO Student
(student_id, student_name, department, email, admission_date)
VALUES
(111, 'Test Student', 'TEST', 'teststudent@gmail.com', '2026-07-20');

COMMIT;

-- Verify committed record
SELECT *
FROM Student
WHERE student_id = 111;


-- Task 12B: Demonstrate ROLLBACK

START TRANSACTION;

UPDATE Student
SET department = 'ROLLBACK_TEST'
WHERE student_id = 111;

-- Check temporary update
SELECT *
FROM Student
WHERE student_id = 111;

ROLLBACK;

-- Verify original value is restored
SELECT *
FROM Student
WHERE student_id = 111;


-- Clean up the test record
DELETE FROM Student
WHERE student_id = 111;
