# Assignment 5 - SQL and Database

In this assignment, created a small university database with three tables (`Student`, `Course`, and `Enrollment`) and practiced writing different SQL queries like joins, filtering, grouping, and transactions.

## Files in this folder
- `queries.sql` - Contains all the SQL commands (CREATE TABLE, INSERT, SELECT, JOIN, GROUP BY, COMMIT/ROLLBACK).
- `output.txt` - Contains the output results after running the queries.
- `README.md` - This file explaining the project.

## assignment
1. **Created Tables**: Made `Student`, `Course`, and `Enrollment` tables using Primary Keys and Foreign Keys (`ON DELETE CASCADE`).
2. **Inserted Data**: Added 10 students, 5 courses, and 12 enrollment records.
3. **SELECT Queries**: Practiced filtering data using `WHERE`, `IN`, `BETWEEN`, and `LIKE`.
4. **Joins**: Used `INNER JOIN` to see enrolled students and `LEFT JOIN` to also show students who haven't enrolled in any course yet.
5. **Group By & Having**: Made a course-wise report using `COUNT()` and `AVG()` to check average grades per course.
6. **Transactions**: Tested `START TRANSACTION`, `ROLLBACK` (to undo an insert), and `COMMIT` (to save changes).

## How to run
1. Open your SQL tool (MySQL Workbench, PostgreSQL, or SQLite).
2. Run the code inside `queries.sql` step by step.
3. Check `output.txt` to compare the results.