USE assignment5_db;

-- WHERE
SELECT * FROM students
WHERE city = 'Coimbatore';

-- IN
SELECT * FROM students
WHERE city IN ('Chennai', 'Salem');

-- BETWEEN
SELECT * FROM courses
WHERE fee BETWEEN 4000 AND 6000;

-- LIKE
SELECT * FROM students
WHERE first_name LIKE 'A%';
