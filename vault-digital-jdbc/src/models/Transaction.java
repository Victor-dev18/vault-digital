package models;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Transaction implements Serializable {
    private String transactionId;
    private String type;
    private double amount;
    private LocalDateTime timestamp;

    public Transaction(String transactionId, String type, double amount) {
        this.transactionId = transactionId;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "[" + timestamp + "] " + type + ": ₹" + amount + " (ID: " + transactionId + ")";
    }
}