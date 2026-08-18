package ciicc.bank.dao.impl;

import ciicc.bank.config.DatabaseConnection;
import ciicc.bank.dao.AccountDAO;
import ciicc.bank.model.Account;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AccountDAOImpl implements AccountDAO {

    private static final String SQL_INSERT =
            "INSERT INTO accounts (account_number, account_name, pin_hash, balance) VALUES (?, ?, ?, ?)";

    private static final String SQL_FIND_BY_ACCOUNT_NUMBER =
            "SELECT account_id, account_number, account_name, pin_hash, balance, created_at, updated_at  " +
                    "FROM accounts WHERE account_number = ?";

    private static final String SQL_UPDATE_BALANCE = "UPDATE accounts SET balance = ? WHERE account_number = ?";

    private static final String SQL_FIND_ALL_ACCOUNT = "SELECT account_id, account_number, account_name, pin_hash, balance, created_at, updated_at" +
            " FROM accounts ORDER BY created_at";



    @Override
    public void createAccount(Account account) throws SQLException {

        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS);){

            ps.setString(1, account.getAccountNumber());
            ps.setString(2, account.getAccountName());
            ps.setString(3, account.getPinHash());
            ps.setBigDecimal(4, account.getBalance());
            ps.executeUpdate();

            try (ResultSet resultSet = ps.getGeneratedKeys()) {
                if (resultSet.next()) {
                    account.setAccountId(resultSet.getLong(1));
                }
            }
        }
    }

    @Override
    public Optional<Account> findByAccountNumber(String accountNumber) throws SQLException {

        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_ACCOUNT_NUMBER); ){

            ps.setString(1, accountNumber);

            try (ResultSet resultSet = ps.executeQuery()){
                if (resultSet.next()) {
                    return Optional.of(mapRow(resultSet));
                }
                return Optional.empty();
            }
        }
    }

    @Override
    public List<Account> findAllAccount() throws SQLException {
        List<Account> accounts = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_FIND_ALL_ACCOUNT);
            ResultSet resultSet = ps.executeQuery();) {

            while (resultSet.next()) {
                accounts.add(mapRow(resultSet));
            }
            return accounts;
        }
    }

    @Override
    public void updateBalance(String accountNumber, BigDecimal balance) throws SQLException {
        try (Connection conn = DatabaseConnection.getConnection()) {
            updateBalance(conn, accountNumber, balance);
        }
    }

    @Override
    public void updateBalance(Connection conn, String accountNumber, BigDecimal balance) throws SQLException {

        try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE_BALANCE)) {
            ps.setBigDecimal(1, balance);
            ps.setString(2, accountNumber);
            int rowsAffected = ps.executeUpdate();

            if (rowsAffected == 0) {
                throw new SQLException("Balance update affected 0 rows for account " + accountNumber);
            }
        }
    }


    private Account mapRow(ResultSet resultSet) throws SQLException {

        Account account = new Account();

        account.setAccountId(resultSet.getLong("account_id"));
        account.setAccountName(resultSet.getString("account_name"));
        account.setAccountNumber(resultSet.getString("account_number"));
        account.setPinHash(resultSet.getString("pin_hash"));
        account.setBalance(resultSet.getBigDecimal("balance"));

        Timestamp createdAt = resultSet.getTimestamp("created_at");
        if (createdAt != null) {
            account.setCreatedAt(createdAt.toLocalDateTime());
        }
        Timestamp updatedAt = resultSet.getTimestamp("updated_at");
        if (updatedAt != null) {
            account.setUpdatedAt(updatedAt.toLocalDateTime());
        }

        return account;

    }
}
