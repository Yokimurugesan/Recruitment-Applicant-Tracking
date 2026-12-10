USE online_course_db;

-- Insert 10 Students
INSERT INTO Student
(student_id, student_name, department, email, admission_date)
VALUES
(101, 'Arun', 'CSE', 'arun@gmail.com', '2026-06-10'),
(102, 'Priya', 'ECE', 'priya@gmail.com', '2026-06-11'),
(103, 'Kavin', 'IT', 'kavin@gmail.com', '2026-06-12'),
(104, 'Divya', 'CSE', 'divya@gmail.com', '2026-06-13'),
(105, 'Rahul', 'AIDS', 'rahul@gmail.com', '2026-06-14'),
(106, 'Anitha', 'ECE', 'anitha@gmail.com', '2026-06-15'),
(107, 'Vijay', 'IT', 'vijay@gmail.com', '2026-06-16'),
(108, 'Meena', 'CSE', 'meena@gmail.com', '2026-06-17'),
(109, 'Sanjay', 'AIDS', 'sanjay@gmail.com', '2026-06-18'),
(110, 'Nithya', 'IT', 'nithya@gmail.com', '2026-06-19');

-- Insert 5 Courses
INSERT INTO Course
(course_id, course_name, category, course_fee)
VALUES
(201, 'Java Programming', 'Programming', 8000.00),
(202, 'Python Programming', 'Programming', 6000.00),
(203, 'Database Management', 'Database', 5000.00),
(204, 'Machine Learning', 'AI', 15000.00),
(205, 'Web Development', 'Development', 12000.00);

-- Insert 15 Enrollments
INSERT INTO Enrollment
(enrollment_id, student_id, course_id, enrollment_date, status)
VALUES
(301, 101, 201, '2026-07-01', 'Completed'),
(302, 101, 203, '2026-07-02', 'Enrolled'),
(303, 102, 202, '2026-07-03', 'Completed'),
(304, 102, 204, '2026-07-04', 'Enrolled'),
(305, 103, 201, '2026-07-05', 'Enrolled'),
(306, 104, 203, '2026-07-06', 'Completed'),
(307, 104, 205, '2026-07-07', 'Enrolled'),
(308, 105, 204, '2026-07-08', 'Enrolled'),
(309, 106, 202, '2026-07-09', 'Completed'),
(310, 107, 201, '2026-07-10', 'Completed'),
(311, 107, 205, '2026-07-11', 'Enrolled'),
(312, 108, 203, '2026-07-12', 'Enrolled'),
(313, 109, 204, '2026-07-13', 'Completed'),
(314, 110, 201, '2026-07-14', 'Enrolled'),
(315, 110, 205, '2026-07-15', 'Completed');

-- Insert 15 Payment Records
INSERT INTO Payment
(payment_id, enrollment_id, amount, payment_date, payment_status)
VALUES
(401, 301, 8000.00, '2026-07-01', 'Successful'),
(402, 302, 5000.00, '2026-07-02', 'Pending'),
(403, 303, 6000.00, '2026-07-03', 'Successful'),
(404, 304, 15000.00, NULL, 'Pending'),
(405, 305, 8000.00, '2026-07-05', 'Failed'),
(406, 306, 5000.00, '2026-07-06', 'Successful'),
(407, 307, 12000.00, '2026-07-07', 'Pending'),
(408, 308, 15000.00, NULL, 'Pending'),
(409, 309, 6000.00, '2026-07-09', 'Successful'),
(410, 310, 8000.00, '2026-07-10', 'Successful'),
(411, 311, 12000.00, NULL, 'Pending'),
(412, 312, 5000.00, '2026-07-12', 'Failed'),
(413, 313, 15000.00, '2026-07-13', 'Successful'),
(414, 314, 8000.00, NULL, 'Pending'),
(415, 315, 12000.00, '2026-07-15', 'Successful');
