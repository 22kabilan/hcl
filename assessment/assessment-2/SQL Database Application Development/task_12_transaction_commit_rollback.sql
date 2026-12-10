-- TASK 12: Demonstrate a transaction using COMMIT and ROLLBACK

-- Scenario A: Successful Enrollment & Payment (COMMIT)
START TRANSACTION;
INSERT INTO Enrollment (enrollment_id, student_id, course_id, enrollment_date, status)
VALUES (316, 109, 203, '2026-03-01', 'Active');

INSERT INTO Payment (payment_id, enrollment_id, amount, payment_date, payment_status)
VALUES (416, 316, 8000.00, '2026-03-01', 'Success');
COMMIT;

-- Scenario B: Failed Payment / Cancelled Enrollment (ROLLBACK)
START TRANSACTION;
INSERT INTO Enrollment (enrollment_id, student_id, course_id, enrollment_date, status)
VALUES (317, 110, 201, '2026-03-02', 'Active');

-- Suppose payment fails or is aborted before completion:
ROLLBACK;

-- Verification Query:
SELECT * FROM Enrollment WHERE enrollment_id IN (316, 317);

/*
OUTPUT:
Query OK, 0 rows affected (0.00 sec) -- COMMIT (Record 316 saved permanently)
Query OK, 0 rows affected (0.00 sec) -- ROLLBACK (Record 317 discarded)

+---------------+------------+-----------+-----------------+--------+
| enrollment_id | student_id | course_id | enrollment_date | status |
+---------------+------------+-----------+-----------------+--------+
|           316 |        109 |       203 | 2026-03-01      | Active |
+---------------+------------+-----------+-----------------+--------+
1 row in set (0.00 sec)
(Note: enrollment_id 317 does not appear because the transaction was rolled back.)
*/
