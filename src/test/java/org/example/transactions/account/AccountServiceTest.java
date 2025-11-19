package org.example.transactions.account;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class AccountServiceTest {

    private AccountService accountService;

    @BeforeEach
    void setUp() {
        accountService = new AccountService();
    }

    @Test
    void accountsShouldBeInitiallyEmpty() {
//        Then
        assertTrue(accountService.getAccounts().isEmpty());
    }

    @Test
    void createAccountCreatesANewAccount() {
//        Given
        final AccountCreationRequest req1 = new AccountCreationRequest("12345");

//        When
        final Account acc1 = accountService.createAccount(req1);

//        Then
        assertEquals(1, acc1.getAccountId());
        assertEquals("12345", acc1.getDocumentNumber());
    }

    @Test
    void createAccountCreatesANewAccountWithAnIncrementedId() {
//        Given
        final AccountCreationRequest req1 = new AccountCreationRequest("12345");
        final AccountCreationRequest req2 = new AccountCreationRequest("67890");

//        When
        final Account acc1 = accountService.createAccount(req1);
        final Account acc2 = accountService.createAccount(req2);

//        Then
        assertEquals(1, acc1.getAccountId());
        assertEquals("12345", acc1.getDocumentNumber());
        assertEquals(2, acc2.getAccountId());
        assertEquals("67890", acc2.getDocumentNumber());
        assertEquals(2, accountService.getAccounts().size());
    }

    @Test
    void retrieveAccountReturnsAccountIfAccountExists() {
//        Given
        final AccountCreationRequest req = new AccountCreationRequest("11111");
        final Account created = accountService.createAccount(req);

//        When
        final Optional<Account> found = accountService.retrieveAccount(String.valueOf(created.getAccountId()));

//        Then
        assertTrue(found.isPresent());
        assertEquals(created.getAccountId(), found.get().getAccountId());
        assertEquals(created.getDocumentNumber(), found.get().getDocumentNumber());
    }

    @Test
    void retrieveAccountReturnsOptionalEmptyIfAccountDoesNotExists() {
//        When
        final Optional<Account> found = accountService.retrieveAccount("999");

//        Then
        assertFalse(found.isPresent());
    }
}