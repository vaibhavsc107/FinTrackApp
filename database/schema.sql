CREATE DATABASE IF NOT EXISTS FinTrackDB;
USE FinTrackDB;

CREATE TABLE Users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE Transactions (
    trans_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    description VARCHAR(255),
    amount DECIMAL(10, 2),
    type ENUM('Income', 'Expense'),
    FOREIGN KEY (user_id) REFERENCES Users(user_id)
);