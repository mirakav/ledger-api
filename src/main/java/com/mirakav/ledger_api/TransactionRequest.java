package com.mirakav.ledger_api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

public class TransactionRequest {

    @NotBlank
    private String description;

    @Valid
    @Size(min = 2)
    private List<EntryRequest> entries;

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public List<EntryRequest> getEntries() { return entries; }
    public void setEntries(List<EntryRequest> entries) { this.entries = entries; }
}
