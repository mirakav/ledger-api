package com.mirakav.ledger_api;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class EntryRequest {

    @NotNull
    private Long accountId;

    @NotNull
    @Pattern(regexp = "DEBIT|CREDIT")
    private String direction;

    @NotNull
    @Positive
    private Long amountCents;

    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }
    public String getDirection() { return direction; }
    public void setDirection(String direction) { this.direction = direction; }
    public Long getAmountCents() { return amountCents; }
    public void setAmountCents(Long amountCents) { this.amountCents = amountCents; }
}
