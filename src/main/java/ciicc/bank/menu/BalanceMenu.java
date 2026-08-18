package ciicc.bank.menu;

import ciicc.bank.model.Account;

public class BalanceMenu {

    public void balanceInquiry(Account account){

        System.out.println("\n==========================================");
        System.out.println("=              BALANCE INQUIRY           =");
        System.out.println("==========================================");

        System.out.println("[SUCCESS] Balance Inquiry!");

        System.out.println("\nAccount Number : " + account.getAccountNumber());
        System.out.println("Account Name   : " + account.getAccountName());
        System.out.println("Balance        : " + account.getBalance());
    }
}
