-- TASK 8: Display courses having more than three enrollments using HAVING

SELECT c.course_id, c.course_name, COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
INNER JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;

/*
OUTPUT:
+-----------+-----------------------------+-------------------+
| course_id | course_name                 | total_enrollments |
+-----------+-----------------------------+-------------------+
|       201 | Full Stack Web Development  |                 4 |
|       203 | Database Management Systems |                 4 |
+-----------+-----------------------------+-------------------+
2 rows in set (0.00 sec)
*/
