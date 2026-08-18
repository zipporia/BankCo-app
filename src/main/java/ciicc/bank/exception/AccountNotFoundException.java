package ciicc.bank.exception;

public class AccountNotFoundException extends Exception {

    public AccountNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public AccountNotFoundException(String accountNumber) { super("Account not found: " + accountNumber); }
}
