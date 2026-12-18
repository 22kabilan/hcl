USE bank_lab;

-- Successful transfer: COMMIT saves both changes.
START TRANSACTION;

UPDATE accounts
SET balance = balance - 2000.00
WHERE account_id = 101;

UPDATE accounts
SET balance = balance + 2000.00
WHERE account_id = 102;

COMMIT;

SELECT * FROM accounts;

-- Forced failure simulation: undo the deduction with ROLLBACK.
START TRANSACTION;

UPDATE accounts
SET balance = balance - 3000.00
WHERE account_id = 101;

-- Simulated failure: stop the transfer and undo the first update.
ROLLBACK;

SELECT * FROM accounts;
