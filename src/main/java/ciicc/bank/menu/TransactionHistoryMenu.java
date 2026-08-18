package ciicc.bank.menu;

import ciicc.bank.exception.AccountNotFoundException;
import ciicc.bank.model.Account;
import ciicc.bank.model.Transaction;
import ciicc.bank.service.TransactionService;

import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class TransactionHistoryMenu {

    private final TransactionService transactionService;

    public TransactionHistoryMenu(TransactionService transactionService){
        this.transactionService = transactionService;
    }

    public void transactionHistory(Account account){
        System.out.println("\n==========================================");
        System.out.println("=           TRANSACTION HISTORY          =");
        System.out.println("==========================================");

        try {
            List<Transaction> transactions = transactionService.transactionHistory(account);

            if (transactions.isEmpty()) {
                System.out.println("No transactions founds");
                return;
            }

            System.out.println("\n[SUCCESS] Successfully loaded transaction history!");

            printTransactionTable(transactions);


        } catch (AccountNotFoundException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("[ERROR] Transaction processing failed");
        }
    }

    private void printTransactionTable(List<Transaction> transactions) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        System.out.println();
        System.out.println("+------+----------------------------+--------------+------------+------------------+---------------------+------------------------------------------------------+");
        System.out.println("|  Id  |          Reference         |     Type     |    Amount  |   Balance After  |         Date        |                        Remarks                       |");
        System.out.println("+------+----------------------------+--------------+------------+------------------+---------------------+------------------------------------------------------+");

        for (Transaction transaction : transactions) {

            System.out.printf(
                    "| %-4s | %-26s | %-12s | %10.2f | %16.2f | %-19s | %-52s |%n",
                    transaction.getTransactionId(),
                    transaction.getReferenceNumber(),
                    transaction.getTransactionType().displayName(),
                    transaction.getAmount(),
                    transaction.getBalanceAfter(),
                    transaction.getCreatedAt().format(formatter),
                    transaction.getRemarks()
            );
        }

        System.out.println("+------+----------------------------+--------------+------------+------------------+---------------------+------------------------------------------------------+");
    }

}
