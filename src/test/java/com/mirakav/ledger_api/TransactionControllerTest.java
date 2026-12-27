package com.mirakav.ledger_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class TransactionControllerTest {

    private LedgerTransactionRepository transactionRepository;
    private EntryRepository entryRepository;
    private AccountRepository accountRepository;
    private TransactionController controller;

    @BeforeEach
    void setUp() {
        transactionRepository = mock(LedgerTransactionRepository.class);
        entryRepository = mock(EntryRepository.class);
        accountRepository = mock(AccountRepository.class);
        controller = new TransactionController(
                transactionRepository, entryRepository, accountRepository);

        when(accountRepository.existsById(anyLong())).thenReturn(true);
        when(transactionRepository.save(any(LedgerTransaction.class)))
                .thenReturn(new LedgerTransaction());
    }

    private EntryRequest entry(long accountId, String direction, long amountCents) {
        EntryRequest e = new EntryRequest();
        e.setAccountId(accountId);
        e.setDirection(direction);
        e.setAmountCents(amountCents);
        return e;
    }

    private TransactionRequest request(EntryRequest... entries) {
        TransactionRequest r = new TransactionRequest();
        r.setDescription("Test");
        r.setEntries(List.of(entries));
        return r;
    }

    @Test
    void balancedTransactionIsSaved() {
        controller.createTransaction(request(
                entry(1, "DEBIT", 5000),
                entry(2, "CREDIT", 5000)));

        verify(entryRepository, times(2)).save(any(Entry.class));
    }

    @Test
    void unbalancedTransactionIsRejected() {
        assertThrows(ResponseStatusException.class, () ->
                controller.createTransaction(request(
                        entry(1, "DEBIT", 5000),
                        entry(2, "CREDIT", 3000))));

        verify(entryRepository, never()).save(any(Entry.class));
    }
}
