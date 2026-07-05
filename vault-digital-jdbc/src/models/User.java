package models;

import java.io.Serializable;
import java.time.LocalDateTime;

public class User implements Serializable {
    private String userId;
    private String name;
    private String email;
    private String phone;
    private String username;
    private String password;
    private LocalDateTime dateCreated;

    public User(String userId, String name, String email, String phone, String username, String password) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.username = username;
        this.password = password;
        this.dateCreated = LocalDateTime.now();
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }
    public String getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void displayProfile() {
        System.out.println("--- User Profile ---");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Member Since: " + dateCreated);
    }
}