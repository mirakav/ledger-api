package com.mirakav.ledger_api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.Map;

@RestController
public class BalanceController {

    private final AccountRepository accountRepository;
    private final EntryRepository entryRepository;

    public BalanceController(AccountRepository accountRepository,
                             EntryRepository entryRepository) {
        this.accountRepository = accountRepository;
        this.entryRepository = entryRepository;
    }

    @GetMapping("/accounts/{id}/balance")
    public Map<String, Object> getBalance(@PathVariable Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account " + id + " does not exist"));

        long debits = entryRepository.sumByAccountAndDirection(id, "DEBIT");
        long credits = entryRepository.sumByAccountAndDirection(id, "CREDIT");

        boolean debitNormal = account.getType().equals("ASSET")
                || account.getType().equals("EXPENSE");
        long balance = debitNormal ? debits - credits : credits - debits;

        return Map.of(
                "account", account.getName(),
                "type", account.getType(),
                "debitsCents", debits,
                "creditsCents", credits,
                "balanceCents", balance);
    }
}
