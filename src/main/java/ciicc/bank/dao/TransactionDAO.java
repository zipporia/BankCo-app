package ciicc.bank.dao;

import ciicc.bank.model.Transaction;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public interface TransactionDAO {

    void saveTxn(Transaction transaction) throws SQLException;

    void saveTxn(Connection conn, Transaction transaction) throws SQLException;

    List<Transaction> findByAccountNumber(String accountNumber) throws SQLException;
}
