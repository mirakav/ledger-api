# Design notes

## How I think about double-entry
 
Every transaction has a source (credit, right hand) and a destination (debit, left hand). The total debits must equal the total credits.

### The four patterns

- Getting paid: Bank debit, Income credit
- Spending: Expense debit, Bank credit
- Borrowing: Bank debit, Loan credit
- Repaying: Loan debit, Bank credit
