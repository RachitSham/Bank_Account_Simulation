package com.nt.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a bank account with accountNumber, ownerName, balance and transaction history.
 * Thread-safety: deposit/withdraw are synchronized to keep balance consistent in multi-threaded calls.
 */
public class Account {

    private final String accountNumber;
    private final String ownerName;
    private BigDecimal balance;
    private final List<Transaction> transactions = new ArrayList<>();

    public Account(String accountNumber, String ownerName, BigDecimal initialDeposit) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialDeposit == null ? BigDecimal.ZERO : initialDeposit;
        if (initialDeposit != null && initialDeposit.compareTo(BigDecimal.ZERO) > 0) {
            // record an initial deposit transaction
            transactions.add(new Transaction(TransactionType.DEPOSIT, initialDeposit, "Initial deposit", balance));
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    // Return current balance (not synchronized to avoid locking on readers)
    public BigDecimal getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public synchronized void deposit(BigDecimal amount, String description) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance = balance.add(amount);
        transactions.add(new Transaction(TransactionType.DEPOSIT, amount, description, balance));
    }

    // withdraw money (synchronized for safety)
    public synchronized void withdraw(BigDecimal amount, String description) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }
        if (balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient funds"); // handled at service level normally
        }
        balance = balance.subtract(amount);
        transactions.add(new Transaction(TransactionType.WITHDRAWAL, amount, description, balance));
    }

    public synchronized void addTransaction(Transaction tx) {
        transactions.add(tx);
    }

    @Override
    public String toString() {
        return "Account{" + accountNumber + " | owner='" + ownerName + '\'' + " | balance=" + balance + '}';
    }
}
