-- TASK 13: Identify students who have enrolled but not completed payment

SELECT DISTINCT
    s.student_id,
    s.student_name,
    s.email,
    c.course_name,
    e.enrollment_id,
    COALESCE(p.payment_status, 'No Payment Record') AS payment_status
FROM Student s
INNER JOIN Enrollment e ON s.student_id = e.student_id
INNER JOIN Course c ON e.course_id = c.course_id
LEFT JOIN Payment p ON e.enrollment_id = p.enrollment_id
WHERE p.payment_status IS NULL OR p.payment_status <> 'Success';

/*
OUTPUT:
+------------+----------------+--------------------+-------------------------------+---------------+----------------+
| student_id | student_name   | email              | course_name                   | enrollment_id | payment_status |
+------------+----------------+--------------------+-------------------------------+---------------+----------------+
|        102 | Priya Nair     | priya.nair@edu.in  | Machine Learning Fundamentals |           304 | Pending        |
|        104 | Ananya Iyer    | ananya.iyer@edu.in | Cloud Computing with AWS      |           308 | Failed         |
|        106 | Meera Krishnan | meera.k@edu.in     | Database Management Systems   |           311 | Pending        |
|        107 | Karthik Reddy  | karthik.r@edu.in   | Python for Beginners          |           313 | Failed         |
+------------+----------------+--------------------+-------------------------------+---------------+----------------+
4 rows in set (0.00 sec)
*/
