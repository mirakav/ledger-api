package com.mirakav.ledger_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class BalanceControllerTest {

    private AccountRepository accountRepository;
    private EntryRepository entryRepository;
    private BalanceController controller;

    @BeforeEach
    void setUp() {
        accountRepository = mock(AccountRepository.class);
        entryRepository = mock(EntryRepository.class);
        controller = new BalanceController(accountRepository, entryRepository);
    }

    private Account account(String name, String type) {
        Account a = new Account();
        a.setName(name);
        a.setType(type);
        return a;
    }

    @Test
    void assetGoesUpWithDebits() {
        when(accountRepository.findById(1L))
                .thenReturn(Optional.of(account("Bank", "ASSET")));
        when(entryRepository.sumByAccountAndDirection(1L, "DEBIT")).thenReturn(10000L);
        when(entryRepository.sumByAccountAndDirection(1L, "CREDIT")).thenReturn(4000L);

        Map<String, Object> result = controller.getBalance(1L);

        assertEquals(6000L, result.get("balanceCents"));
    }

    @Test
    void incomeGoesUpWithCredits() {
        when(accountRepository.findById(2L))
                .thenReturn(Optional.of(account("Income", "INCOME")));
        when(entryRepository.sumByAccountAndDirection(2L, "DEBIT")).thenReturn(0L);
        when(entryRepository.sumByAccountAndDirection(2L, "CREDIT")).thenReturn(10000L);

        Map<String, Object> result = controller.getBalance(2L);

        assertEquals(10000L, result.get("balanceCents"));
    }

    @Test
    void missingAccountGivesError() {
        when(accountRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class, () -> controller.getBalance(999L));
    }
}
