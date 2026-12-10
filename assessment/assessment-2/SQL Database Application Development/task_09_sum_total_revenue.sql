-- TASK 9: Calculate total revenue collected from successful payments using SUM()

SELECT SUM(amount) AS total_collected_revenue
FROM Payment
WHERE payment_status = 'Success';

/*
OUTPUT:
+-------------------------+
| total_collected_revenue |
+-------------------------+
|               154500.00 |
+-------------------------+
1 row in set (0.00 sec)
*/
