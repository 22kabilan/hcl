-- TASK 7: Generate a course-wise enrollment report using GROUP BY and COUNT()

SELECT c.course_id, c.course_name, COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
LEFT JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;

/*
OUTPUT:
+-----------+-------------------------------+-------------------+
| course_id | course_name                   | total_enrollments |
+-----------+-------------------------------+-------------------+
|       201 | Full Stack Web Development    |                 4 |
|       202 | Machine Learning Fundamentals |                 3 |
|       203 | Database Management Systems   |                 4 |
|       204 | Cloud Computing with AWS      |                 2 |
|       205 | Python for Beginners          |                 2 |
+-----------+-------------------------------+-------------------+
5 rows in set (0.00 sec)
*/
