USE assignment5_db;

-- Create the separate transaction test table if needed
CREATE TABLE IF NOT EXISTS transaction_demo (
    id INT PRIMARY KEY,
    description VARCHAR(100) NOT NULL
) ENGINE = InnoDB;

-- ROLLBACK demonstration
START TRANSACTION;

INSERT INTO transaction_demo
VALUES (1, 'This record will be rolled back');

SELECT * FROM transaction_demo;

ROLLBACK;

SELECT * FROM transaction_demo;

-- COMMIT demonstration
START TRANSACTION;

INSERT INTO transaction_demo
VALUES (2, 'This record will be committed');

COMMIT;

SELECT * FROM transaction_demo;
