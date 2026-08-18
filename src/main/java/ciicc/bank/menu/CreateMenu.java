package ciicc.bank.menu;

import ciicc.bank.exception.InvalidAccountNameException;
import ciicc.bank.exception.InvalidAmountException;
import ciicc.bank.exception.InvalidPinException;
import ciicc.bank.model.Account;
import ciicc.bank.service.AccountService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Scanner;

public class CreateMenu {

    private final Scanner scanner;
    private final AccountService accountService;

    public CreateMenu(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    public void createAccountMenu(){

        System.out.println("\n==========================================");
        System.out.println("=              CREATE ACCOUNT            =");
        System.out.println("==========================================");

        String accountName = promptName();
        BigDecimal initialBalance = promptAmount();
        String pin = promptPin();

        try {
            Account account = accountService.createAccount(accountName, pin ,initialBalance);

            System.out.println("\n[SUCCESS] Account Created Successfully!");
            printAccountDetail(account);

        } catch (InvalidAccountNameException | InvalidPinException | InvalidAmountException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }  catch (SQLException e) {
            System.out.println("[ERROR] Failed to create account: " + e.getMessage());
        }

    }

    private String promptName() {

        while (true) {
            System.out.print("Enter account holder Name: ");
            String name = scanner.nextLine().trim();
            if (!name.isBlank()) {
                return name;
            }
            System.out.println("[ERROR] Account name is required.");
        }
    }

    private String promptPin() {
        System.out.print("Enter PIN (4 digits): ");
        return scanner.nextLine();
    }

    private BigDecimal promptAmount() {

        while (true) {
            System.out.print("Enter initial deposit amount: ");
            String enteredAmount = scanner.nextLine().trim();

            try {
                return new BigDecimal(enteredAmount);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Please enter a valid amount.");
            }
        }
    }

    private void printAccountDetail(Account account) {
        System.out.println("\nAccount Number  : " + account.getAccountNumber());
        System.out.println("Account Name    : " + account.getAccountName());
        System.out.println("Balance         : " + account.getBalance());

    }

}
