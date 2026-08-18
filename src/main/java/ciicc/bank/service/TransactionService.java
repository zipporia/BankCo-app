package ciicc.bank.service;

import ciicc.bank.config.DatabaseConnection;
import ciicc.bank.dao.AccountDAO;
import ciicc.bank.dao.TransactionDAO;
import ciicc.bank.exception.AccountNotFoundException;
import ciicc.bank.exception.InsufficientBalanceException;
import ciicc.bank.exception.InvalidTransactionException;
import ciicc.bank.model.Account;
import ciicc.bank.model.Transaction;
import ciicc.bank.model.TransactionType;
import ciicc.bank.util.ReferenceNumberGenerator;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class TransactionService {

    private final AccountDAO accountDAO;
    private final TransactionDAO transactionDAO;

    public  TransactionService(AccountDAO accountDAO, TransactionDAO transactionDAO) {
        this.accountDAO = accountDAO;
        this.transactionDAO = transactionDAO;
    }

    public Transaction deposit(Account account, BigDecimal amount) throws SQLException {

        BigDecimal newBalance = account.getBalance().add(amount);
        accountDAO.updateBalance(account.getAccountNumber(), newBalance);

        Transaction transaction = new Transaction(
            account.getAccountNumber(),
            TransactionType.DEPOSIT,
            amount,
            newBalance,
            ReferenceNumberGenerator.generate(),
            "Cash deposit"
        );

        transactionDAO.saveTxn(transaction);

        account.setBalance(newBalance);

        return transaction;
    }

    public Transaction withdrawal(Account account, BigDecimal amount) throws SQLException, InsufficientBalanceException{

        validateBalance(account, amount);
        BigDecimal newBalance = account.getBalance().subtract(amount);
        accountDAO.updateBalance(account.getAccountNumber(), newBalance);

        Transaction transaction = new Transaction(
            account.getAccountNumber(),
            TransactionType.WITHDRAW,
            amount,
            newBalance,
            ReferenceNumberGenerator.generate(),
            "Cash Withdrawal"
        );
        transactionDAO.saveTxn(transaction);
        account.setBalance(newBalance);
        return transaction;
    }

    public Transaction transfer(Account sender, String recipientAccountNumber, BigDecimal amount)
            throws SQLException, AccountNotFoundException, InsufficientBalanceException {

        if (sender.getAccountNumber().equalsIgnoreCase(recipientAccountNumber)) {
            throw new InvalidTransactionException("You cannot transfer to your own account");
        }

        Account recipient = accountDAO.findByAccountNumber(recipientAccountNumber)
                .orElseThrow(()-> new AccountNotFoundException(recipientAccountNumber));

        validateBalance(sender, amount);

        BigDecimal senderNewBalance = sender.getBalance().subtract(amount);
        BigDecimal recipientNewBalance = recipient.getBalance().add(amount);

        String referenceNumber = ReferenceNumberGenerator.generate();

        Transaction transferOut = new Transaction(
            sender.getAccountNumber(),
                TransactionType.TRANSFER_OUT,
                amount,
                senderNewBalance,
                referenceNumber,
                "Transfer to " + recipientAccountNumber + " (" + recipient.getAccountName() + ")"
        );

        Transaction transferIn = new Transaction(
                recipientAccountNumber,
                TransactionType.TRANSFER_IN,
                amount,
                recipientNewBalance,
                ReferenceNumberGenerator.generate(),
                "Transfer from " + sender.getAccountNumber() + " (" + sender.getAccountName() + ")"
        );

        try (Connection conn = DatabaseConnection.getConnection()) {

            try {
                conn.setAutoCommit(false);
                accountDAO.updateBalance(conn, sender.getAccountNumber(), senderNewBalance);
                accountDAO.updateBalance(conn, recipientAccountNumber, recipientNewBalance);
                transactionDAO.saveTxn(conn, transferOut);
                transactionDAO.saveTxn(conn, transferIn);
                conn.commit();

                sender.setBalance(senderNewBalance);

                return transferOut;

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public List<Transaction> transactionHistory(Account account) throws SQLException, AccountNotFoundException {

        accountDAO.findByAccountNumber(account.getAccountNumber())
                .orElseThrow(() -> new AccountNotFoundException(account.getAccountNumber()));

        return transactionDAO.findByAccountNumber(account.getAccountNumber());
    }

    private void validateBalance(Account account, BigDecimal amount) throws InsufficientBalanceException {
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Insufficient balance for this transaction.");
        }
    }




}
