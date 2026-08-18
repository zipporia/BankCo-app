package ciicc.bank.menu;

import java.util.Scanner;

public class AuthenticationMenu {

    private final Scanner scanner;
    private final CreateMenu createMenu;
    private final LoginMenu loginMenu;

    public AuthenticationMenu(Scanner scanner, CreateMenu createMenu, LoginMenu loginMenu){
        this.scanner = scanner;
        this.createMenu = createMenu;
        this.loginMenu = loginMenu;
    }

    public void authMenu(){
        boolean running = true;

        while (running) {

            System.out.println("\n==========================================");
            System.out.println("=            AUTHENTICATION MENU         =");
            System.out.println("==========================================");
            System.out.println("\n1. Create Account");
            System.out.println("2. Login");
            System.out.println("0. Exit");
            System.out.print("Please select an option (0-2): ");

            int choice = promptChoice();

            switch (choice) {
                case 1 -> createMenu.createAccountMenu();
                case 2 -> loginMenu.loginAccountMenu();
                case 0 -> {
                    running = false;
                    System.out.println("\nThank you for banking with us. Have a great day!");
                }
                default -> System.out.println("\n[WARNING] Invalid option. Please select an option (0-2)");
            };
        }
    }

    private int promptChoice() {

        while (true) {

            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("[WARNING] Please select an option.");
                System.out.print("Please select an option (0-2): ");
                continue;
            }

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {
                System.out.println("[WARNING] Please enter a number.");
                System.out.print("Please select an option (0-2): ");
            }
        }
    }
}
