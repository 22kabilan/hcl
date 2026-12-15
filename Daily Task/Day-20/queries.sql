-- Day 20 Assignment: 10 E-Commerce Reporting Queries
-- Q1: Customers with No Orders (LEFT JOIN + IS NULL)
SELECT 
    c.customer_id,
    c.first_name,
    c.last_name,
    c.email
FROM customers c
LEFT JOIN orders o 
    ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;

-- Q2: Total Revenue per Category (INNER JOIN + GROUP BY)
SELECT 
    cat.category_name,
    SUM(oi.quantity * oi.unit_price) AS total_revenue
FROM categories cat
INNER JOIN products p 
    ON cat.category_id = p.category_id
INNER JOIN order_items oi 
    ON p.product_id = oi.product_id
INNER JOIN orders o 
    ON oi.order_id = o.order_id
WHERE o.status = 'Completed'
GROUP BY cat.category_name
ORDER BY total_revenue DESC;

-- Q3: High-Value Categories (HAVING AVG > 100)
SELECT 
    cat.category_name,
    ROUND(AVG(oi.quantity * oi.unit_price), 2) AS avg_item_order_value
FROM categories cat
INNER JOIN products p 
    ON cat.category_id = p.category_id
INNER JOIN order_items oi 
    ON p.product_id = oi.product_id
GROUP BY cat.category_name
HAVING AVG(oi.quantity * oi.unit_price) > 100
ORDER BY avg_item_order_value DESC;

-- Q4: Employee-Manager Reporting Pairs (SELF JOIN)
SELECT 
    e.employee_id,
    CONCAT(e.first_name, ' ', e.last_name) AS employee_name,
    e.role AS employee_role,
    COALESCE(CONCAT(m.first_name, ' ', m.last_name), 'No Manager (Top Level)') AS manager_name
FROM employees e
LEFT JOIN employees m 
    ON e.manager_id = m.employee_id
ORDER BY manager_name, employee_name;

-- Q5: Unified Directory of Products and Suppliers (UNION)
SELECT 
    product_id AS entity_id,
    product_name AS entity_name,
    'Product' AS entity_type
FROM products

UNION

SELECT 
    supplier_id AS entity_id,
    supplier_name AS entity_name,
    'Supplier' AS entity_type
FROM suppliers
ORDER BY entity_type, entity_name;

-- Q6: Top 5 Best-Selling Products by Quantity (GROUP BY + LIMIT)
SELECT 
    p.product_id,
    p.product_name,
    SUM(oi.quantity) AS total_units_sold
FROM products p
INNER JOIN order_items oi 
    ON p.product_id = oi.product_id
GROUP BY p.product_id, p.product_name
ORDER BY total_units_sold DESC
LIMIT 5;

-- Q7: Monthly Order Count and Revenue Trend (2026)
SELECT 
    DATE_FORMAT(order_date, '%Y-%m') AS order_month,
    COUNT(order_id) AS total_orders,
    SUM(total_amount) AS monthly_revenue
FROM orders
WHERE order_date >= '2026-01-01' 
  AND order_date < '2027-01-01'
  AND status != 'Cancelled'
GROUP BY DATE_FORMAT(order_date, '%Y-%m')
ORDER BY order_month ASC;

-- Q8: Repeat Customers (HAVING COUNT >= 3)
SELECT 
    c.customer_id,
    c.first_name,
    c.last_name,
    COUNT(o.order_id) AS order_count,
    SUM(o.total_amount) AS lifetime_spend
FROM customers c
INNER JOIN orders o 
    ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.first_name, c.last_name
HAVING COUNT(o.order_id) >= 3
ORDER BY lifetime_spend DESC;

-- Q9: Unsold Inventory (LEFT JOIN + IS NULL)
SELECT 
    p.product_id,
    p.product_name,
    p.stock_quantity,
    s.supplier_name
FROM products p
LEFT JOIN order_items oi 
    ON p.product_id = oi.product_id
LEFT JOIN suppliers s 
    ON p.supplier_id = s.supplier_id
WHERE oi.order_item_id IS NULL;

-- Q10: Supplier Revenue Contribution (MULTI-TABLE JOIN + GROUP BY)
SELECT 
    s.supplier_id,
    s.supplier_name,
    s.country,
    COALESCE(SUM(oi.quantity * oi.unit_price), 0) AS total_supplier_revenue
FROM suppliers s
LEFT JOIN products p 
    ON s.supplier_id = p.supplier_id
LEFT JOIN order_items oi 
    ON p.product_id = oi.product_id
GROUP BY s.supplier_id, s.supplier_name, s.country
ORDER BY total_supplier_revenue DESC;

