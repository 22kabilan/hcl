-- TASK 3: Retrieve students belonging to a particular department using WHERE

SELECT student_id, student_name, department, email, admission_date
FROM Student
WHERE department = 'Computer Science';

/*
OUTPUT:
+------------+----------------+------------------+---------------------+----------------+
| student_id | student_name   | department       | email               | admission_date |
+------------+----------------+------------------+---------------------+----------------+
|        101 | Aarav Sharma   | Computer Science | aarav.sharma@edu.in | 2025-07-15     |
|        102 | Priya Nair     | Computer Science | priya.nair@edu.in   | 2025-07-16     |
|        106 | Meera Krishnan | Computer Science | meera.k@edu.in      | 2025-07-22     |
+------------+----------------+------------------+---------------------+----------------+
3 rows in set (0.00 sec)
*/
