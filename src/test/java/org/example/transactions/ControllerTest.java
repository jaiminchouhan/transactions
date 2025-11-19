package org.example.transactions;

import org.example.transactions.account.Account;
import org.example.transactions.account.AccountCreationRequest;
import org.example.transactions.account.AccountNotFoundException;
import org.example.transactions.account.AccountService;
import org.example.transactions.transaction.TransactionCreationRequest;
import org.example.transactions.transaction.TransactionCreationResponse;
import org.example.transactions.transaction.TransactionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.http.ResponseEntity;

import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class ControllerTest {

    @Mock
    AccountService accountService;

    @Mock
    TransactionService transactionService;

    @InjectMocks
    Controller controller;

    @Test
    void postAccountReturnsCreatedWhenAccountCreatedSuccessfully() {
//        Given
        final String documentNumber = "doc123";
        final AccountCreationRequest accountCreationRequest = new AccountCreationRequest(documentNumber);
        final Account account = new Account(1, documentNumber);
        when(accountService.createAccount(accountCreationRequest)).thenReturn(account);

//        When
        final ResponseEntity<Account> response = controller.postAccount(accountCreationRequest);

//        Then
        assertEquals(201, response.getStatusCodeValue());
        assertEquals(account, response.getBody());
    }

    @Test
    void postAccountReturnsNotFoundIfCreateAccountReturnsNull() {
//        Given
        final String documentNumber = "doc123";
        final AccountCreationRequest accountCreationRequest = new AccountCreationRequest(documentNumber);
        when(accountService.createAccount(accountCreationRequest)).thenReturn(null);

//        When
        final ResponseEntity<Account> response = controller.postAccount(accountCreationRequest);

//        Then
        assertEquals(404, response.getStatusCodeValue());
        assertNull(response.getBody());
    }

    @Test
    void getAccountReturnsOkIfAccountFound() {
//        Given
        final String documentNumber = "doc123";
        final Account account = new Account(1, documentNumber);
        when(accountService.retrieveAccount("1")).thenReturn(Optional.of(account));

//        When
        final ResponseEntity<?> response = controller.getAccount("1");

//        Then
        assertEquals(200, response.getStatusCodeValue());
        assertTrue(response.getBody() instanceof Optional);
        assertTrue(((Optional<?>) response.getBody()).isPresent());
        assertEquals(account, ((Optional<?>) response.getBody()).get());
    }

    @Test
    void getAccountReturnsNotFoundIfAccountNotFound() {
//        Given
        when(accountService.retrieveAccount("2")).thenReturn(Optional.empty());

//        When
        final ResponseEntity<?> response = controller.getAccount("2");

//        Then
        assertEquals(404, response.getStatusCodeValue());
        assertTrue(response.getBody() instanceof Map);
        assertTrue(((Map<?, ?>) response.getBody()).get("message").toString().contains("not found"));
    }

    @Test
    void postTransactionReturnsCreatedWhenTransactionCreatedSuccessfully() {
//        Given
        final TransactionCreationRequest transactionCreationRequest = new TransactionCreationRequest("1", "2", "100.0");
        final TransactionCreationResponse transaction = new TransactionCreationResponse(1, 1, OperationType.fromId(2), 100.0);
        when(transactionService.createTransaction(transactionCreationRequest)).thenReturn(transaction);

//        When
        final ResponseEntity<?> response = controller.postTransaction(transactionCreationRequest);

//        Then
        assertEquals(201, response.getStatusCodeValue());
        assertEquals(transaction, response.getBody());
    }

    @Test
    void postTransactionReturnsNotFoundIfAccountNotFound() {
//        Given
        final TransactionCreationRequest transactionCreationRequest = new TransactionCreationRequest("99", "2", "100.0");
        when(transactionService.createTransaction(transactionCreationRequest)).thenThrow(new AccountNotFoundException("99"));

//        When
        final ResponseEntity<?> response = controller.postTransaction(transactionCreationRequest);

//        Then
        assertEquals(404, response.getStatusCodeValue());
        assertTrue(response.getBody() instanceof Map);
        assertTrue(((Map<?, ?>) response.getBody()).get("message").toString().contains("99"));
    }
}