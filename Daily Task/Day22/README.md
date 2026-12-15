# Day 22 – SQL Transactions

## Topics Covered

- SQL Transactions
- ACID Properties
- COMMIT and ROLLBACK
- START TRANSACTION
- SAVEPOINT
- AUTOCOMMIT
- Transaction Isolation
- Lost Update Problem
- SELECT ... FOR UPDATE
- Concurrent Transactions

## 1. Objective

Understand how database transactions maintain data consistency and reliability, especially when multiple users access and modify the same records simultaneously.

## 2. Bank Transfer Lab

### Database

`day22_transactions_db`

### Table: accounts

| Column | Data Type | Description |
|---|---|---|
| account_id | INT | Primary key |
| account_holder | VARCHAR(50) | Account holder name |
| balance | DECIMAL(10,2) | Account balance |

### Initial Records

| Account ID | Account Holder | Balance |
|---|---|---:|
| 1 | Arun | 1000.00 |
| 2 | Priya | 500.00 |

### Successful Transfer Using COMMIT

Transferred ₹100 from Arun to Priya.

- Arun's balance decreased by ₹100.
- Priya's balance increased by ₹100.
- COMMIT permanently saved both changes.

### Failed Transfer Using ROLLBACK

Attempted to transfer ₹200 to an invalid account.

- Arun's account was debited.
- The destination account did not exist.
- ROLLBACK cancelled the transaction.
- The original balances were preserved.

### SAVEPOINT Demonstration

Used SAVEPOINT to mark a point within a transaction.

- Performed a debit operation.
- Created a savepoint.
- Performed a credit operation.
- Used ROLLBACK TO SAVEPOINT.
- Restored the debit and committed a balanced transaction.

## 3. ACID Properties

| Property | Description |
|---|---|
| Atomicity | All transaction operations succeed together or are rolled back. |
| Consistency | Transactions preserve database rules and constraints. |
| Isolation | Concurrent transactions should not interfere incorrectly. |
| Durability | Committed changes remain permanently saved. |

## 4. Lost Update Problem

Demonstrated concurrent updates using two independent MySQL sessions.

### Scenario

Starting balance: ₹900

- Session A reads ₹900 and plans to withdraw ₹100.
- Session B also reads ₹900 and plans to withdraw ₹200.
- Both calculate their updates using the same old balance.
- The later update overwrites the earlier update.

### Result

| Description | Amount |
|---|---:|
| Starting balance | ₹900 |
| Expected balance | ₹600 |
| Actual balance | ₹700 |

The ₹100 withdrawal was lost because the second update overwrote the first update.

## 5. Preventing Lost Updates Using SELECT FOR UPDATE

Used `SELECT ... FOR UPDATE` to lock the account row during a transaction.

### Execution

1. Session A starts a transaction and locks the account row.
2. Session B attempts to lock the same row and waits.
3. Session A withdraws ₹100 and commits.
4. Session B obtains the lock and reads the updated balance.
5. Session B withdraws ₹200 and commits.

### Result

| Description | Amount |
|---|---:|
| Starting balance | ₹700 |
| Session A withdrawal | ₹100 |
| Session B withdrawal | ₹200 |
| Final balance | ₹400 |

The row lock ensures that both withdrawals are applied without overwriting one another.

## 6. SQL Files

| File | Description |
|---|---|
| `transactions.sql` | Bank transfer, COMMIT, ROLLBACK, SAVEPOINT, and ACID concepts |
| `02_reset_concurrency_test.sql` | Resets the account balance for concurrency testing |
| `03_lost_update_session_A.sql` | Session A lost update demonstration |
| `04_lost_update_session_B.sql` | Session B lost update demonstration |
| `05_for_update_session_A.sql` | Session A row-locking demonstration |
| `06_for_update_session_B.sql` | Session B row-locking demonstration |

## 7. Screenshots

The `Output` folder contains screenshots demonstrating:

- Successful bank transfer using COMMIT.
- Failed transaction using ROLLBACK.
- SAVEPOINT demonstration.
- Final account balances.
- Lost update using two MySQL sessions.
- Row locking using SELECT FOR UPDATE.
- Corrected final balance after concurrent transactions.

## 8. Learning Outcomes

- Understand transaction processing in MySQL.
- Apply COMMIT and ROLLBACK.
- Use SAVEPOINT for partial rollback.
- Understand the four ACID properties.
- Identify the lost update problem.
- Understand concurrent database access.
- Prevent lost updates using SELECT FOR UPDATE.

## Conclusion

This task demonstrates how SQL transactions maintain data consistency and how row-level locking protects critical database operations from concurrency problems.