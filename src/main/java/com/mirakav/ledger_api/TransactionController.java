package com.mirakav.ledger_api;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final LedgerTransactionRepository transactionRepository;
    private final EntryRepository entryRepository;
    private final AccountRepository accountRepository;

    public TransactionController(LedgerTransactionRepository transactionRepository,
                                 EntryRepository entryRepository,
                                 AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.entryRepository = entryRepository;
        this.accountRepository = accountRepository;
    }

    @PostMapping
    @Transactional
    public LedgerTransaction createTransaction(@Valid @RequestBody TransactionRequest request) {
        long debits = 0;
        long credits = 0;

        for (EntryRequest e : request.getEntries()) {
            if (!accountRepository.existsById(e.getAccountId())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Account " + e.getAccountId() + " does not exist");
            }
            if (e.getDirection().equals("DEBIT")) {
                debits += e.getAmountCents();
            } else {
                credits += e.getAmountCents();
            }
        }

        if (debits != credits) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Transaction does not balance: debits " + debits + ", credits " + credits);
        }

        LedgerTransaction transaction = new LedgerTransaction();
        transaction.setDescription(request.getDescription());
        LedgerTransaction saved = transactionRepository.save(transaction);

        for (EntryRequest e : request.getEntries()) {
            Entry entry = new Entry();
            entry.setTransactionId(saved.getId());
            entry.setAccountId(e.getAccountId());
            entry.setDirection(e.getDirection());
            entry.setAmountCents(e.getAmountCents());
            entryRepository.save(entry);
        }

        return saved;
    }
}
