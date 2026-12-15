
-- Day 22: Reset account for concurrency testing

USE day22_transactions_db;

-- Reset Arun's balance to Rs.900
UPDATE accounts
SET balance = 900.00
WHERE account_id = 1;

-- Verify starting balance
SELECT * FROM accounts
WHERE account_id = 1;
