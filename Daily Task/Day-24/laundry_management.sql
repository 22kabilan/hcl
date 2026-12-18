CREATE DATABASE IF NOT EXISTS laundry_management;
USE laundry_management;

-- 1. CUSTOMERS
CREATE TABLE IF NOT EXISTS customers (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) UNIQUE,
    address VARCHAR(200)
);

-- 2. SERVICES
CREATE TABLE IF NOT EXISTS services (
    service_id INT PRIMARY KEY AUTO_INCREMENT,
    service_name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    CHECK (price >= 0)
);

-- 3. ORDERS
CREATE TABLE IF NOT EXISTS orders (
    order_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT NOT NULL,
    service_id INT NOT NULL,
    order_date DATE NOT NULL,
    quantity INT NOT NULL,
    status VARCHAR(30) DEFAULT 'RECEIVED',
    CONSTRAINT fk_orders_customers
        FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
    CONSTRAINT fk_orders_services
        FOREIGN KEY (service_id) REFERENCES services(service_id),
    CHECK (quantity > 0)
);

-- 4. PAYMENTS
CREATE TABLE IF NOT EXISTS payments (
    payment_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL UNIQUE,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE,
    payment_status VARCHAR(30) DEFAULT 'PENDING',
    CONSTRAINT fk_payments_orders
        FOREIGN KEY (order_id) REFERENCES orders(order_id),
    CHECK (amount >= 0)
);

-- SAMPLE DATA
-- Customers
INSERT INTO customers (customer_name, phone, address) VALUES
('Arun', '9876543210', 'Chennai'),
('Bala', '9876543211', 'Coimbatore'),
('Charan', '9876543212', 'Erode'),
('Deepa', '9876543213', 'Salem'),
('Priya', '9876543214', 'Tiruppur'),
('Karthik', '9876543215', 'Chennai');

-- Services
INSERT INTO services (service_name, price) VALUES
('Washing', 20.00),
('Ironing', 10.00),
('Dry Cleaning', 100.00),
('Washing and Ironing', 30.00);

-- Orders
INSERT INTO orders
(customer_id, service_id, order_date, quantity, status) VALUES
(1, 1, '2026-12-01', 5, 'COMPLETED'),
(2, 2, '2026-12-02', 3, 'PROCESSING'),
(1, 3, '2026-12-03', 2, 'COMPLETED'),
(3, 1, '2026-12-04', 4, 'RECEIVED'),
(4, 4, '2026-12-05', 3, 'COMPLETED'),
(5, 2, '2026-12-06', 6, 'PROCESSING'),
(2, 3, '2026-12-07', 1, 'COMPLETED'),
(3, 4, '2026-12-08', 2, 'COMPLETED');

-- Payments
INSERT INTO payments
(order_id, amount, payment_date, payment_status) VALUES
(1, 100.00, '2026-12-01', 'PAID'),
(2, 30.00, '2026-12-02', 'PARTIAL'),
(3, 200.00, '2026-12-03', 'PAID'),
(4, 0.00, NULL, 'PENDING'),
(5, 90.00, '2026-12-05', 'PAID'),
(6, 60.00, '2026-12-06', 'PARTIAL'),
(7, 100.00, '2026-12-07', 'PAID'),
(8, 60.00, '2026-12-08', 'PAID');

-- CHECK THAT THERE ARE FOUR TABLES
SHOW TABLES;

-- =========================================================
-- TEN BUSINESS QUESTIONS AND SQL ANSWERS
-- Run each query separately to inspect its result.
-- =========================================================

-- Q1. Display all customers.
SELECT * FROM customers ORDER BY customer_id;

-- Q2. Find orders that are currently processing.
SELECT * FROM orders
WHERE status = 'PROCESSING'
ORDER BY order_id;

-- Q3. Display the five most recent orders.
SELECT * FROM orders
ORDER BY order_date DESC
LIMIT 5;

-- Q4. Find the total number of orders.
SELECT COUNT(*) AS total_orders
FROM orders;

-- Q5. Calculate the total value of all orders.
-- Formula: quantity multiplied by service price.
SELECT SUM(o.quantity * s.price) AS total_order_value
FROM orders o
JOIN services s ON o.service_id = s.service_id;

-- Q6. Count the number of orders placed by each customer.
-- LEFT JOIN also displays customers with zero orders.
SELECT c.customer_name,
       COUNT(o.order_id) AS total_orders
FROM customers c
LEFT JOIN orders o ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
ORDER BY c.customer_id;

-- Q7. Find customers who placed more than one order.
SELECT c.customer_name,
       COUNT(o.order_id) AS total_orders
FROM customers c
JOIN orders o ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
HAVING COUNT(o.order_id) > 1
ORDER BY c.customer_id;

-- Q8. Display customer names with their order and service details.
SELECT c.customer_name,
       o.order_id,
       s.service_name,
       o.quantity,
       o.status
FROM customers c
JOIN orders o ON c.customer_id = o.customer_id
JOIN services s ON o.service_id = s.service_id
ORDER BY o.order_id;

-- Q9. Find customers who have never placed an order.
SELECT c.customer_name
FROM customers c
LEFT JOIN orders o ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;

-- Q10. Find services priced above the average service price.
SELECT service_name, price
FROM services
WHERE price > (SELECT AVG(price) FROM services)
ORDER BY price;
