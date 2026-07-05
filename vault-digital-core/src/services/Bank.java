package services;

import exceptions.AccountNotFoundException;
import models.Account;
import models.SavingsAccount;
import models.User;
import utils.FileManager;

import java.util.Map;
import java.util.UUID;

public class Bank {

    // Loads existing data from the file when the Bank starts up
    private Map<String, Account> accounts = FileManager.loadAccounts();

    public String createSavingsAccount(User user, double initialDeposit) {
        String accNumber = String.valueOf(Math.abs(UUID.randomUUID().getMostSignificantBits())).substring(0, 10);

        Account newAccount = new SavingsAccount(accNumber, user, initialDeposit);
        accounts.put(accNumber, newAccount);

        System.out.println("\nAccount Created Successfully!");
        System.out.println("Your Account Number is: " + accNumber);
        return accNumber;
    }

    public Account getAccount(String accountNumber) throws AccountNotFoundException {
        if (!accounts.containsKey(accountNumber)) {
            throw new AccountNotFoundException("Account number " + accountNumber + " does not exist.");
        }
        return accounts.get(accountNumber);
    }

    public void transferMoney(String fromAccountNumber, String toAccountNumber, double amount) throws AccountNotFoundException {
        if (fromAccountNumber.equals(toAccountNumber)) {
            System.out.println("Error: Cannot transfer funds to the same account.");
            return;
        }

        Account sender = getAccount(fromAccountNumber);
        Account receiver = getAccount(toAccountNumber);

        sender.transfer(receiver, amount);
    }

    // Call this before shutting down the application
    public void saveData() {
        FileManager.saveAccounts(this.accounts);
    }
}