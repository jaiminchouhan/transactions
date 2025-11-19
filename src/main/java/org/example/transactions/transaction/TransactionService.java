package org.example.transactions.transaction;

import org.example.transactions.OperationType;
import org.example.transactions.account.Account;
import org.example.transactions.account.AccountNotFoundException;
import org.example.transactions.account.AccountService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@org.springframework.stereotype.Service
public class TransactionService {

    @Autowired
    AccountService accountService;

    private final HashMap<Integer, Transaction> transactions = new HashMap<>();

    public TransactionCreationResponse createTransaction(final TransactionCreationRequest transactionCreationRequest) {

        final Account foundAccount = accountService.getAccounts().get(Integer.valueOf(transactionCreationRequest.getAccountId()));

        if (foundAccount == null) {
            throw new AccountNotFoundException(transactionCreationRequest.getAccountId());
        }

        final List<Transaction> accountTransactions = transactions.values()
                .stream()
                .filter(tx -> tx.getAccountId() == foundAccount.getAccountId())
                .collect(Collectors.toList());

        final int nextKey = accountTransactions.isEmpty()
                ? 1
                : Collections.max(transactions.keySet()) + 1;

        final Transaction transaction = new Transaction(nextKey,
                Integer.valueOf(transactionCreationRequest.getAccountId()),
                OperationType.fromId(Integer.parseInt(transactionCreationRequest.getOperationTypeId())),
                Double.valueOf(transactionCreationRequest.getAmount()));

        transactions.put(nextKey, transaction);

        return new TransactionCreationResponse(
                transaction.getTransactionId(),
                transaction.getAccountId(),
                transaction.getOperationType(),
                transaction.getAmount()
        );
    }
}
