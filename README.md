# Bank Account Management System

A console-based Java banking simulation demonstrating object-oriented programming.

## Features
- Create Savings and Current accounts
- Deposit and withdraw money
- Transfer money between accounts
- Check balances and list accounts
- View timestamped transaction history
- Custom exceptions for invalid transactions, insufficient funds, and minimum-balance violations

## OOP concepts used
- **Encapsulation:** account details and balance are private.
- **Inheritance:** `SavingsAccount` and `CurrentAccount` extend `Account`.
- **Abstraction:** `Account` defines account-specific withdrawal validation.
- **Polymorphism:** the bank handles both account types through the `Account` reference.
- **Custom exceptions:** `BankingException`, `InsufficientFundsException`, and `MinimumBalanceException`.

## Rules in this demo
- Savings accounts require at least ₹1,000 to open and must maintain ₹1,000 after withdrawals/transfers.
- Current accounts have no minimum-balance restriction.
- Deposits, withdrawals, and transfers must be greater than zero.
- Transfers cannot be made to the same account.

## Run the project
Requires JDK 17 or later.

From the project folder:

```bash
javac -d out src/*.java
java -cp out Main
```

This is an educational simulation. It does not connect to a real bank or store data permanently; accounts exist only while the program is running.
