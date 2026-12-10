-- TASK 4: Display courses with fees between ₹5,000 and ₹20,000 using BETWEEN

SELECT course_id, course_name, category, course_fee
FROM Course
WHERE course_fee BETWEEN 5000.00 AND 20000.00;

/*
OUTPUT:
+-----------+-------------------------------+-----------+------------+
| course_id | course_name                   | category  | course_fee |
+-----------+-------------------------------+-----------+------------+
|       201 | Full Stack Web Development    | Software  |   15000.00 |
|       202 | Machine Learning Fundamentals | AI & Data |   18500.00 |
|       203 | Database Management Systems   | Core CS   |    8000.00 |
+-----------+-------------------------------+-----------+------------+
3 rows in set (0.00 sec)
*/
