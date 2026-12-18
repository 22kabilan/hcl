CREATE DATABASE IF NOT EXISTS bank_lab;
USE bank_lab;

DROP TABLE IF EXISTS accounts;

CREATE TABLE accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(50) NOT NULL,
    balance DECIMAL(10, 2) NOT NULL
) ENGINE = InnoDB;

INSERT INTO accounts (account_id, account_holder, balance) VALUES
(101, 'Kabilan', 10000.00),
(102, 'Arun', 5000.00);

SELECT * FROM accounts;
