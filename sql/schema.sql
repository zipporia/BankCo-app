-- =========================================================
-- Cornel Bank (BankCo)
-- Database Structure
-- =========================================================

CREATE DATABASE IF NOT EXISTS bankco_db;

USE bankco_db;


-- =========================================================
-- Accounts Table
-- =========================================================

    CREATE TABLE accounts (
      account_id BIGINT NOT NULL AUTO_INCREMENT,
      account_number VARCHAR(20) NOT NULL,
      account_name VARCHAR(100) NOT NULL,
      pin_hash VARCHAR(255) NOT NULL,
      balance DECIMAL(15,2) NOT NULL DEFAULT 0.00,
      created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
      updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
          ON UPDATE CURRENT_TIMESTAMP,

      PRIMARY KEY (account_id),
      UNIQUE KEY account_number (account_number),
      KEY idx_account_created_at (created_at)
    ) ENGINE=InnoDB
      DEFAULT CHARSET=utf8mb4
      COLLATE=utf8mb4_general_ci;


-- =========================================================
-- Transactions Table
-- =========================================================

    CREATE TABLE transactions (
      transaction_id BIGINT NOT NULL AUTO_INCREMENT,
      account_number VARCHAR(20) NOT NULL,
      transaction_type ENUM(
            'DEPOSIT',
            'WITHDRAW',
            'TRANSFER_IN',
            'TRANSFER_OUT'
      ) NOT NULL,
      amount DECIMAL(15,2) NOT NULL,
      balance_after DECIMAL(15,2) NOT NULL,
      reference_number VARCHAR(30) NOT NULL,
      remarks VARCHAR(255) DEFAULT NULL,
      created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

      PRIMARY KEY (transaction_id),
      UNIQUE KEY uq_reference_number (reference_number),
      KEY idx_txn_account_created (account_number, created_at),
      KEY idx_txn_type (transaction_type),

      CONSTRAINT fk_txn_account_number
          FOREIGN KEY (account_number)
              REFERENCES accounts(account_number)
    ) ENGINE=InnoDB
      DEFAULT CHARSET=utf8mb4
      COLLATE=utf8mb4_general_ci;