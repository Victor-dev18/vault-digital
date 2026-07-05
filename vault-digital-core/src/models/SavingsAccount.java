package models;

import exceptions.InsufficientBalanceException;
import java.io.Serializable;

public class SavingsAccount extends Account implements Serializable {
    private static final double MINIMUM_BALANCE = 500.0;

    public SavingsAccount(String accountNumber, User user, double initialDeposit) {
        super(accountNumber, user, initialDeposit);
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            setBalance(getBalance() + amount);
            System.out.println("Successfully deposited ₹" + amount + ". New Balance: ₹" + getBalance());
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }
        if (getBalance() - amount < MINIMUM_BALANCE) {
            throw new InsufficientBalanceException("Cannot withdraw. Minimum balance of ₹" + MINIMUM_BALANCE + " must be maintained.");
        }
        setBalance(getBalance() - amount);
        System.out.println("Successfully withdrew ₹" + amount + ". Remaining Balance: ₹" + getBalance());
    }

    @Override
    public void transfer(Account targetAccount, double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            System.out.println("Invalid transfer amount.");
            return;
        }
        if (this.getBalance() - amount < MINIMUM_BALANCE) {
            throw new InsufficientBalanceException("Transfer failed. Minimum balance of ₹" + MINIMUM_BALANCE + " must be maintained.");
        }

        this.setBalance(this.getBalance() - amount);
        targetAccount.setBalance(targetAccount.getBalance() + amount);

        System.out.println("Successfully transferred ₹" + amount + " to Account: " + targetAccount.getAccountNumber());
        System.out.println("Your New Balance: ₹" + this.getBalance());
    }
}