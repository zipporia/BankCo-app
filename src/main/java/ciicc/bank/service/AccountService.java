package ciicc.bank.service;

import ciicc.bank.dao.AccountDAO;
import ciicc.bank.exception.InvalidAccountNameException;
import ciicc.bank.exception.InvalidAmountException;
import ciicc.bank.exception.InvalidPinException;
import ciicc.bank.model.Account;
import ciicc.bank.util.AccountNumberGenerator;
import ciicc.bank.util.PinHasher;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class AccountService {

    private final AccountDAO accountDAO;

    private static final String NAME_PATTERN = "^[A-Za-z]+\\.?(?:\\s[A-Za-z]+\\.?)*$";
    private static final String PIN_PATTERN = "\\d{4}";
    private static final BigDecimal INITIAL_DEPOSIT = BigDecimal.ZERO;

    public AccountService(AccountDAO accountDAO){
        this.accountDAO = accountDAO;
    }

    public Account createAccount(String accountName, String pin, BigDecimal initialBalance)
            throws SQLException, InvalidAccountNameException, InvalidPinException, InvalidAmountException {

        validateAccountName(accountName);
        validatePin(pin);
        validateInitialBalance(initialBalance);

        Account account = new Account();

        account.setAccountName(accountName);
        account.setAccountNumber(AccountNumberGenerator.generate());
        account.setPinHash(PinHasher.hash(pin));
        account.setBalance(initialBalance);

        accountDAO.createAccount(account);
        return account;
    }

    public List<Account> findAllAccounts() throws SQLException {
        return accountDAO.findAllAccount();
    }

    private void validateAccountName(String accountName) throws InvalidAccountNameException {
        if (accountName == null || !accountName.trim().matches(NAME_PATTERN)) {
            throw new InvalidAccountNameException("Account name must contain only letters, spaces and periods");
        }
    }

    private void validatePin(String pin) throws InvalidPinException {
        if (pin == null || !pin.matches(PIN_PATTERN)) {
            throw new InvalidPinException("PIN must be 4 digits.");
        }
    }

    private void validateInitialBalance(BigDecimal initialBalance) throws InvalidAmountException {
        if (initialBalance == null || initialBalance.compareTo(INITIAL_DEPOSIT) < 0) {
            throw new InvalidAmountException("Initial deposit cannot be negative.");
        }
    }

}
