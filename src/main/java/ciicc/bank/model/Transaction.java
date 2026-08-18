package ciicc.bank.model;

import ciicc.bank.dao.TransactionDAO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public final class Transaction {

    private final Long transactionId;
    private final String accountNumber;
    private final TransactionType transactionType;
    private final BigDecimal amount;
    private final BigDecimal balanceAfter;
    private final String referenceNumber;
    private final String remarks;
    private final LocalDateTime createdAt;

    public Transaction(Long transactionId, String accountNumber, TransactionType transactionType, BigDecimal amount,
                        BigDecimal balanceAfter, String referenceNumber, String remarks, LocalDateTime createdAt){
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.referenceNumber = referenceNumber;
        this.remarks = remarks;
        this.createdAt = createdAt;
    }

    public Transaction(String accountNumber, TransactionType transactionType,
                       BigDecimal amount, BigDecimal balanceAfter,
                       String referenceNumber, String remarks) {
        this.transactionId = null;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.referenceNumber = referenceNumber;
        this.remarks = remarks;
        this.createdAt = null;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public BigDecimal getBalanceAfter() {
        return balanceAfter;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public String getRemarks() {
        return remarks;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return String.format(
                "Transaction{id=%d, ref='%s', account='%s', type=%s, amount=%.2f, balanceAfter=%.2f}",
                transactionId, referenceNumber, accountNumber,
                transactionType, amount, balanceAfter
        );
    }
}
