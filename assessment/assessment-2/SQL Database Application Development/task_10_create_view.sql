-- TASK 10: Create a VIEW for student name, course name, enrollment date, & payment status

CREATE VIEW Student_Enrollment_Payment_View AS
SELECT 
    s.student_name,
    c.course_name,
    e.enrollment_date,
    COALESCE(p.payment_status, 'Unpaid') AS payment_status
FROM Enrollment e
INNER JOIN Student s ON e.student_id = s.student_id
INNER JOIN Course c ON e.course_id = c.course_id
LEFT JOIN Payment p ON e.enrollment_id = p.enrollment_id;

-- Verify View output:
SELECT * FROM Student_Enrollment_Payment_View;

/*
OUTPUT:
Query OK, 0 rows affected (0.02 sec)

+----------------+-------------------------------+-----------------+----------------+
| student_name   | course_name                   | enrollment_date | payment_status |
+----------------+-------------------------------+-----------------+----------------+
| Aarav Sharma   | Full Stack Web Development    | 2026-01-10      | Success        |
| Aarav Sharma   | Database Management Systems   | 2026-01-12      | Success        |
| Priya Nair     | Full Stack Web Development    | 2026-01-14      | Success        |
| Priya Nair     | Machine Learning Fundamentals | 2026-01-15      | Pending        |
| Priya Nair     | Database Management Systems   | 2026-01-18      | Success        |
| Rohan Verma    | Database Management Systems   | 2026-01-20      | Success        |
| Ananya Iyer    | Machine Learning Fundamentals | 2026-01-22      | Success        |
| Ananya Iyer    | Cloud Computing with AWS      | 2026-01-25      | Failed         |
| Vikram Patel   | Python for Beginners          | 2026-02-01      | Success        |
| Meera Krishnan | Full Stack Web Development    | 2026-02-03      | Success        |
| Meera Krishnan | Database Management Systems   | 2026-02-05      | Pending        |
| Karthik Reddy  | Full Stack Web Development    | 2026-02-08      | Success        |
| Karthik Reddy  | Python for Beginners          | 2026-02-10      | Failed         |
| Sneha Gupta    | Machine Learning Fundamentals | 2026-02-12      | Success        |
| Sneha Gupta    | Cloud Computing with AWS      | 2026-02-14      | Success        |
+----------------+-------------------------------+-----------------+----------------+
15 rows in set (0.00 sec)
*/
