package ciicc.bank.menu;

import ciicc.bank.exception.AccountNotFoundException;
import ciicc.bank.exception.InvalidPinException;
import ciicc.bank.model.Account;
import ciicc.bank.service.AuthService;

import java.sql.SQLException;
import java.util.Scanner;

public class LoginMenu {

    private final Scanner scanner;
    private final AuthService authService;
    private final MainMenu bankMenu;

    public LoginMenu(Scanner scanner, AuthService authService, MainMenu bankMenu){
        this.scanner = scanner;
        this.authService = authService;
        this.bankMenu = bankMenu;
    }

    public void loginAccountMenu(){
        System.out.println("\n==========================================");
        System.out.println("=                 LOGIN                  =");
        System.out.println("==========================================");

        System.out.print("\nEnter Account Number: ");
        String accountNumber = scanner.nextLine();

        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();

        try {
            Account account = authService.login(accountNumber, pin);
            System.out.println("\n[SUCCESS] Login Successfully!");
            printAccountDetail(account);
            bankMenu.mainMenu(account);
        } catch (SQLException e){
            System.out.println("[ERROR] Database error.");
        } catch (AccountNotFoundException | InvalidPinException e){
            System.out.println("[ERROR] " + e.getMessage() );
        }
    }

    private void printAccountDetail(Account account) {
        System.out.println("\nAccount Number  : " + account.getAccountNumber());
        System.out.println("Account Name    : " + account.getAccountName());
    }
}
