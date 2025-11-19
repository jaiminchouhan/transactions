package org.example.transactions.account;

public class AccountNotFoundException extends RuntimeException {
    public AccountNotFoundException(String accountId) {
        super("Account with account Id: " + accountId + " not found");
    }
}