-- Day 21 Assignment: E-Commerce Schema with Constraints & Cascades
PRAGMA foreign_keys = ON;

CREATE TABLE customers (
    customer_id INTEGER PRIMARY KEY,
    first_name TEXT NOT NULL,
    last_name TEXT NOT NULL,
    email TEXT NOT NULL UNIQUE,
    signup_date TEXT NOT NULL
);

CREATE TABLE categories (
    category_id INTEGER PRIMARY KEY,
    category_name TEXT NOT NULL UNIQUE
);

CREATE TABLE suppliers (
    supplier_id INTEGER PRIMARY KEY,
    supplier_name TEXT NOT NULL UNIQUE,
    contact_email TEXT NOT NULL UNIQUE,
    country TEXT NOT NULL
);

CREATE TABLE products (
    product_id INTEGER PRIMARY KEY,
    product_name TEXT NOT NULL,
    category_id INTEGER NOT NULL,
    supplier_id INTEGER NOT NULL,
    unit_price REAL NOT NULL CHECK (unit_price > 0),
    stock_quantity INTEGER NOT NULL CHECK (stock_quantity >= 0),
    FOREIGN KEY (category_id) REFERENCES categories(category_id),
    FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id)
);

CREATE TABLE orders (
    order_id INTEGER PRIMARY KEY,
    customer_id INTEGER NOT NULL,
    order_date TEXT NOT NULL,
    status TEXT NOT NULL CHECK (status IN ('Pending', 'Completed', 'Shipped', 'Cancelled')),
    total_amount REAL NOT NULL CHECK (total_amount >= 0),
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE CASCADE
);

CREATE TABLE order_items (
    order_item_id INTEGER PRIMARY KEY,
    order_id INTEGER NOT NULL,
    product_id INTEGER NOT NULL,
    quantity INTEGER NOT NULL CHECK (quantity > 0),
    unit_price REAL NOT NULL CHECK (unit_price > 0),
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

CREATE TABLE employees (
    employee_id INTEGER PRIMARY KEY,
    first_name TEXT NOT NULL,
    last_name TEXT NOT NULL,
    role TEXT NOT NULL,
    manager_id INTEGER,
    FOREIGN KEY (manager_id) REFERENCES employees(employee_id) ON DELETE SET NULL
);

-- Valid Seed Data (from Day 20)
INSERT INTO customers VALUES
(1, 'Alice', 'Johnson', 'alice.j@example.com', '2025-11-10'),
(2, 'Bob', 'Smith', 'bob.smith@example.com', '2025-12-05'),
(3, 'Charlie', 'Brown', 'charlie.b@example.com', '2026-01-14'),
(4, 'Diana', 'Prince', 'diana.p@example.com', '2026-02-20'),
(5, 'Evan', 'Wright', 'evan.w@example.com', '2026-03-01'),
(6, 'Fiona', 'Gallagher', 'fiona.g@example.com', '2026-03-15');

INSERT INTO categories VALUES
(1, 'Electronics'),
(2, 'Home & Kitchen'),
(3, 'Apparel'),
(4, 'Books');

INSERT INTO suppliers VALUES
(1, 'TechNova Inc.', 'sales@technova.com', 'USA'),
(2, 'HomeComfort Co.', 'orders@homecomfort.com', 'Germany'),
(3, 'UrbanThreads Ltd.', 'info@urbanthreads.co.uk', 'UK'),
(4, 'GlobalBooks Dist.', 'supply@globalbooks.com', 'Canada'),
(5, 'UnusedSupply Corp.', 'contact@unusedsupply.com', 'India');

INSERT INTO products VALUES
(101, 'Wireless Noise-Canceling Headphones', 1, 1, 199.99, 45),
(102, '4K Mechanical Keyboard', 1, 1, 129.50, 30),
(103, 'Espresso Coffee Machine', 2, 2, 349.00, 15),
(104, 'Stainless Steel Cookware Set', 2, 2, 180.00, 20),
(105, 'Merino Wool Sweater', 3, 3, 85.00, 60),
(106, 'Classic Denim Jacket', 3, 3, 75.00, 50),
(107, 'Data Engineering Fundamentals', 4, 4, 45.00, 100),
(108, 'Smart Fitness Watch (Unsold)', 1, 1, 249.99, 25);

INSERT INTO orders VALUES
(1001, 1, '2026-01-15', 'Completed', 329.49),
(1002, 1, '2026-02-10', 'Completed', 349.00),
(1003, 1, '2026-03-05', 'Completed', 170.00),
(1004, 2, '2026-01-22', 'Completed', 180.00),
(1005, 2, '2026-03-12', 'Completed', 120.00),
(1006, 3, '2026-02-28', 'Completed', 199.99),
(1007, 4, '2026-03-18', 'Cancelled', 349.00);

INSERT INTO order_items VALUES
(1, 1001, 101, 1, 199.99),
(2, 1001, 102, 1, 129.50),
(3, 1002, 103, 1, 349.00),
(4, 1003, 105, 2, 85.00),
(5, 1004, 104, 1, 180.00),
(6, 1005, 106, 1, 75.00),
(7, 1005, 107, 1, 45.00),
(8, 1006, 101, 1, 199.99),
(9, 1007, 103, 1, 349.00);

INSERT INTO employees VALUES
(1, 'Sarah', 'Connor', 'CEO', NULL),
(2, 'John', 'Doe', 'VP of Sales', 1),
(3, 'Jane', 'Roe', 'VP of Operations', 1),
(4, 'Mike', 'Ross', 'Account Executive', 2),
(5, 'Rachel', 'Zane', 'Supply Chain Analyst', 3);
