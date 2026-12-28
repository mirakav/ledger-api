# ledger-api

A double-entry ledger REST API built with Java, Spring Boot and PostgreSQL.

## What it does
- Create accounts (asset, expense, income, liability, equity)
- Record transactions made of debit and credit entries
- Reject any transaction where debits do not equal credits
- Calculate account balances from entries (nothing is stored)
- Protect the API with HTTP Basic authentication (only /hello is public)

## Design decisions
- Money is stored as integer cents, never in decimals
- Entries are never edited or deleted
- Balances are always calculated, never stored

See docs/design.md for more.

## Running it
1. Create the database and run db/schema.sql
2. Create src/main/resources/application-local.properties containing:
   spring.datasource.password=YOUR_DB_PASSWORD
   spring.security.user.name=admin
   spring.security.user.password=YOUR_API_PASSWORD
3. Run: ./mvnw spring-boot:run -Dspring-boot.run.profiles=local

## Example
POST /transactions
{"description":"Got paid","entries":[{"accountId":1,"direction":"DEBIT","amountCents":10000},{"accountId":2,"direction":"CREDIT","amountCents":10000}]}

GET /accounts/1/balance

## Limitations
- Basic authentication sends credentials with every request, so a real deployment needs HTTPS
- There is a single admin user, with no separate user accounts or roles
- No transaction reversal endpoint yet (entries are never edited or deleted)
