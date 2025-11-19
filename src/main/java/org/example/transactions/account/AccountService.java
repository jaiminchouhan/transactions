package org.example.transactions.account;

import java.util.Collections;
import java.util.HashMap;
import java.util.Optional;

@org.springframework.stereotype.Service
public class AccountService {

    private final HashMap<Integer, Account> accounts = new HashMap<>();

    public HashMap<Integer, Account> getAccounts() {
        return accounts;
    }

    public Account createAccount(final AccountCreationRequest accountCreationRequest) {
        final int nextKey = accounts.isEmpty() ? 1 : Collections.max(accounts.keySet()) + 1;

        final Account account = new Account(nextKey, accountCreationRequest.getDocumentNumber());
        accounts.put(nextKey, account);

        return account;
    }

    public Optional<Account> retrieveAccount(final String accountId) {
        if (accounts.get(Integer.valueOf(accountId)) != null) {
            return Optional.of(accounts.get(Integer.valueOf(accountId)));
        } else {
            return Optional.empty();
        }
    }
}
