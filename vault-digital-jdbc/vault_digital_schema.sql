-- 1. Create the Database
CREATE DATABASE vault_digital;
USE vault_digital;

-- 2. Create the Users Table
CREATE TABLE users (
                       user_id VARCHAR(50) PRIMARY KEY,
                       name VARCHAR(100) NOT NULL,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       phone VARCHAR(15) NOT NULL,
                       username VARCHAR(50) UNIQUE NOT NULL,
                       password VARCHAR(255) NOT NULL,
                       date_created DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 3. Create the Accounts Table
-- Notice the Foreign Key linking it to the users table
CREATE TABLE accounts (
                          account_number VARCHAR(10) PRIMARY KEY,
                          user_id VARCHAR(50),
                          account_type VARCHAR(20) DEFAULT 'SAVINGS',
                          balance DOUBLE NOT NULL DEFAULT 0.0,
                          date_created DATETIME DEFAULT CURRENT_TIMESTAMP,
                          FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- 4. Create the Transactions Table
CREATE TABLE transactions (
                              transaction_id INT AUTO_INCREMENT PRIMARY KEY,
                              account_number VARCHAR(10),
                              type VARCHAR(20) NOT NULL,
                              amount DOUBLE NOT NULL,
                              timestamp DATETIME DEFAULT CURRENT_TIMESTAMP,
                              FOREIGN KEY (account_number) REFERENCES accounts(account_number)
);