package com.mmcoe.pojo;

public class Accounts {

    private double balance;

    public Accounts(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return this.balance;
    }

    public double deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        balance = balance + amount;
        return balance;
    }

    public double withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        if (amount > balance) {
            throw new ArithmeticException("Insufficient balance");
        }

        balance = balance - amount;
        return balance;
    }
}