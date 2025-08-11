package com.nt.main;

import com.nt.exception.InsufficientFundsException;
import com.nt.model.Account;
import com.nt.model.Transaction;
import com.nt.service.AccountService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AccountService service = new AccountService();
        boolean running = true;

        System.out.println("Welcome to Simple Bank Simulation");

        while (running) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Create account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Show statement");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Owner name: ");
                        String owner = sc.nextLine().trim();
                        System.out.print("Initial deposit (0 if none): ");
                        BigDecimal init = new BigDecimal(sc.nextLine().trim());
                        String accNo = service.createAccount(owner, init);
                        System.out.println("Account created: " + accNo);
                    }
                    case "2" -> {
                        System.out.print("Account number: ");
                        String acc = sc.nextLine().trim();
                        System.out.print("Amount to deposit: ");
                        BigDecimal amt = new BigDecimal(sc.nextLine().trim());
                        service.deposit(acc, amt);
                        System.out.println("Deposited " + amt);
                    }
                    case "3" -> {
                        System.out.print("Account number: ");
                        String acc = sc.nextLine().trim();
                        System.out.print("Amount to withdraw: ");
                        BigDecimal amt = new BigDecimal(sc.nextLine().trim());
                        service.withdraw(acc, amt);
                        System.out.println("Withdrawn " + amt);
                    }
                    case "4" -> {
                        System.out.print("From account: ");
                        String from = sc.nextLine().trim();
                        System.out.print("To account: ");
                        String to = sc.nextLine().trim();
                        System.out.print("Amount to transfer: ");
                        BigDecimal amt = new BigDecimal(sc.nextLine().trim());
                        service.transfer(from, to, amt);
                        System.out.println("Transferred " + amt + " from " + from + " to " + to);
                    }
                    case "5" -> {
                        System.out.print("Account number: ");
                        String acc = sc.nextLine().trim();
                        Account account = service.getAccount(acc);
                        if (account == null) {
                            System.out.println("Account not found: " + acc);
                        } else {
                            System.out.println("Statement for " + acc + " (" + account.getOwnerName() + ")");
                            List<Transaction> txs = account.getTransactions();
                            if (txs.isEmpty()) {
                                System.out.println("No transactions yet.");
                            } else {
                                txs.forEach(t -> System.out.println(t));
                                System.out.println("Current balance: " + account.getBalance());
                            }
                        }
                    }
                    case "6" -> {
                        running = false;
                        System.out.println("Exiting. Goodbye!");
                    }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            } catch (InsufficientFundsException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input / error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
                e.printStackTrace();
            }
        }

        sc.close();
    }
}