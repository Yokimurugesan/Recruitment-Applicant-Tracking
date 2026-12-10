USE assignment5_db;

INSERT INTO students
(first_name, last_name, email, city, admission_date)
VALUES
('Arun','Kumar','arun@example.com','Coimbatore','2026-06-01'),
('Priya','Sharma','priya@example.com','Chennai','2026-06-05'),
('Kavin','Raj','kavin@example.com','Salem','2026-06-10'),
('Divya','Suresh','divya@example.com','Coimbatore','2026-06-12'),
('Rahul','Verma','rahul@example.com','Erode','2026-06-15'),
('Anitha','Devi','anitha@example.com','Chennai','2026-06-18'),
('Vijay','Kumar','vijay@example.com','Salem','2026-06-20'),
('Meena','Ravi','meena@example.com','Erode','2026-06-22'),
('Sanjay','Raj','sanjay@example.com','Coimbatore','2026-06-25'),
('Nithya','Mohan','nithya@example.com','Chennai','2026-06-28');

INSERT INTO courses (course_name, duration_months, fee)
VALUES
('Java Programming',3,5000.00),
('Database Management',2,4000.00),
('Web Development',4,6000.00),
('Python Programming',3,4500.00),
('Data Analytics',5,7500.00);

INSERT INTO enrollments
(student_id, course_id, enrollment_date, marks, status)
VALUES
(1,1,'2026-07-01',85.00,'Completed'),
(1,2,'2026-07-02',78.00,'Completed'),
(2,1,'2026-07-03',92.00,'Completed'),
(2,3,'2026-07-04',88.00,'Completed'),
(3,2,'2026-07-05',75.00,'Completed'),
(3,4,'2026-07-06',81.00,'Completed'),
(4,1,'2026-07-07',89.00,'Completed'),
(4,5,'2026-07-08',95.00,'Completed'),
(5,3,'2026-07-09',72.00,'Completed'),
(5,4,'2026-07-10',80.00,'Completed'),
(6,2,'2026-07-11',91.00,'Completed'),
(6,5,'2026-07-12',87.00,'Completed'),
(7,1,'2026-07-13',68.00,'Completed'),
(8,3,'2026-07-14',83.00,'Completed'),
(9,5,'2026-07-15',90.00,'Completed');
