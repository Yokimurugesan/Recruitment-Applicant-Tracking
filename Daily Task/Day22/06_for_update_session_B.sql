
-- Day 22: Prevent Lost Update
-- SESSION B

USE day22_transactions_db;

-- STEP 1: Start transaction
START TRANSACTION;

-- STEP 2: Request the same account row lock
SELECT balance
FROM accounts
WHERE account_id = 1
FOR UPDATE;

-- IMPORTANT:
-- This query waits while Session A holds the lock.
-- After Session A commits, this query continues.
-- It should return the updated balance: 600.00

-- STEP 3: Withdraw Rs.200
UPDATE accounts
SET balance = balance - 200
WHERE account_id = 1;

-- STEP 4: Commit
COMMIT;

-- Verify final balance
SELECT *
FROM accounts
WHERE account_id = 1;

-- Expected balance: 400.00
