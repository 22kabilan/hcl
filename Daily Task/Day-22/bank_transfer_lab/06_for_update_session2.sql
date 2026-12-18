-- Run in MySQL Session 2 while Session 1's transaction is open.
USE bank_lab;

START TRANSACTION;
SELECT balance
FROM accounts
WHERE account_id = 101
FOR UPDATE;

-- This SELECT waits for Session 1 to COMMIT.
-- It then returns the latest balance (7000.00).
UPDATE accounts
SET balance = balance - 2000.00
WHERE account_id = 101;

COMMIT;

SELECT * FROM accounts;
