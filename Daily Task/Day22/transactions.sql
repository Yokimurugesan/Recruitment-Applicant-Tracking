
-- =====================================================
-- DAY 22: SQL TRANSACTIONS
-- Bank Transfer Lab
-- Database: MySQL
-- =====================================================

CREATE DATABASE IF NOT EXISTS day22_transactions_db;
USE day22_transactions_db;

-- =====================================================
-- 1. CREATE ACCOUNTS TABLE
-- =====================================================

DROP TABLE IF EXISTS accounts;

CREATE TABLE accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(50) NOT NULL,
    balance DECIMAL(10,2) NOT NULL CHECK (balance >= 0)
);

-- Insert sample accounts
INSERT INTO accounts (account_id, account_holder, balance)
VALUES
(1, 'Arun', 1000.00),
(2, 'Priya', 500.00);

-- Display initial balances
SELECT * FROM accounts;


-- =====================================================
-- 2. SUCCESSFUL BANK TRANSFER USING COMMIT
-- Transfer Rs.100 from Arun to Priya
-- =====================================================

START TRANSACTION;

UPDATE accounts
SET balance = balance - 100
WHERE account_id = 1;

UPDATE accounts
SET balance = balance + 100
WHERE account_id = 2;

-- Permanently save both updates
COMMIT;

-- Verify successful transfer
SELECT * FROM accounts;


-- =====================================================
-- 3. FAILED TRANSFER SIMULATION USING ROLLBACK
-- Attempt to transfer Rs.200 to an invalid account
-- =====================================================

START TRANSACTION;

-- Debit Arun's account
UPDATE accounts
SET balance = balance - 200
WHERE account_id = 1;

-- Attempt to credit a non-existing account
UPDATE accounts
SET balance = balance + 200
WHERE account_id = 999;

-- The second UPDATE affects zero rows.
-- Treat this as a failed transfer.
-- Roll back the entire transaction.

ROLLBACK;

-- Verify that balances remain unchanged
SELECT * FROM accounts;



-- =====================================================
-- 4. SAVEPOINT DEMONSTRATION
-- =====================================================

START TRANSACTION;

-- First operation
UPDATE accounts
SET balance = balance - 50
WHERE account_id = 1;

-- Create savepoint
SAVEPOINT after_debit;

-- Second operation
UPDATE accounts
SET balance = balance + 50
WHERE account_id = 2;

-- Undo changes made after the savepoint
ROLLBACK TO SAVEPOINT after_debit;

-- Restore Arun's debit
UPDATE accounts
SET balance = balance + 50
WHERE account_id = 1;

-- Commit the balanced transaction
COMMIT;

-- Verify balances
SELECT * FROM accounts;



-- =====================================================
-- 5. AUTOCOMMIT STATUS
-- =====================================================

SELECT @@autocommit AS autocommit_status;


-- =====================================================
-- 6. ACID PROPERTIES
-- =====================================================

-- ATOMICITY:
-- All operations in a bank transfer succeed together
-- or are rolled back.

-- CONSISTENCY:
-- Account balances must remain valid.
-- CHECK constraint prevents negative balances.

-- ISOLATION:
-- Concurrent transactions should not interfere
-- incorrectly with one another.

-- DURABILITY:
-- Committed changes remain permanently saved.


-- =====================================================
-- 7. FINAL ACCOUNT BALANCE VERIFICATION
-- =====================================================

SELECT
    account_id,
    account_holder,
    balance
FROM accounts
ORDER BY account_id;
