-- TASK 6: Display all students, including those with no enrollments (LEFT JOIN)

SELECT s.student_id, s.student_name, s.department, e.enrollment_id, c.course_name, e.status
FROM Student s
LEFT JOIN Enrollment e ON s.student_id = e.student_id
LEFT JOIN Course c ON e.course_id = c.course_id;

/*
OUTPUT:
+------------+----------------+------------------+---------------+-------------------------------+-----------+
| student_id | student_name   | department       | enrollment_id | course_name                   | status    |
+------------+----------------+------------------+---------------+-------------------------------+-----------+
|        101 | Aarav Sharma   | Computer Science |           301 | Full Stack Web Development    | Active    |
|        101 | Aarav Sharma   | Computer Science |           302 | Database Management Systems   | Active    |
|        102 | Priya Nair     | Computer Science |           303 | Full Stack Web Development    | Active    |
|        102 | Priya Nair     | Computer Science |           304 | Machine Learning Fundamentals | Active    |
|        102 | Priya Nair     | Computer Science |           305 | Database Management Systems   | Completed |
|        103 | Rohan Verma    | Electronics      |           306 | Database Management Systems   | Active    |
|        104 | Ananya Iyer    | Data Science     |           307 | Machine Learning Fundamentals | Active    |
|        104 | Ananya Iyer    | Data Science     |           308 | Cloud Computing with AWS      | Active    |
|        105 | Vikram Patel   | Mechanical       |           309 | Python for Beginners          | Completed |
|        106 | Meera Krishnan | Computer Science |           310 | Full Stack Web Development    | Active    |
|        106 | Meera Krishnan | Computer Science |           311 | Database Management Systems   | Active    |
|        107 | Karthik Reddy  | Electronics      |           312 | Full Stack Web Development    | Active    |
|        107 | Karthik Reddy  | Electronics      |           313 | Python for Beginners          | Dropped   |
|        108 | Sneha Gupta    | Data Science     |           314 | Machine Learning Fundamentals | Active    |
|        108 | Sneha Gupta    | Data Science     |           315 | Cloud Computing with AWS      | Active    |
|        109 | Aditya Joshi   | Civil            |          NULL | NULL                          | NULL      |
|        110 | Divya Menon    | Mechanical       |          NULL | NULL                          | NULL      |
+------------+----------------+------------------+---------------+-------------------------------+-----------+
17 rows in set (0.00 sec)
*/
