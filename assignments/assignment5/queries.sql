-- Assignment 5 - SQL and Database

-- 1. Database & Table Design (DDL)
CREATE DATABASE IF NOT EXISTS university_db;
USE university_db;

CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    enrollment_year INT NOT NULL,
    gpa DECIMAL(3, 2) CHECK (gpa BETWEEN 0.00 AND 4.00)
);

CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_code VARCHAR(10) UNIQUE NOT NULL,
    course_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    credits INT NOT NULL CHECK (credits > 0)
);

CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    numeric_grade DECIMAL(5, 2) CHECK (numeric_grade BETWEEN 0.00 AND 100.00),
    FOREIGN KEY (student_id) REFERENCES Student(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES Course(course_id) ON DELETE CASCADE
);

-- 2. Insert Sample Records (DML)
INSERT INTO Student (student_id, first_name, last_name, email, enrollment_year, gpa) VALUES
(1, 'Aarav', 'Sharma', 'aarav.sharma@uni.edu', 2023, 3.85),
(2, 'Priya', 'Patel', 'priya.patel@uni.edu', 2023, 3.92),
(3, 'Rohan', 'Verma', 'rohan.verma@uni.edu', 2024, 3.10),
(4, 'Ananya', 'Nair', 'ananya.nair@uni.edu', 2024, 3.65),
(5, 'Vikram', 'Singh', 'vikram.singh@uni.edu', 2022, 2.80),
(6, 'Meera', 'Iyer', 'meera.iyer@uni.edu', 2023, 3.75),
(7, 'Karthik', 'Reddy', 'karthik.reddy@uni.edu', 2025, 3.40),
(8, 'Sneha', 'Gupta', 'sneha.gupta@uni.edu', 2024, 3.55),
(9, 'Aditya', 'Joshi', 'aditya.joshi@uni.edu', 2022, 2.95),
(10, 'Divya', 'Menon', 'divya.menon@uni.edu', 2025, 3.88);

INSERT INTO Course (course_id, course_code, course_name, department, credits) VALUES
(101, 'CS101', 'Database Management Systems', 'Computer Science', 4),
(102, 'CS202', 'Data Structures and Algorithms', 'Computer Science', 4),
(103, 'MA105', 'Linear Algebra', 'Mathematics', 3),
(104, 'EC110', 'Microeconomics', 'Economics', 3),
(105, 'PH101', 'Quantum Mechanics', 'Physics', 4);

INSERT INTO Enrollment (enrollment_id, student_id, course_id, enrollment_date, numeric_grade) VALUES
(1001, 1, 101, '2026-01-15', 91.50),
(1002, 1, 102, '2026-01-15', 88.00),
(1003, 2, 101, '2026-01-16', 95.00),
(1004, 2, 103, '2026-01-16', 92.50),
(1005, 3, 101, '2026-01-17', 74.00),
(1006, 4, 102, '2026-01-17', 84.50),
(1007, 4, 104, '2026-01-18', 89.00),
(1008, 5, 103, '2026-01-18', 68.00),
(1009, 6, 101, '2026-01-19', 87.50),
(1010, 7, 104, '2026-01-20', 81.00),
(1011, 8, 102, '2026-01-20', 86.00),
(1012, 9, 104, '2026-01-21', 72.50);

-- 3. SELECT Queries (WHERE, IN, BETWEEN, LIKE)
-- 3A. WHERE
SELECT course_code, course_name, credits
FROM Course
WHERE department = 'Computer Science' AND credits = 4;

-- 3B. IN
SELECT student_id, first_name, last_name, enrollment_year
FROM Student
WHERE enrollment_year IN (2023, 2025);

-- 3C. BETWEEN
SELECT first_name, last_name, gpa
FROM Student
WHERE gpa BETWEEN 3.50 AND 4.00
ORDER BY gpa DESC;

-- 3D. LIKE
SELECT student_id, first_name, last_name, email
FROM Student
WHERE last_name LIKE 'S%' OR email LIKE '%patel%';

-- 4. INNER JOIN and LEFT JOIN Queries
-- 4A. INNER JOIN
SELECT 
    s.student_id,
    CONCAT(s.first_name, ' ', s.last_name) AS student_name,
    c.course_code,
    c.course_name,
    e.numeric_grade
FROM Student s
INNER JOIN Enrollment e ON s.student_id = e.student_id
INNER JOIN Course c ON e.course_id = c.course_id
ORDER BY s.student_id, c.course_code;

-- 4B. LEFT JOIN
SELECT 
    s.student_id,
    CONCAT(s.first_name, ' ', s.last_name) AS student_name,
    c.course_code,
    c.course_name,
    e.numeric_grade
FROM Student s
LEFT JOIN Enrollment e ON s.student_id = e.student_id
LEFT JOIN Course c ON e.course_id = c.course_id
ORDER BY s.student_id;

-- 5. Course-Wise Report (GROUP BY, HAVING, COUNT, AVG)
SELECT 
    c.course_code,
    c.course_name,
    c.department,
    COUNT(e.student_id) AS total_students,
    ROUND(AVG(e.numeric_grade), 2) AS average_grade
FROM Course c
LEFT JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_code, c.course_name, c.department
HAVING COUNT(e.student_id) >= 2 AND AVG(e.numeric_grade) > 80.00
ORDER BY average_grade DESC;

-- 6. Transaction Demonstration (COMMIT and ROLLBACK)
-- 6A. ROLLBACK
START TRANSACTION;
INSERT INTO Enrollment (enrollment_id, student_id, course_id, enrollment_date, numeric_grade)
VALUES (1013, 10, 105, '2026-02-01', 90.00);
SELECT * FROM Enrollment WHERE enrollment_id = 1013;
ROLLBACK;
SELECT * FROM Enrollment WHERE enrollment_id = 1013;

-- 6B. COMMIT
START TRANSACTION;
INSERT INTO Enrollment (enrollment_id, student_id, course_id, enrollment_date, numeric_grade)
VALUES (1014, 10, 101, '2026-02-02', 94.00);
UPDATE Student SET gpa = 3.91 WHERE student_id = 10;
COMMIT;
SELECT s.first_name, s.gpa, e.course_id, e.numeric_grade
FROM Student s
JOIN Enrollment e ON s.student_id = e.student_id
WHERE s.student_id = 10;
