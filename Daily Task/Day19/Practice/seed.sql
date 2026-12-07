USE day19_crud_practice;

INSERT INTO departments (department_id, department_name, location) VALUES
(1, 'IT', 'Chennai'),
(2, 'HR', 'Coimbatore'),
(3, 'Finance', 'Bangalore'),
(4, 'Marketing', 'Hyderabad'),
(5, 'Sales', 'Mumbai');

INSERT INTO employees
(employee_id, first_name, last_name, email, salary, hire_date, department_id, is_active)
VALUES
(101, 'Arun', 'Kumar', 'arun@example.com', 45000.00, '2023-01-10', 1, TRUE),
(102, 'Anitha', 'Ravi', 'anitha@example.com', 52000.00, '2022-03-15', 2, TRUE),
(103, 'Bala', 'Murugan', 'bala@example.com', 38000.00, '2024-02-20', 1, TRUE),
(104, 'Divya', 'Shree', 'divya@example.com', 65000.00, '2021-07-12', 3, TRUE),
(105, 'Ajay', 'Raj', 'ajay@example.com', 70000.00, '2020-05-18', 4, TRUE),
(106, 'Kavin', 'Kumar', 'kavin@example.com', 42000.00, '2023-09-01', 5, TRUE),
(107, 'Priya', 'Devi', 'priya@example.com', 58000.00, '2022-11-25', 2, TRUE),
(108, 'Ramesh', 'Babu', 'ramesh@example.com', 35000.00, '2024-04-05', 1, TRUE),
(109, 'Asha', 'Lakshmi', 'asha@example.com', 62000.00, '2021-08-19', 3, TRUE),
(110, 'Vijay', 'Kumar', 'vijay@example.com', 48000.00, '2023-06-22', 5, TRUE),
(111, 'Meena', 'K', 'meena@example.com', 55000.00, '2022-01-14', 4, TRUE),
(112, 'Suresh', 'M', 'suresh@example.com', 39000.00, '2024-03-11', 1, TRUE),
(113, 'Akash', 'S', 'akash@example.com', 75000.00, '2020-12-01', 3, TRUE),
(114, 'Nithya', 'R', 'nithya@example.com', 46000.00, '2023-10-16', 2, TRUE),
(115, 'Manoj', 'P', 'manoj@example.com', 51000.00, '2022-06-30', 5, TRUE),
(116, 'Abinaya', 'T', 'abinaya@example.com', 43000.00, '2023-02-08', 1, TRUE),
(117, 'Gokul', 'V', 'gokul@example.com', 68000.00, '2021-04-17', 4, TRUE),
(118, 'Lavanya', 'S', 'lavanya@example.com', 57000.00, '2022-09-09', 2, TRUE),
(119, 'Deepak', 'N', 'deepak@example.com', 32000.00, '2024-07-21', 5, TRUE),
(120, 'Akila', 'M', 'akila@example.com', 61000.00, '2021-02-13', 3, TRUE),
(121, 'Surya', 'K', 'surya@example.com', 49000.00, '2023-05-04', 1, TRUE),
(122, 'Aarthi', 'P', 'aarthi@example.com', 53000.00, '2022-12-12', 2, TRUE),
(123, 'Prakash', 'R', 'prakash@example.com', 72000.00, '2020-08-27', 4, TRUE),
(124, 'Sanjay', 'D', 'sanjay@example.com', 41000.00, '2023-11-19', 5, TRUE),
(125, 'Amala', 'J', 'amala@example.com', 64000.00, '2021-06-06', 3, TRUE),
(126, 'Hari', 'B', 'hari@example.com', 37000.00, '2024-01-25', 1, TRUE),
(127, 'Yamini', 'S', 'yamini@example.com', 59000.00, '2022-04-08', 2, TRUE),
(128, 'Akhil', 'M', 'akhil@example.com', 47000.00, '2023-07-14', 5, TRUE),
(129, 'Mohan', 'R', 'mohan@example.com', 66000.00, '2021-10-03', 4, TRUE),
(130, 'Sneha', 'V', 'sneha@example.com', 44000.00, '2023-12-20', 1, TRUE);
