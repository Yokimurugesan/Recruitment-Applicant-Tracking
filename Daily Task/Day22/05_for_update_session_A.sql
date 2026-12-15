
-- Day 22: Prevent Lost Update
-- SESSION A

USE day22_transactions_db;

-- STEP 1: Start transaction
START TRANSACTION;

-- STEP 2: Lock the account row
SELECT balance
FROM accounts
WHERE account_id = 1
FOR UPDATE;

-- The row is now locked by Session A.
-- Expected balance: 700.00

-- STOP HERE.
-- Execute Session B's STEP 1 and STEP 2.
-- Session B should wait for this lock.

-- STEP 3: Withdraw Rs.100
UPDATE accounts
SET balance = balance - 100
WHERE account_id = 1;

-- STEP 4: Release lock and commit
COMMIT;

-- Session A completed successfully.
