package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // The connection string tells Java where the database is located and which one to use
    private static final String URL = "jdbc:mysql://localhost:3306/vault_digital";

    // Your MySQL credentials
    private static final String USER = "root";
    private static final String PASSWORD = "your_password_here"; // UPDATE THIS

    // This method returns an open connection to our database
    public static Connection getConnection() {
        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Successfully connected to the MySQL Database!");
            return connection;
        } catch (SQLException e) {
            System.err.println("❌ Database connection failed: " + e.getMessage());
            return null;
        }
    }
}