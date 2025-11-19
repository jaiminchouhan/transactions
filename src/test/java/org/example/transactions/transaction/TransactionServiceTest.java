package org.example.transactions.transaction;

import org.example.transactions.account.Account;
import org.example.transactions.account.AccountNotFoundException;
import org.example.transactions.account.AccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransactionServiceTest {

    @Mock
    private AccountService accountService;

    @InjectMocks
    private TransactionService transactionService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createTransactionCreatesNewTransactionWhenAccountExists() {
//        Given
        final Account account = new Account(1, "doc123");
        Mockito.when(accountService.getAccounts()).thenReturn(new java.util.HashMap<>() {{
            put(1, account);
        }});

        final TransactionCreationRequest request = new TransactionCreationRequest("1", "2", "100.0");

//        When
        final TransactionCreationResponse response = transactionService.createTransaction(request);

//        Then
        assertEquals(1, response.getTransactionId());
        assertEquals(1, response.getAccountId());
        assertEquals(2, response.getOperationTypeId());
        assertEquals(100.0, response.getAmount());
    }

    @Test
    void createTransactionCreatesMultipleTransactionsWithIncrementedId() {
//        Given
        final Account account = new Account(1, "doc123");
        Mockito.when(accountService.getAccounts()).thenReturn(new java.util.HashMap<>() {{
            put(1, account);
        }});

        final TransactionCreationRequest request1 = new TransactionCreationRequest("1", "2", "50.0");
        final TransactionCreationRequest request2 = new TransactionCreationRequest("1", "3", "75.0");

//        When
        final TransactionCreationResponse response1 = transactionService.createTransaction(request1);
        final TransactionCreationResponse response2 = transactionService.createTransaction(request2);

//        Then
        assertEquals(1, response1.getTransactionId());
        assertEquals(2, response2.getTransactionId());
    }

    @Test
    void createTransactionThrowsAccountNotFoundExceptionWhenAccountDoesNotExist() {
//        Given
        Mockito.when(accountService.getAccounts()).thenReturn(new java.util.HashMap<>());

//        When
        TransactionCreationRequest request = new TransactionCreationRequest("99", "2", "100.0");

//        Then
        assertThrows(AccountNotFoundException.class, () -> transactionService.createTransaction(request));
    }

    @Test
    void createTransactionThrowsExceptionWhenOperationTypeIdIsInvalid() {
//        Given
        final Account account = new Account(1, "doc123");
        Mockito.when(accountService.getAccounts()).thenReturn(new java.util.HashMap<>() {{
            put(1, account);
        }});
//       When
        final TransactionCreationRequest request = new TransactionCreationRequest("1", "99", "100.0");

//       Then
        assertThrows(IllegalArgumentException.class, () -> transactionService.createTransaction(request));
    }
}