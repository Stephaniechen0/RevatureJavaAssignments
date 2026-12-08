CREATE DATABASE IF NOT EXISTS banking_db;
USE banking_db;

-- DROP TABLE IF EXISTS transactions;
-- DROP TABLE IF EXISTS accounts;
-- DROP TABLE IF EXISTS customers;

CREATE TABLE IF NOT EXISTS customers (
	customer_id INT PRIMARY KEY AUTO_INCREMENT,
	customer_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(15) NOT NULL
);

CREATE TABLE IF NOT EXISTS accounts (
	account_number BIGINT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT NOT NULL,
    account_type VARCHAR(20) NOT NULL,
    balance DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    created_date DATE NOT NULL DEFAULT (CURRENT_DATE),
    
    CONSTRAINT fk_account_customer
    FOREIGN KEY (customer_id)
    REFERENCES customers(customer_id),
    
    CHECK (
		(account_type = 'SAVINGS' AND balance >= 100.00)
		OR
		(account_type = 'CURRENT' AND balance >= 0.00)
	)
) AUTO_INCREMENT = 1000000000;

CREATE TABLE IF NOT EXISTS transactions (
	transaction_id INT PRIMARY KEY AUTO_INCREMENT,
	account_number BIGINT NOT NULL,
	transaction_type VARCHAR(20) NOT NULL,
	amount DECIMAL(12,2) NOT NULL,
	transaction_reference VARCHAR(50),
	transaction_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_transaction_account
    FOREIGN KEY (account_number)
    REFERENCES accounts(account_number),
    
    CHECK (amount > 0)
);

SHOW TABLES;
SELECT * FROM accounts;
SELECT * FROM customers;
SELECT * FROM transactions;