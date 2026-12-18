-- Run in MySQL Session 2.
USE bank_lab;
SET SESSION TRANSACTION ISOLATION LEVEL REPEATABLE READ;

START TRANSACTION;
SELECT balance FROM accounts WHERE account_id = 101;

-- Pause here until Session 1 has updated and committed.
-- Then run:
UPDATE accounts SET balance = 6000.00 WHERE account_id = 101;
COMMIT;

-- Check the lost update result:
SELECT balance FROM accounts WHERE account_id = 101;
