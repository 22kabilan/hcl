-- TASK 5: Retrieve students enrolled in multiple courses using INNER JOIN

SELECT s.student_id, s.student_name, s.department, COUNT(e.course_id) AS total_courses
FROM Student s
INNER JOIN Enrollment e ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name, s.department
HAVING COUNT(e.course_id) > 1;

/*
OUTPUT:
+------------+----------------+------------------+---------------+
| student_id | student_name   | department       | total_courses |
+------------+----------------+------------------+---------------+
|        101 | Aarav Sharma   | Computer Science |             2 |
|        102 | Priya Nair     | Computer Science |             3 |
|        104 | Ananya Iyer    | Data Science     |             2 |
|        106 | Meera Krishnan | Computer Science |             2 |
|        107 | Karthik Reddy  | Electronics      |             2 |
|        108 | Sneha Gupta    | Data Science     |             2 |
+------------+----------------+------------------+---------------+
6 rows in set (0.00 sec)
*/
