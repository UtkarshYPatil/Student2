CREATE DATABASE IF NOT EXISTS fsd2;
USE fsd2;

CREATE TABLE IF NOT EXISTS accounts (
    acc_no INT PRIMARY KEY,
    holder_name VARCHAR(100) NOT NULL,
    balance DECIMAL(12, 2) NOT NULL
);

CREATE TABLE IF NOT EXISTS transactions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    from_acc INT NOT NULL,
    to_acc INT NOT NULL,
    amount DECIMAL(12, 2) NOT NULL,
    txn_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (from_acc) REFERENCES accounts(acc_no),
    FOREIGN KEY (to_acc) REFERENCES accounts(acc_no)
);

INSERT IGNORE INTO accounts VALUES
(1001, 'Aarav Sharma', 10000.00),
(1002, 'Diya Patel', 5000.00),
(1003, 'Rohan Kulkarni', 2500.00);
