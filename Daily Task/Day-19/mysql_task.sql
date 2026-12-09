-- Day 19 MySQL Task: Employees & Departments

CREATE DATABASE IF NOT EXISTS company_db;
USE company_db;

CREATE TABLE departments (
    dept_id INT PRIMARY KEY,
    dept_name VARCHAR(50),
    location VARCHAR(50)
);

CREATE TABLE employees (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(50),
    job VARCHAR(50),
    salary INT,
    dept_id INT,
    FOREIGN KEY (dept_id) REFERENCES departments(dept_id)
);

-- Insert 5 Departments
INSERT INTO departments VALUES
(10, 'IT', 'Chennai'),
(20, 'HR', 'Bengaluru'),
(30, 'Sales', 'Mumbai'),
(40, 'Finance', 'Delhi'),
(50, 'Marketing', 'Pune');

-- Insert 30 Employees
INSERT INTO employees VALUES
(1, 'Aarav', 'Developer', 65000, 10),
(2, 'Ananya', 'Tester', 45000, 10),
(3, 'Rohan', 'HR Executive', 40000, 20),
(4, 'Meera', 'Sales Rep', 38000, 30),
(5, 'Arjun', 'Developer', 72000, 10),
(6, 'Kavya', 'Accountant', 52000, 40),
(7, 'Vikram', 'Team Lead', 90000, 10),
(8, 'Aditi', 'Marketing Exec', 42000, 50),
(9, 'Siddharth', 'Analyst', 58000, 40),
(10, 'Divya', 'Recruiter', 36000, 20),
(11, 'Aditya', 'Designer', 50000, 50),
(12, 'Sneha', 'Sales Manager', 80000, 30),
(13, 'Karthik', 'Developer', 68000, 10),
(14, 'Neha', 'HR Manager', 75000, 20),
(15, 'Rahul', 'Auditor', 61000, 40),
(16, 'Akash', 'Support Eng', 35000, 10),
(17, 'Pooja', 'Sales Rep', 39000, 30),
(18, 'Nikhil', 'Data Analyst', 64000, 10),
(19, 'Shruti', 'Content Writer', 37000, 50),
(20, 'Varun', 'Project Manager', 95000, 10),
(21, 'Abhishek', 'Tax Analyst', 54000, 40),
(22, 'Ritika', 'Tester', 46000, 10),
(23, 'Manish', 'SEO Exec', 41000, 50),
(24, 'Swathi', 'HR Executive', 43000, 20),
(25, 'Deepak', 'Sales Rep', 34000, 30),
(26, 'Amrita', 'Finance Lead', 85000, 40),
(27, 'Harish', 'Developer', 70000, 10),
(28, 'Tanvi', 'Brand Manager', 78000, 50),
(29, 'Gautam', 'Recruiter', 38000, 20),
(30, 'Ishita', 'Analyst', 56000, 40);

-- 12 Filtering & Sorting Queries

-- 1. Salary between 50000 and 80000
SELECT * FROM employees WHERE salary BETWEEN 50000 AND 80000;

-- 2. Names starting with 'A'
SELECT * FROM employees WHERE emp_name LIKE 'A%';

-- 3. Employees in dept 10 or 20
SELECT * FROM employees WHERE dept_id IN (10, 20);

-- 4. Sort employees by salary highest to lowest
SELECT * FROM employees ORDER BY salary DESC;

-- 5. Sort employees alphabetically by name
SELECT * FROM employees ORDER BY emp_name ASC;

-- 6. Salary greater than 70000
SELECT * FROM employees WHERE salary > 70000;

-- 7. Employees NOT in dept 10 and 30
SELECT * FROM employees WHERE dept_id NOT IN (10, 30);

-- 8. Job contains 'Developer'
SELECT * FROM employees WHERE job LIKE '%Developer%';

-- 9. Top 5 highest paid employees
SELECT * FROM employees ORDER BY salary DESC LIMIT 5;

-- 10. Salary less than 40000 in dept 30
SELECT * FROM employees WHERE salary < 40000 AND dept_id = 30;

-- 11. Names ending with 'a'
SELECT * FROM employees WHERE emp_name LIKE '%a';

-- 12. Join employees with department names
SELECT e.emp_name, e.job, e.salary, d.dept_name
FROM employees e
JOIN departments d ON e.dept_id = d.dept_id
ORDER BY e.salary DESC;

-- Safe Updates in a Transaction
START TRANSACTION;

-- Check rows before updating
SELECT * FROM employees WHERE dept_id = 10 AND salary < 50000;

-- Update salary
UPDATE employees SET salary = salary + 5000 WHERE dept_id = 10 AND salary < 50000;

-- Undo if mistake
ROLLBACK;

-- Run again and save permanently
START TRANSACTION;
UPDATE employees SET salary = salary + 5000 WHERE dept_id = 10 AND salary < 50000;
COMMIT;
