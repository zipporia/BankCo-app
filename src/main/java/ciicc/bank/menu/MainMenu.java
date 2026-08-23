package ciicc.bank.menu;

import ciicc.bank.dao.AccountDAO;
import ciicc.bank.dao.TransactionDAO;
import ciicc.bank.dao.impl.AccountDAOImpl;
import ciicc.bank.dao.impl.TransactionDAOImpl;
import ciicc.bank.model.Account;
import ciicc.bank.service.AccountService;
import ciicc.bank.service.AuthService;
import ciicc.bank.service.TransactionService;

import java.util.Scanner;

public class MainMenu {

    private final TransactionService transactionService;
    private final AccountService accountService;
    private final AuthService authService;
    private final Scanner scanner;
    private final BalanceMenu balanceMenu;
    private final DepositMenu depositMenu;
    private final WithdrawMenu withdrawMenu;
    private final TransferMenu transferMenu;
    private final TransactionHistoryMenu transactionHistoryMenu;
    private final AccountListMenu accountListMenu;

    private final AuthenticationMenu authenticationMenu;

    public MainMenu(){

        scanner = new Scanner(System.in);

        AccountDAO accountDAO = new AccountDAOImpl();
        TransactionDAO transactionDAO = new TransactionDAOImpl();

        authService = new AuthService(accountDAO);
        accountService = new AccountService(accountDAO);
        transactionService = new TransactionService(accountDAO, transactionDAO);

        CreateMenu createMenu = new CreateMenu(scanner, accountService);
        LoginMenu loginMenu = new LoginMenu(scanner, authService, this);
        authenticationMenu = new AuthenticationMenu(scanner, createMenu, loginMenu);

        balanceMenu = new BalanceMenu();
        depositMenu = new DepositMenu(scanner, transactionService);
        withdrawMenu = new WithdrawMenu(scanner, transactionService);
        transferMenu = new TransferMenu(scanner, transactionService);
        transactionHistoryMenu = new TransactionHistoryMenu(transactionService);
        accountListMenu = new AccountListMenu(accountService);
    }

    public void start(){
        authenticationMenu.authMenu();
    }

    public void mainMenu(Account account){

        while (true) {

            System.out.println("\n==========================================");
            System.out.println("=                MAIN MENU               =");
            System.out.println("==========================================");

            System.out.println("  Logged in user: " + account.getAccountName());

            System.out.println("\n1. Balance Inquiry");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Transaction History");
            System.out.println("6. List Accounts");
            System.out.println("0. Logout");
            System.out.print("Please select an option (0-6): ");

//            int choice = Integer.parseInt(scanner.nextLine());
            int choice = promptChoice();

            switch (choice) {
                case 1 -> balanceMenu.balanceInquiry(account);
                case 2 -> depositMenu.deposit(account);
                case 3 -> withdrawMenu.withdraw(account);
                case 4 -> transferMenu.transfer(account);
                case 5 -> transactionHistoryMenu.transactionHistory(account);
                case 6 -> accountListMenu.accountList();
                case 0 -> {

                    System.out.println("\nThank you for banking with us. Have a great day!");
                    System.exit(0);
                }
                default -> System.out.println("\n[WARNING] Invalid option. Please select an option (0-6)");
            }
        }
    }

    private int promptChoice() {

        while (true) {

            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("[WARNING] Please select an option.");
                System.out.print("Please select an option (0-6): ");
                continue;
            }

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {
                System.out.println("[WARNING] Please enter a number.");
                System.out.print("Please select an option (0-6): ");
            }
        }
    }
}
