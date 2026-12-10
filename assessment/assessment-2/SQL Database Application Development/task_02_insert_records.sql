-- TASK 2: Insert records (10 Students, 5 Courses, 15 Enrollments, 15 Payments)
-- Note: Student 109 and 110 are intentionally left without enrollments for Task 6.

INSERT INTO Student (student_id, student_name, department, email, admission_date) VALUES
(101, 'Aarav Sharma', 'Computer Science', 'aarav.sharma@edu.in', '2025-07-15'),
(102, 'Priya Nair', 'Computer Science', 'priya.nair@edu.in', '2025-07-16'),
(103, 'Rohan Verma', 'Electronics', 'rohan.verma@edu.in', '2025-07-18'),
(104, 'Ananya Iyer', 'Data Science', 'ananya.iyer@edu.in', '2025-07-20'),
(105, 'Vikram Patel', 'Mechanical', 'vikram.patel@edu.in', '2025-07-21'),
(106, 'Meera Krishnan', 'Computer Science', 'meera.k@edu.in', '2025-07-22'),
(107, 'Karthik Reddy', 'Electronics', 'karthik.r@edu.in', '2025-07-25'),
(108, 'Sneha Gupta', 'Data Science', 'sneha.gupta@edu.in', '2025-07-26'),
(109, 'Aditya Joshi', 'Civil', 'aditya.joshi@edu.in', '2025-07-28'),
(110, 'Divya Menon', 'Mechanical', 'divya.menon@edu.in', '2025-07-30');

INSERT INTO Course (course_id, course_name, category, course_fee) VALUES
(201, 'Full Stack Web Development', 'Software', 15000.00),
(202, 'Machine Learning Fundamentals', 'AI & Data', 18500.00),
(203, 'Database Management Systems', 'Core CS', 8000.00),
(204, 'Cloud Computing with AWS', 'Infrastructure', 22000.00),
(205, 'Python for Beginners', 'Programming', 4500.00);

INSERT INTO Enrollment (enrollment_id, student_id, course_id, enrollment_date, status) VALUES
(301, 101, 201, '2026-01-10', 'Active'),
(302, 101, 203, '2026-01-12', 'Active'),
(303, 102, 201, '2026-01-14', 'Active'),
(304, 102, 202, '2026-01-15', 'Active'),
(305, 102, 203, '2026-01-18', 'Completed'),
(306, 103, 203, '2026-01-20', 'Active'),
(307, 104, 202, '2026-01-22', 'Active'),
(308, 104, 204, '2026-01-25', 'Active'),
(309, 105, 205, '2026-02-01', 'Completed'),
(310, 106, 201, '2026-02-03', 'Active'),
(311, 106, 203, '2026-02-05', 'Active'),
(312, 107, 201, '2026-02-08', 'Active'),
(313, 107, 205, '2026-02-10', 'Dropped'),
(314, 108, 202, '2026-02-12', 'Active'),
(315, 108, 204, '2026-02-14', 'Active');

INSERT INTO Payment (payment_id, enrollment_id, amount, payment_date, payment_status) VALUES
(401, 301, 15000.00, '2026-01-10', 'Success'),
(402, 302, 8000.00,  '2026-01-12', 'Success'),
(403, 303, 15000.00, '2026-01-14', 'Success'),
(404, 304, 18500.00, '2026-01-15', 'Pending'),
(405, 305, 8000.00,  '2026-01-18', 'Success'),
(406, 306, 8000.00,  '2026-01-20', 'Success'),
(407, 307, 18500.00, '2026-01-22', 'Success'),
(408, 308, 22000.00, '2026-01-25', 'Failed'),
(409, 309, 4500.00,  '2026-02-01', 'Success'),
(410, 310, 15000.00, '2026-02-03', 'Success'),
(411, 311, 8000.00,  '2026-02-05', 'Pending'),
(412, 312, 15000.00, '2026-02-08', 'Success'),
(413, 313, 4500.00,  '2026-02-10', 'Failed'),
(414, 314, 18500.00, '2026-02-12', 'Success'),
(415, 315, 22000.00, '2026-02-14', 'Success');

/*
OUTPUT:
Query OK, 10 rows affected (0.01 sec) -- Student
Query OK, 5 rows affected (0.01 sec)  -- Course
Query OK, 15 rows affected (0.01 sec) -- Enrollment
Query OK, 15 rows affected (0.01 sec) -- Payment
*/
