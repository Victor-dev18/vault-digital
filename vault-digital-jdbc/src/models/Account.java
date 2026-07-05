package models;

import java.io.Serializable;
import java.time.LocalDateTime;

public abstract class Account implements Serializable {
    private String accountNumber;
    private double balance;
    private User user;
    private LocalDateTime dateCreated;

    public Account(String accountNumber, User user, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.user = user;
        this.balance = initialDeposit;
        this.dateCreated = LocalDateTime.now();
    }

    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);
    public abstract void transfer(Account targetAccount, double amount);

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }
}