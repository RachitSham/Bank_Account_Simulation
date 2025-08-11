package com.nt.service;


import com.nt.exception.InsufficientFundsException;
import com.nt.model.Account;
import com.nt.model.Transaction;
import com.nt.model.TransactionType;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * In-memory account manager. Provides create, deposit, withdraw, transfer, and statement operations.
 */
public class AccountService {

    // thread-safe map of accountNumber -> Account
    private final Map<String, Account> accounts = new ConcurrentHashMap<>();
    private final AtomicInteger sequence = new AtomicInteger(1000); // for account numbers

    // create a new account; returns generated account number
    public String createAccount(String ownerName, BigDecimal initialDeposit) {
        String accNo = "ACCT" + sequence.getAndIncrement();
        Account acc = new Account(accNo, ownerName, initialDeposit);
        accounts.put(accNo, acc);
        return accNo;
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    // deposit to account
    public void deposit(String accountNumber, BigDecimal amount) {
        Account acc = requireAccount(accountNumber);
        acc.deposit(amount, "Deposit via service");
    }

    // withdraw from account
    public void withdraw(String accountNumber, BigDecimal amount) {
        Account acc = requireAccount(accountNumber);
        synchronized (acc) {
            if (acc.getBalance().compareTo(amount) < 0) {
                throw new InsufficientFundsException("Insufficient funds in " + accountNumber);
            }
            acc.withdraw(amount, "Withdrawal via service");
        }
    }

    // transfer from one account to another (atomic relative to both accounts)
    public void transfer(String fromAccNo, String toAccNo, BigDecimal amount) {
        if (fromAccNo.equals(toAccNo)) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        Account from = requireAccount(fromAccNo);
        Account to = requireAccount(toAccNo);

        // simple ordered locking to prevent deadlocks: lock on smaller account number first
        Account firstLock = fromAccNo.compareTo(toAccNo) < 0 ? from : to;
        Account secondLock = firstLock == from ? to : from;

        synchronized (firstLock) {
            synchronized (secondLock) {
                if (from.getBalance().compareTo(amount) < 0) {
                    throw new InsufficientFundsException("Insufficient funds in " + fromAccNo);
                }
                // perform withdraw then deposit
                from.withdraw(amount, "Transfer to " + toAccNo);
                to.deposit(amount, "Transfer from " + fromAccNo);
                // add explicit transfer records for clarity
                from.addTransaction(new Transaction(TransactionType.TRANSFER_OUT, amount, "To " + toAccNo, from.getBalance()));
                to.addTransaction(new Transaction(TransactionType.TRANSFER_IN, amount, "From " + fromAccNo, to.getBalance()));
            }
        }
    }

    private Account requireAccount(String accountNumber) {
        Account acc = accounts.get(accountNumber);
        if (acc == null) {
            throw new IllegalArgumentException("Account not found: " + accountNumber);
        }
        return acc;
    }
}

