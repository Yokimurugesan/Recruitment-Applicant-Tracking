
CREATE DATABASE IF NOT EXISTS day18_college_db;

USE day18_college_db;

-- 1. Student table
CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL
);

-- 2. Faculty table
CREATE TABLE Faculty (
    faculty_id INT PRIMARY KEY,
    faculty_name VARCHAR(100) NOT NULL
);

-- 3. Course table
CREATE TABLE Course (
    course_id VARCHAR(10) PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    faculty_id INT NOT NULL,
    fee DECIMAL(10,2) NOT NULL CHECK (fee >= 0),
    FOREIGN KEY (faculty_id) REFERENCES Faculty(faculty_id)
);

-- 4. Registration table
CREATE TABLE Registration (
    student_id INT,
    course_id VARCHAR(10),
    registration_date DATE NOT NULL,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES Student(student_id),
    FOREIGN KEY (course_id) REFERENCES Course(course_id)
);

-- Insert sample students
INSERT INTO Student VALUES
(101, 'Arun'),
(102, 'Meena'),
(103, 'Kavin');

-- Insert sample faculty
INSERT INTO Faculty VALUES
(1, 'Ravi'),
(2, 'Kumar');

-- Insert sample courses
INSERT INTO Course VALUES
('C01', 'Java', 1, 3000.00),
('C02', 'SQL', 2, 2500.00);

-- Insert registrations
INSERT INTO Registration VALUES
(101, 'C01', '2026-12-05'),
(101, 'C02', '2026-12-05'),
(102, 'C01', '2026-12-05'),
(103, 'C02', '2026-12-05');

-- Display registration details
SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    f.faculty_name,
    c.fee
FROM Registration r
JOIN Student s ON r.student_id = s.student_id
JOIN Course c ON r.course_id = c.course_id
JOIN Faculty f ON c.faculty_id = f.faculty_id;

-- Display courses registered by student 101
SELECT s.student_name, c.course_name
FROM Registration r
JOIN Student s ON r.student_id = s.student_id
JOIN Course c ON r.course_id = c.course_id
WHERE s.student_id = 101;
