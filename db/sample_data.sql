-- Sample data for testing. Run db/schema.sql first.

INSERT INTO accounts (name, type) VALUES
    ('Bank', 'ASSET'),
    ('Income', 'INCOME'),
    ('Rent', 'EXPENSE'),
    ('Groceries', 'EXPENSE'),
    ('Loan', 'LIABILITY');

-- Transaction 1: got paid 100.00
INSERT INTO transactions (description) VALUES ('Got paid');
INSERT INTO entries (transaction_id, account_id, direction, amount_cents) VALUES
    (1, 1, 'DEBIT', 10000),
    (1, 2, 'CREDIT', 10000);

-- Transaction 2: paid rent 400.00
INSERT INTO transactions (description) VALUES ('Paid rent');
INSERT INTO entries (transaction_id, account_id, direction, amount_cents) VALUES
    (2, 3, 'DEBIT', 40000),
    (2, 1, 'CREDIT', 40000);

-- Transaction 3: bought groceries 30.00
INSERT INTO transactions (description) VALUES ('Bought groceries');
INSERT INTO entries (transaction_id, account_id, direction, amount_cents) VALUES
    (3, 4, 'DEBIT', 3000),
    (3, 1, 'CREDIT', 3000);
