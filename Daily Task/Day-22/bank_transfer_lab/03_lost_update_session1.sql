-- Run in MySQL Session 1.
USE bank_lab;
SET SESSION TRANSACTION ISOLATION LEVEL REPEATABLE READ;

START TRANSACTION;
SELECT balance FROM accounts WHERE account_id = 101;

-- Pause here. Let Session 2 also read the balance.
-- After Session 2 has read 8000, run:
UPDATE accounts SET balance = 7000.00 WHERE account_id = 101;
COMMIT;
