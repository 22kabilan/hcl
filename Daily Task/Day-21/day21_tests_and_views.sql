-- Day 21 Assignment: Constraints, Composite Index, View & Cascading Delete Tests

-- 1. CONSTRAINT REJECTION TESTS (Expected to fail with IntegrityError)
-- NOT NULL:
INSERT INTO customers VALUES (7, 'Test', 'User', NULL, '2026-04-01');
-- UNIQUE:
INSERT INTO customers VALUES (7, 'Dup', 'User', 'alice.j@example.com', '2026-04-01');
-- CHECK (unit_price > 0):
INSERT INTO products VALUES (109, 'Free Item', 1, 1, -10.00, 5);
-- CHECK (stock_quantity >= 0):
INSERT INTO products VALUES (109, 'Bad Stock', 1, 1, 10.00, -5);
-- CHECK (status IN (...)):
INSERT INTO orders VALUES (1008, 1, '2026-04-01', 'LostInTransit', 50.00);
-- CHECK (quantity > 0):
INSERT INTO order_items VALUES (10, 1001, 101, 0, 199.99);
-- FOREIGN KEY:
INSERT INTO orders VALUES (1008, 999, '2026-04-01', 'Pending', 50.00);

-- 2. COMPOSITE INDEX & EXPLAIN BEFORE/AFTER
EXPLAIN QUERY PLAN
SELECT order_id, customer_id, order_date, total_amount
FROM orders
WHERE status = 'Completed' AND order_date >= '2026-02-01'
ORDER BY order_date DESC;

CREATE INDEX idx_orders_status_date ON orders (status, order_date);

EXPLAIN QUERY PLAN
SELECT order_id, customer_id, order_date, total_amount
FROM orders
WHERE status = 'Completed' AND order_date >= '2026-02-01'
ORDER BY order_date DESC;

-- 3. REPORTING VIEW
CREATE VIEW vw_category_sales_summary AS
SELECT
    cat.category_name,
    COUNT(DISTINCT o.order_id) AS total_completed_orders,
    SUM(oi.quantity) AS total_units_sold,
    ROUND(SUM(oi.quantity * oi.unit_price), 2) AS total_revenue
FROM categories cat
INNER JOIN products p ON cat.category_id = p.category_id
INNER JOIN order_items oi ON p.product_id = oi.product_id
INNER JOIN orders o ON oi.order_id = o.order_id
WHERE o.status = 'Completed'
GROUP BY cat.category_name;

SELECT * FROM vw_category_sales_summary ORDER BY total_revenue DESC;

-- 4. CASCADING DELETE TEST
SELECT COUNT(*) AS orders_before FROM orders WHERE customer_id = 1;
SELECT COUNT(*) AS order_items_before FROM order_items WHERE order_id IN (1001, 1002, 1003);

DELETE FROM customers WHERE customer_id = 1;

SELECT COUNT(*) AS orders_after FROM orders WHERE customer_id = 1;
SELECT COUNT(*) AS order_items_after FROM order_items WHERE order_id IN (1001, 1002, 1003);
