package ciicc.bank.service;

import ciicc.bank.dao.AccountDAO;
import ciicc.bank.exception.AccountNotFoundException;
import ciicc.bank.exception.InvalidPinException;
import ciicc.bank.model.Account;
import ciicc.bank.util.PinHasher;

import java.sql.SQLException;

public class AuthService {

    private static final String PIN_PATTERN = "\\d{4}";
    private final AccountDAO accountDAO;

    public AuthService(AccountDAO accountDAO) {
        this.accountDAO = accountDAO;
    }

    public Account login(String accountNumber, String pin) throws AccountNotFoundException, InvalidPinException, SQLException {
        validatePin(pin);
        Account account = accountDAO.findByAccountNumber(accountNumber)
                .orElseThrow(()-> new AccountNotFoundException(accountNumber));

        if (!PinHasher.verify(pin, account.getPinHash())) {
            throw new InvalidPinException("Invalid PIN");
        }

        return account;
    }

    private void validatePin(String pin) throws InvalidPinException{
        if (pin == null || !pin.matches(PIN_PATTERN)) {
            throw new InvalidPinException("PIN must be exactly 4 digits");
        }
    }


}
