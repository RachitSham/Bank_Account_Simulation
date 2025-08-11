package com.nt.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Immutable transaction record with id, type, amount, timestamp, description and balance after the transaction.
 */
public class Transaction {

    private final String id;
    private final TransactionType type;
    private final BigDecimal amount;
    private final LocalDateTime timestamp;
    private final String description;
    private final BigDecimal balanceAfter;

    public Transaction(TransactionType type, BigDecimal amount, String description, BigDecimal balanceAfter) {
        this.id = UUID.randomUUID().toString();      // unique id
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.description = description;
        this.balanceAfter = balanceAfter;
    }

    // getters
    public String getId() {
        return id;
    }

    public TransactionType getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getBalanceAfter() {
        return balanceAfter;
    }

    @Override
    public String toString() {
        return timestamp + " | " + type + " | " + amount + " | BalAfter=" + balanceAfter + " | " + description;
    }
}
