import models.Account;
import models.User;
import services.Bank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();

        User testUser = new User("U001", "Victor", "victor@email.com", "9876543210", "victor", "pass123");

        System.out.println("====================================");
        System.out.println("  WELCOME TO VAULT DIGITAL BANKING  ");
        System.out.println("====================================");

        while (true) {
            System.out.println("\n1. Open Savings Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Funds");
            System.out.println("5. Check Balance");
            System.out.println("6. Exit and Save");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter initial deposit amount: ₹");
                        double initialDeposit = scanner.nextDouble();
                        bank.createSavingsAccount(testUser, initialDeposit);
                        break;
                    case 2:
                        System.out.print("Enter Account Number: ");
                        String depAcc = scanner.nextLine();
                        System.out.print("Enter Deposit Amount: ₹");
                        double depAmount = scanner.nextDouble();
                        Account accToDeposit = bank.getAccount(depAcc);
                        accToDeposit.deposit(depAmount);
                        break;
                    case 3:
                        System.out.print("Enter Account Number: ");
                        String withAcc = scanner.nextLine();
                        System.out.print("Enter Withdrawal Amount: ₹");
                        double withAmount = scanner.nextDouble();
                        Account accToWithdraw = bank.getAccount(withAcc);
                        accToWithdraw.withdraw(withAmount);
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
                        System.out.println("Saving data...");
                        bank.saveData();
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