package org.example.transactions;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.transactions.account.Account;
import org.example.transactions.account.AccountCreationRequest;
import org.example.transactions.account.AccountNotFoundException;
import org.example.transactions.account.AccountService;
import org.example.transactions.transaction.TransactionCreationRequest;
import org.example.transactions.transaction.TransactionCreationResponse;
import org.example.transactions.transaction.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@Tag(name = "Transactions API", description = "API for managing accounts and transactions")
public class Controller {

    @Autowired
    AccountService accountService;
    @Autowired
    TransactionService transactionService;

    @PostMapping("/accounts")
    public ResponseEntity<Account> postAccount(@RequestBody AccountCreationRequest accountCreationRequest) {

        final Account createdAccount = accountService.createAccount(accountCreationRequest);

        if (createdAccount == null) {
            return ResponseEntity.notFound().build();
        }

        final URI location = URI.create("/accounts?accountId=" + createdAccount.getAccountId());
        return ResponseEntity.created(location).body(createdAccount);
    }

    @GetMapping("/accounts")
    public ResponseEntity<?> getAccount(@RequestParam String accountId) {

        final Optional<Account> retrievedAccount = accountService.retrieveAccount(accountId);

        if (retrievedAccount.isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Account with account Id: " + accountId + " not found");

            return ResponseEntity
                    .status(404)
                    .body(error);
        }

        return ResponseEntity.ok(retrievedAccount);
    }

    @PostMapping("/transactions")
    public ResponseEntity<?> postTransaction(@RequestBody TransactionCreationRequest transactionCreationRequest) {

        try {
            final TransactionCreationResponse createdTransaction = transactionService.createTransaction(transactionCreationRequest);
            final URI location = URI.create("/transactions?id=" + createdTransaction.getTransactionId());
            return ResponseEntity.created(location).body(createdTransaction);
        } catch (AccountNotFoundException e) {

            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());

            return ResponseEntity
                    .status(404)
                    .body(error);
        }
    }
}