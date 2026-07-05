package utils;

import models.Account;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class FileManager {
    private static final String FILE_PATH = "accounts.dat";

    public static void saveAccounts(Map<String, Account> accounts) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(accounts);
            System.out.println("Bank data saved successfully to disk.");
        } catch (IOException e) {
            System.err.println("Error saving data to file: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Account> loadAccounts() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            System.out.println("No previous data found. Starting a fresh bank database.");
            return new HashMap<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            System.out.println("Bank data loaded successfully from disk.");
            return (Map<String, Account>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading data: " + e.getMessage());
            return new HashMap<>();
        }
    }
}