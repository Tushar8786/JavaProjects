package com.rahulcoder;

import java.util.*;

class Account {
    private String name;
    private int accountNumber;
    private int pin;
    private double balance;
    private ArrayList<String> transactions;

    public Account(String name, int accountNumber, int pin, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
        this.transactions = new ArrayList<>();
        transactions.add("Account created with balance: " + balance);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    public void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }
        balance += amount;
        transactions.add("Deposited: ₹" + amount);
        System.out.println("Deposit successful.");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            transactions.add("Withdrawn: ₹" + amount);
            System.out.println("Withdrawal successful.");
        }
    }

    public void showTransactions() {
        System.out.println("\nTransaction History:");
        for (String t : transactions) {
            System.out.println(t);
        }
    }
}

public class BankOops {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Account> accounts = new ArrayList<>();

    public static void main(String[] args) {

        // Pre-created accounts (for demo)
        accounts.add(new Account("Rahul", 101, 1234, 5000));
        accounts.add(new Account("Amit", 102, 5678, 3000));

        System.out.println("===== Welcome to Banking System =====");

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        Account currentAccount = findAccount(accNo);

        if (currentAccount == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        if (!currentAccount.validatePin(enteredPin)) {
            System.out.println("Incorrect PIN.");
            return;
        }

        int choice;
        do {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    currentAccount.checkBalance();
                    break;
                case 2:
                    System.out.print("Enter amount: ");
                    currentAccount.deposit(sc.nextDouble());
                    break;
                case 3:
                    System.out.print("Enter amount: ");
                    currentAccount.withdraw(sc.nextDouble());
                    break;
                case 4:
                    currentAccount.showTransactions();
                    break;
                case 5:
                    System.out.println("Thank you for using our bank.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }

    public static Account findAccount(int accNo) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                return acc;
            }
        }
        return null;
    }
}