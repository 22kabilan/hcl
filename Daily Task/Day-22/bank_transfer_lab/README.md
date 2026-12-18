# Bank Transfer Lab (MySQL)

A small MySQL lab demonstrating:
1. A successful bank transfer with `COMMIT`
2. A failed transfer undone with `ROLLBACK`
3. The lost update problem using two MySQL sessions
4. Fixing the lost update with `SELECT ... FOR UPDATE`

## Requirements
- MySQL Server
- MySQL Workbench (or another SQL client that can open two connections)
- The `InnoDB` storage engine

## 1. Create the database

Open a MySQL session and run `01_setup.sql`.

It creates the `bank_lab` database and two accounts:

| Account ID | Name | Starting balance |
|---|---|---:|
| 101 | Kabilan | 10000.00 |
| 102 | Arun | 5000.00 |

## 2. COMMIT and ROLLBACK

Run `02_commit_rollback.sql`.

- The first transaction transfers 2000 from account 101 to 102 and commits it.
- The second transaction deducts 3000 from account 101, then deliberately rolls back.
- After the script, the balances should be 8000 and 7000.

`ROLLBACK` is issued explicitly. MySQL does not automatically roll back every transaction just because an individual SQL statement fails.

## 3. Demonstrate a lost update

Open **two separate MySQL sessions/connections**. Run the following statements in the order below. Do not run the whole session script in one go; pause at the indicated points.

First, in either session, reset account 101:

```sql
USE bank_lab;
UPDATE accounts SET balance = 8000.00 WHERE account_id = 101;
```

### Session 1
Run:

```sql
USE bank_lab;
SET SESSION TRANSACTION ISOLATION LEVEL REPEATABLE READ;
START TRANSACTION;
SELECT balance FROM accounts WHERE account_id = 101;
```

It should show `8000.00`. Leave this transaction open.

### Session 2
Run:

```sql
USE bank_lab;
SET SESSION TRANSACTION ISOLATION LEVEL REPEATABLE READ;
START TRANSACTION;
SELECT balance FROM accounts WHERE account_id = 101;
```

It should also show `8000.00`. Leave this transaction open.

### Back to Session 1
Run:

```sql
UPDATE accounts SET balance = 7000.00 WHERE account_id = 101;
COMMIT;
```

### Back to Session 2
Run:

```sql
UPDATE accounts SET balance = 6000.00 WHERE account_id = 101;
COMMIT;
```

Check the balance:

```sql
SELECT balance FROM accounts WHERE account_id = 101;
```

It will be `6000.00`, even though the two intended withdrawals total 3000 and the correct balance is `5000.00`. Session 2 overwrote Session 1's result with a value calculated from its stale read. This is the **lost update**.

## 4. Fix it with SELECT ... FOR UPDATE

Reset the balance again:

```sql
UPDATE accounts SET balance = 8000.00 WHERE account_id = 101;
```

Use the same two sessions. Run the statements in this exact order.

### Session 1
```sql
USE bank_lab;
START TRANSACTION;
SELECT balance FROM accounts WHERE account_id = 101 FOR UPDATE;
```

It returns `8000.00` and locks that row. Now run:

```sql
UPDATE accounts SET balance = balance - 1000.00 WHERE account_id = 101;
COMMIT;
```

### Session 2
While Session 1's transaction is still open, run:

```sql
USE bank_lab;
START TRANSACTION;
SELECT balance FROM accounts WHERE account_id = 101 FOR UPDATE;
```

This statement waits until Session 1 commits. After the lock is released, it returns the current balance (`7000.00`). Then run:

```sql
UPDATE accounts SET balance = balance - 2000.00 WHERE account_id = 101;
COMMIT;
```

Finally, check:

```sql
SELECT * FROM accounts;
```

Account 101 should now have `5000.00`. The row lock makes Session 2 wait and then read the latest committed balance.

## Important notes
- Run the two-session demonstrations using two genuinely separate connections to the same MySQL server and database.
- Do not close a session or issue `COMMIT`/`ROLLBACK` early during the demonstrations.
- If a query is waiting, let the other session finish and commit.
- `SELECT ... FOR UPDATE` must be used inside an active transaction.
- If your SQL client has autocommit enabled, `START TRANSACTION` still begins an explicit transaction.

## Files
- `01_setup.sql` — creates and populates the database
- `02_commit_rollback.sql` — demonstrates COMMIT and ROLLBACK
- `03_lost_update_session1.sql` — Session 1 statements for the lost update
- `04_lost_update_session2.sql` — Session 2 statements for the lost update
- `05_for_update_session1.sql` — Session 1 statements for the fix
- `06_for_update_session2.sql` — Session 2 statements for the fix
