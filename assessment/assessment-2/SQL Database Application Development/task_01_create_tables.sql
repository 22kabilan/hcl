-- TASK 1: Create all four tables with PK, FK, UNIQUE, and CHECK constraints

CREATE DATABASE IF NOT EXISTS CourseEnrollmentDB;
USE CourseEnrollmentDB;

CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    admission_date DATE NOT NULL
);

CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL CHECK (course_fee >= 0)
);

CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL CHECK (status IN ('Active', 'Completed', 'Dropped')),
    CONSTRAINT fk_student FOREIGN KEY (student_id) REFERENCES Student(student_id),
    CONSTRAINT fk_course FOREIGN KEY (course_id) REFERENCES Course(course_id),
    CONSTRAINT uq_student_course UNIQUE (student_id, course_id)
);

CREATE TABLE Payment (
    payment_id INT PRIMARY KEY,
    enrollment_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL CHECK (amount > 0),
    payment_date DATE NOT NULL,
    payment_status VARCHAR(20) NOT NULL CHECK (payment_status IN ('Success', 'Pending', 'Failed')),
    CONSTRAINT fk_enrollment FOREIGN KEY (enrollment_id) REFERENCES Enrollment(enrollment_id)
);

/*
OUTPUT:
Query OK, 0 rows affected (0.04 sec) -- Student
Query OK, 0 rows affected (0.03 sec) -- Course
Query OK, 0 rows affected (0.05 sec) -- Enrollment
Query OK, 0 rows affected (0.04 sec) -- Payment
*/
