package ciicc.bank.dao.impl;

import ciicc.bank.config.DatabaseConnection;
import ciicc.bank.dao.TransactionDAO;
import ciicc.bank.model.Transaction;
import ciicc.bank.model.TransactionType;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAOImpl implements TransactionDAO {

    private static final String SQL_INSERT = "INSERT INTO transactions " +
            "(account_number, transaction_type, amount, balance_after, reference_number, remarks) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

    private static final String SQL_FIND_BY_ACCOUNT ="SELECT transaction_id, account_number, transaction_type, " +
            "amount, balance_after, reference_number, remarks, created_at " +
            "FROM transactions WHERE account_number = ? ORDER BY created_at DESC";

    @Override
    public void saveTxn(Transaction transaction) throws SQLException {
        try (Connection conn = DatabaseConnection.getConnection()) {
            saveTxn(conn, transaction);
        }
    }

    @Override
    public void saveTxn(Connection conn, Transaction transaction) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, transaction.getAccountNumber());
            ps.setString(2, transaction.getTransactionType().name());
            ps.setBigDecimal(3, transaction.getAmount());
            ps.setBigDecimal(4, transaction.getBalanceAfter());
            ps.setString(5, transaction.getReferenceNumber());
            ps.setString(6, transaction.getRemarks());
            ps.executeUpdate();

        }
    }

    @Override
    public List<Transaction> findByAccountNumber(String accountNumber) throws SQLException {
        List<Transaction> results = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_ACCOUNT); ) {
            ps.setString(1,accountNumber);

            try (ResultSet resultSet = ps.executeQuery()) {
                while (resultSet.next()) {
                    results.add(mapRow(resultSet));
                }
            }
        }
        return results;
    }

    private Transaction mapRow(ResultSet resultSet) throws SQLException {
        return new Transaction(
                resultSet.getLong("transaction_id"),
                resultSet.getString("account_number"),
                TransactionType.valueOf(resultSet.getString("transaction_type")),
                resultSet.getBigDecimal("amount"),
                resultSet.getBigDecimal("balance_after"),
                resultSet.getString("reference_number"),
                resultSet.getString("remarks"),
                resultSet.getTimestamp("created_at").toLocalDateTime()
        );
    }
}
