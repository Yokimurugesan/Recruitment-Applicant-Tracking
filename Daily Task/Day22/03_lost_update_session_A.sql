
-- Day 22: Lost Update Demonstration
-- SESSION A

USE day22_transactions_db;

-- STEP 1: Start transaction
START TRANSACTION;

-- STEP 2: Read current balance
SELECT balance
FROM accounts
WHERE account_id = 1;

-- Expected balance: 900.00

-- STOP HERE.
-- First execute Session B's STEP 1 and STEP 2.

-- STEP 3: After Session B has read 900,
-- update balance based on Session A's earlier read.
UPDATE accounts
SET balance = 800.00
WHERE account_id = 1;

-- STEP 4: Commit Session A
COMMIT;

-- Session A has withdrawn Rs.100.
