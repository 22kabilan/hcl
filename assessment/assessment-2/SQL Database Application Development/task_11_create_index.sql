-- TASK 11: Create an INDEX to improve student enrollment search performance

CREATE INDEX idx_enrollment_student_id ON Enrollment(student_id);

/*
OUTPUT:
Query OK, 0 rows affected (0.03 sec)
Records: 0  Duplicates: 0  Warnings: 0
*/
