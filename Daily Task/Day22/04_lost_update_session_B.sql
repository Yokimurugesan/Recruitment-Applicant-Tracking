
-- Day 22: Lost Update Demonstration
-- SESSION B

USE day22_transactions_db;

-- STEP 1: Start transaction
START TRANSACTION;

-- STEP 2: Read current balance
SELECT balance
FROM accounts
WHERE account_id = 1;

-- Expected balance: 900.00
-- This is the old balance read before Session A commits.

-- STOP HERE.
-- Execute Session A's STEP 3 and STEP 4 first.

-- STEP 3: Write the result based on Session B's
-- earlier balance of 900 minus Rs.200.
UPDATE accounts
SET balance = 700.00
WHERE account_id = 1;

-- STEP 4: Commit Session B
COMMIT;

-- Session B has withdrawn Rs.200.

-- Check final balance
SELECT balance
FROM accounts
WHERE account_id = 1;

-- Actual result: 700.00
-- Expected result: 600.00
-- Rs.100 withdrawal was lost.
