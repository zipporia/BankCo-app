package ciicc.bank.menu;

import ciicc.bank.exception.AccountNotFoundException;
import ciicc.bank.exception.InsufficientBalanceException;
import ciicc.bank.exception.InvalidTransactionException;
import ciicc.bank.model.Account;
import ciicc.bank.model.Transaction;
import ciicc.bank.service.TransactionService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Scanner;

public class TransferMenu {

    private final Scanner scanner;
    private final TransactionService transactionService;

    public TransferMenu(Scanner scanner, TransactionService transactionService) {
        this.scanner = scanner;
        this.transactionService = transactionService;
    }

    public void transfer(Account account){

        System.out.println("\n==========================================");
        System.out.println("=                 TRANSFER               =");
        System.out.println("==========================================");

        System.out.print("Enter recipient account number: ");
        String recipientAccountNumber = scanner.nextLine().trim();

        if (recipientAccountNumber.isBlank()) {
            System.out.println("[WARNING] Account number is required.");
            return;
        }

        BigDecimal amount = promptAmount();

        if (amount == null) return;

        try {
            Transaction transaction = transactionService.transfer(account, recipientAccountNumber, amount);
            System.out.println("\n[SUCCESS] Transfer completed successfully!\n");
            printTransactionReceipt(transaction, account.getAccountName());
        } catch (AccountNotFoundException | InsufficientBalanceException | InvalidTransactionException e){
            System.out.println("[ERROR] " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("[ERROR] Transfer failed: " + e.getMessage());
        }
    }

    private BigDecimal promptAmount() {

        while (true) {
            System.out.print("Enter transfer amount: ");
            String enteredAmount = scanner.nextLine().trim();

            try {
                BigDecimal amount = new BigDecimal(enteredAmount);
                if(amount.compareTo(BigDecimal.ZERO) <= 0) {
                    System.out.println("[WARNING] Amount must be greater than zero");
                    continue;
                }
                return amount;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Invalid amount!");
                return null;
            }
        }
    }

    private void printTransactionReceipt(Transaction txn, String accountName){
        System.out.println("Account Number   : " + txn.getAccountNumber());
        System.out.println("Account Name     : " + accountName);
        System.out.println("Transaction Type : " + txn.getTransactionType().displayName());
        System.out.println("Amount           : " + txn.getAmount());
        System.out.println("Balance After    : " + txn.getBalanceAfter());
        System.out.println("Reference        : " + txn.getReferenceNumber());
        if (txn.getRemarks() != null && !txn.getRemarks().isEmpty()) {
            System.out.println("Remarks          : " + txn.getRemarks());
        }
    }
}
