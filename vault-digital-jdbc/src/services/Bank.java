package services;

import exceptions.AccountNotFoundException;
import models.Account;
import models.SavingsAccount;
import models.User;

import java.util.UUID;

public class Bank {

    // Loads existing data from the file when the Bank starts up
    // private Map<String, Account> accounts = FileManager.loadAccounts();

    public String createSavingsAccount(User user, double initialDeposit) {
        String accNumber = String.valueOf(Math.abs(UUID.randomUUID().getMostSignificantBits())).substring(0, 10);

        // SQL Queries with ? placeholders
        String insertUserSQL = "INSERT IGNORE INTO users (user_id, name, email, phone, username, password) VALUES (?, ?, ?, ?, ?, ?)";
        String insertAccountSQL = "INSERT INTO accounts (account_number, user_id, account_type, balance) VALUES (?, ?, 'SAVINGS', ?)";

        // Try-with-resources automatically closes the database connection when done
        try (java.sql.Connection conn = utils.DatabaseConnection.getConnection();
             java.sql.PreparedStatement pstmtUser = conn.prepareStatement(insertUserSQL);
             java.sql.PreparedStatement pstmtAcc = conn.prepareStatement(insertAccountSQL)) {

            // 1. Fill in the ? for the User
            pstmtUser.setString(1, user.getUserId());
            pstmtUser.setString(2, user.getName());
            pstmtUser.setString(3, user.getEmail());
            pstmtUser.setString(4, user.getPhone());
            pstmtUser.setString(5, user.getUsername());
            pstmtUser.setString(6, user.getPassword());
            pstmtUser.executeUpdate(); // Runs the user insertion

            // 2. Fill in the ? for the Account
            pstmtAcc.setString(1, accNumber);
            pstmtAcc.setString(2, user.getUserId());
            pstmtAcc.setDouble(3, initialDeposit);
            pstmtAcc.executeUpdate(); // Runs the account insertion

            System.out.println("\n✅ Account Created Successfully in MySQL Database!");
            System.out.println("Your Account Number is: " + accNumber);

        } catch (java.sql.SQLException e) {
            System.err.println("❌ Database Error while creating account: " + e.getMessage());
        }

        return accNumber;
    }

    public Account getAccount(String accountNumber) throws AccountNotFoundException {
        // SQL query to join the accounts and users tables based on the user_id
        String query = "SELECT a.account_number, a.balance, u.user_id, u.name, u.email, u.phone, u.username, u.password " +
                "FROM accounts a JOIN users u ON a.user_id = u.user_id " +
                "WHERE a.account_number = ?";

        try (java.sql.Connection conn = utils.DatabaseConnection.getConnection();
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, accountNumber);
            java.sql.ResultSet rs = pstmt.executeQuery(); // We use executeQuery() for SELECT statements

            // If rs.next() is true, it means we found the account!
            if (rs.next()) {
                // 1. Reconstruct the User object from the database row
                User user = new User(
                        rs.getString("user_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("username"),
                        rs.getString("password")
                );

                // 2. Reconstruct the SavingsAccount object using the User and the balance
                return new SavingsAccount(
                        rs.getString("account_number"),
                        user,
                        rs.getDouble("balance")
                );
            } else {
                // If rs.next() is false, the account isn't in the database
                throw new AccountNotFoundException("Account number " + accountNumber + " does not exist.");
            }

        } catch (java.sql.SQLException e) {
            System.err.println("❌ Database Error fetching account: " + e.getMessage());
            return null; // Return null if the database fails
        }
    }

    public void transferMoney(String fromAccountNumber, String toAccountNumber, double amount) throws AccountNotFoundException {
        if (fromAccountNumber.equals(toAccountNumber)) {
            System.out.println("Error: Cannot transfer funds to the same account.");
            return;
        }

        Account sender = getAccount(fromAccountNumber);
        Account receiver = getAccount(toAccountNumber);

        sender.transfer(receiver, amount);

        updateBalance(sender.getAccountNumber(), sender.getBalance());
        updateBalance(receiver.getAccountNumber(), receiver.getBalance());

        // NEW: Record the transactions in the database
        recordTransaction(sender.getAccountNumber(), "TRANSFER OUT", amount);
        recordTransaction(receiver.getAccountNumber(), "TRANSFER IN", amount);
    }
    // Helper method to sync Java balances with the MySQL Database
    public void updateBalance(String accountNumber, double newBalance) {
        String query = "UPDATE accounts SET balance = ? WHERE account_number = ?";

        try (java.sql.Connection conn = utils.DatabaseConnection.getConnection();
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setDouble(1, newBalance);
            pstmt.setString(2, accountNumber);
            pstmt.executeUpdate();

            // We don't need a success message here, it happens silently in the background!

        } catch (java.sql.SQLException e) {
            System.err.println("❌ Database Error updating balance: " + e.getMessage());
        }
    }
    // 1. Method to record a transaction into the database
    public void recordTransaction(String accountNumber, String type, double amount) {
        String query = "INSERT INTO transactions (account_number, type, amount) VALUES (?, ?, ?)";

        try (java.sql.Connection conn = utils.DatabaseConnection.getConnection();
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, accountNumber);
            pstmt.setString(2, type);
            pstmt.setDouble(3, amount);
            pstmt.executeUpdate();

        } catch (java.sql.SQLException e) {
            System.err.println("❌ Database Error recording transaction: " + e.getMessage());
        }
    }

    // 2. Method to fetch and print the transaction history
    public void printTransactionHistory(String accountNumber) {
        String query = "SELECT type, amount, timestamp FROM transactions WHERE account_number = ? ORDER BY timestamp DESC";

        try (java.sql.Connection conn = utils.DatabaseConnection.getConnection();
             java.sql.PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, accountNumber);
            java.sql.ResultSet rs = pstmt.executeQuery();

            System.out.println("\n--- Transaction History for Account: " + accountNumber + " ---");
            boolean hasTransactions = false;

            while (rs.next()) {
                hasTransactions = true;
                String type = rs.getString("type");
                double amount = rs.getDouble("amount");
                java.sql.Timestamp time = rs.getTimestamp("timestamp");

                System.out.printf("[%s] %-15s : ₹%.2f\n", time, type, amount);
            }

            if (!hasTransactions) {
                System.out.println("No transactions found for this account.");
            }
            System.out.println("--------------------------------------------------");

        } catch (java.sql.SQLException e) {
            System.err.println("❌ Database Error fetching history: " + e.getMessage());
        }
    }

    // Call this before shutting down the application
//    public void saveData() {
//        FileManager.saveAccounts(this.accounts);
//    }
}