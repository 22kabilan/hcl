-- Run in MySQL Session 1.
USE bank_lab;

START TRANSACTION;
SELECT balance
FROM accounts
WHERE account_id = 101
FOR UPDATE;

-- The row is now locked by this transaction.
UPDATE accounts
SET balance = balance - 1000.00
WHERE account_id = 101;

COMMIT;
