package ciicc.bank.menu;

import ciicc.bank.model.Account;
import ciicc.bank.service.AccountService;

import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class AccountListMenu {

    private final AccountService accountService;

    public AccountListMenu(AccountService accountService) {
        this.accountService = accountService;
    }

    public void accountList(){

        System.out.println("\n==========================================");
        System.out.println("=              ACCOUNT LIST              =");
        System.out.println("==========================================");

        try {
            List<Account> accountList = accountService.findAllAccounts();

            if(accountList.isEmpty()){
                System.out.println("\"No accounts currently available.");
                return;
            }
            System.out.println("\n[SUCCESS] Successfully loaded account list!");

            printAccountTable(accountList);

        } catch (SQLException e) {
            System.out.println("[ERROR] Account list failed: " + e.getMessage());
        }


    }

    private void printAccountTable(List<Account> accountList) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        System.out.println();
        System.out.println("+------+---------------------------+---------------------------+------------+---------------------+");
        System.out.println("| ID   | Account Number            | Account Name              | Balance    | Date                |");
        System.out.println("+------+---------------------------+---------------------------+------------+---------------------+");

        for (Account account : accountList) {

            System.out.printf(
                    "| %-4d | %-25s | %-25s | %10.2f | %-19s |%n",
                    account.getAccountId(),
                    account.getAccountNumber(),
                    account.getAccountName(),
                    account.getBalance(),
                    account.getCreatedAt().format(formatter)
            );
        }

        System.out.println("+------+---------------------------+---------------------------+------------+---------------------+");
    }
}
