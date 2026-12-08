USE day20_ecommerce;

INSERT INTO customers VALUES
(1, 'Arun Kumar', 'arun@gmail.com', 'Chennai'),
(2, 'Priya Sharma', 'priya@gmail.com', 'Coimbatore'),
(3, 'Kavin Raj', 'kavin@gmail.com', 'Bangalore'),
(4, 'Divya S', 'divya@gmail.com', 'Chennai'),
(5, 'Rahul M', 'rahul@gmail.com', 'Mumbai'),
(6, 'Meena R', 'meena@gmail.com', 'Salem');

INSERT INTO orders VALUES
(101, 1, '2026-01-05', 'Delivered'),
(102, 2, '2026-01-08', 'Delivered'),
(103, 1, '2026-01-15', 'Shipped'),
(104, 3, '2026-02-02', 'Delivered'),
(105, 4, '2026-02-10', 'Pending'),
(106, 5, '2026-02-15', 'Delivered');

INSERT INTO categories VALUES
(1, 'Electronics'),
(2, 'Clothing'),
(3, 'Books'),
(4, 'Furniture');

INSERT INTO suppliers VALUES
(1, 'Tech World', 'Chennai'),
(2, 'Fashion Hub', 'Mumbai'),
(3, 'Book House', 'Delhi'),
(4, 'Home Needs', 'Coimbatore'),
(5, 'Global Supplies', 'Bangalore');

INSERT INTO products VALUES
(201, 'Laptop', 1, 1, 55000.00),
(202, 'Headphones', 1, 1, 2500.00),
(203, 'T-Shirt', 2, 2, 800.00),
(204, 'Jeans', 2, 2, 1800.00),
(205, 'SQL Book', 3, 3, 600.00),
(206, 'Java Book', 3, 3, 750.00),
(207, 'Office Chair', 4, 4, 4500.00),
(208, 'Desk', 4, 5, 7000.00);

INSERT INTO order_items VALUES
(1, 101, 201, 1, 55000.00),
(2, 101, 202, 2, 2500.00),
(3, 102, 203, 3, 800.00),
(4, 102, 205, 2, 600.00),
(5, 103, 204, 2, 1800.00),
(6, 103, 206, 1, 750.00),
(7, 104, 202, 1, 2500.00),
(8, 104, 207, 1, 4500.00),
(9, 105, 208, 1, 7000.00),
(10, 106, 201, 1, 55000.00);

-- Employee records for self join practice
INSERT INTO employees VALUES
(1, 'Meera', 'CEO', NULL),
(2, 'Arun', 'IT Manager', 1),
(3, 'Priya', 'HR Manager', 1),
(4, 'Kavin', 'Developer', 2),
(5, 'Divya', 'Recruiter', 3);
