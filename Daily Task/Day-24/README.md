# Laundry Service Management - SQL Practical

## Project overview
This beginner-friendly MySQL project models a small laundry business using exactly four tables:

1. `customers` - customer details.
2. `services` - available laundry services and their prices.
3. `orders` - services ordered by customers, including quantity, date and status.
4. `payments` - payment amount and payment status for each order.

The project includes sample records and ten example business questions with SQL solutions.

## Requirements
- MySQL Server 8.0 or later recommended.
- MySQL Workbench (or another MySQL client).

## Files
- `laundry_management.sql` - creates the database and four tables, inserts sample data, and runs the ten practice queries.
- `expected_output.txt` - expected results for the ten queries using the included sample data.
- `README.md` - these instructions.

## How to run in MySQL Workbench
1. Extract the ZIP file.
2. Open MySQL Workbench and connect to your local MySQL server.
3. Choose **File -> Open SQL Script**.
4. Select `laundry_management.sql`.
5. Click the lightning bolt to execute the script.
6. Check the **Action Output** panel for errors.
7. Run `SHOW TABLES;` if needed. It should list exactly four tables.
8. The script runs the ten business queries at the end. Click each result tab to inspect its output.

## Important: running the script more than once
The script uses `CREATE TABLE IF NOT EXISTS`, but the sample `INSERT` statements are not designed to be repeated. If you run the script again, duplicate phone numbers and other records may cause errors.

To start fresh, execute these statements first, in this order:

```sql
USE laundry_management;
DROP TABLE IF EXISTS payments;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS services;
DROP TABLE IF EXISTS customers;
```

Then run the full `laundry_management.sql` script again. Dropping the tables deletes their data.

## Table relationships
- One customer can place many orders: `orders.customer_id` references `customers.customer_id`.
- One service can be used in many orders: `orders.service_id` references `services.service_id`.
- Each order has at most one payment row in this practice design: `payments.order_id` is both a foreign key and UNIQUE.

## Concepts covered
- Database and table creation
- `PRIMARY KEY`, `FOREIGN KEY`, `UNIQUE`, `NOT NULL`, `CHECK`
- `INSERT`, `SELECT`, `WHERE`
- `ORDER BY`, `LIMIT`
- `COUNT`, `SUM`, `AVG`
- `GROUP BY`, `HAVING`
- `INNER JOIN`, `LEFT JOIN`
- Subqueries

## Notes about the sample data
- Order value is calculated as `quantity * service price`.
- Payment amounts are sample amounts and are not automatically calculated from order value.
- The Q5 total is the value of orders, not the amount of money actually collected.
- Q9 returns Karthik because he has no order.
- These are practice questions created for learning. Replace them with the trainer's actual ten questions if provided.
