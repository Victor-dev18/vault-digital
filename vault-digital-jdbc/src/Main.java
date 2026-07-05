import models.Account;
import models.User;
import services.Bank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        utils.DatabaseConnection.getConnection();
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();

        User testUser = new User("U001", "Victor", "victor@email.com", "9876543210", "victor", "pass123");

        // ANSI escape codes for a sleek, futuristic terminal look
        String cyan = "\u001B[36m";
        String reset = "\u001B[0m";
        String bold = "\u001B[1m";

        System.out.println(cyan + bold);
        System.out.println(" __      __         _ _     ___  _       _ _        _ ");
        System.out.println(" \\ \\    / /_ _ _  _| | |_  |   \\(_)__ _ (_) |_ __ _| |");
        System.out.println("  \\ \\/\\/ / _` | || | |  _| | |) | / _` || |  _/ _` | |");
        System.out.println("   \\_/\\_/\\__,_|\\_,_|_|\\__| |___/|_\\__, ||_|\\__\\__,_|_|");
        System.out.println("                                  |___/               ");
        System.out.println(reset);
        System.out.println("              " + bold + "S E C U R E   B A N K I N G" + reset);
        System.out.println("=========================================================");

        while (true) {
            System.out.println("\n1. Open Savings Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Funds");
            System.out.println("5. Check Balance");
            System.out.println("6. Transaction History"); // NEW OPTION
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter initial deposit amount: ₹");
                        double initialDeposit = scanner.nextDouble();
                        String newAcc = bank.createSavingsAccount(testUser, initialDeposit);
                        bank.recordTransaction(newAcc, "INITIAL DEPOSIT", initialDeposit);
                        break;
                    case 2:
                        System.out.print("Enter Account Number: ");
                        String depAcc = scanner.nextLine();
                        System.out.print("Enter Deposit Amount: ₹");
                        double depAmount = scanner.nextDouble();
                        Account accToDeposit = bank.getAccount(depAcc);
                        accToDeposit.deposit(depAmount);
                        bank.updateBalance(accToDeposit.getAccountNumber(), accToDeposit.getBalance());

                        // Record it!
                        bank.recordTransaction(accToDeposit.getAccountNumber(), "DEPOSIT", depAmount);
                        break;
                    case 3:
                        System.out.print("Enter Account Number: ");
                        String withAcc = scanner.nextLine();
                        System.out.print("Enter Withdrawal Amount: ₹");
                        double withAmount = scanner.nextDouble();
                        Account accToWithdraw = bank.getAccount(withAcc);
                        accToWithdraw.withdraw(withAmount);
                        bank.updateBalance(accToWithdraw.getAccountNumber(), accToWithdraw.getBalance());

                        // Record it!
                        bank.recordTransaction(accToWithdraw.getAccountNumber(), "WITHDRAWAL", withAmount);
                        break;
                    case 4:
                        System.out.print("Enter Sender Account Number: ");
                        String senderAcc = scanner.nextLine();
                        System.out.print("Enter Receiver Account Number: ");
                        String receiverAcc = scanner.nextLine();
                        System.out.print("Enter Transfer Amount: ₹");
                        double transferAmount = scanner.nextDouble();
                        bank.transferMoney(senderAcc, receiverAcc, transferAmount);
                        break;
                    case 5:
                        System.out.print("Enter Account Number: ");
                        String balAcc = scanner.nextLine();
                        Account accToBalance = bank.getAccount(balAcc);
                        System.out.println("Current Balance: ₹" + accToBalance.getBalance());
                        break;
                    case 6:
                        System.out.print("Enter Account Number: ");
                        String histAcc = scanner.nextLine();
                        bank.printTransactionHistory(histAcc);
                        break;
                    case 7:
                        System.out.println("Thank you for using Vault Digital. Goodbye!");
                        scanner.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }
}