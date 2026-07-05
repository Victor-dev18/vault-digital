# 🏦 Vault Digital | Core Java Digital Banking System

A robust, console-based digital banking application built entirely using **Core Java**. This project demonstrates strong fundamentals in **Object-Oriented Programming (OOP)**, **Java Collections Framework**, **Exception Handling**, and **File Serialization** without relying on external frameworks or databases.

---

## 📌 Project Overview

**Vault Digital** is a lightweight banking system designed to simulate real-world banking operations while emphasizing clean software architecture and Core Java concepts.

Instead of using a database, all account information is maintained in memory and persisted using Java's object serialization (`.dat` files). The project follows a layered architecture to separate business logic, models, utilities, and exception handling, making the codebase modular and maintainable.

This project showcases:

- Clean Object-Oriented Design
- Layered Application Architecture
- File-Based Persistence
- Efficient Data Management using Collections
- Business Rule Enforcement
- Custom Exception Handling

---

# ✨ Features

### 🏦 Account Management

- Create new savings accounts
- Auto-generated unique 10-digit account numbers
- Store customer information securely

### 💰 Banking Operations

- Deposit money
- Withdraw money
- Check account balance
- View account information

### 🔄 Fund Transfer

- Transfer money between two bank accounts
- Validation for invalid recipient accounts
- Prevent transfers to the same account

### ✅ Business Rule Validation

- Minimum balance enforcement
- Prevent overdrafts
- Reject negative deposits
- Reject invalid withdrawal amounts
- Input validation throughout the application

### ⚠️ Custom Exception Handling

Gracefully handles runtime errors using custom exceptions.

- `AccountNotFoundException`
- `InsufficientBalanceException`

### 💾 Persistent Storage

All banking data is automatically saved into:

```
accounts.dat
```

using Java Serialization.

When the application restarts, users can continue from the previous session without losing data.

---

# 🛠️ Tech Stack

| Category | Technology |
|-----------|------------|
| Language | Java 21 |
| IDE | IntelliJ IDEA / Eclipse / VS Code |
| Architecture | Layered Architecture |
| Database | None (File Serialization) |
| Data Structure | HashMap |
| File Handling | ObjectInputStream / ObjectOutputStream |

---

# 🧠 Core Java Concepts Demonstrated

## Object-Oriented Programming

### Encapsulation

- Private member variables
- Controlled access through getters/setters

### Inheritance

```text
Account
     ▲
     │
SavingsAccount
```

### Abstraction

- Abstract `Account` class
- Abstract transaction methods

### Polymorphism

- Overridden transaction methods
- Dynamic method dispatch

---

## Java Collections Framework

Uses

```java
HashMap<AccountNumber, Account>
```

Benefits:

- O(1) account lookup
- Fast deposits
- Fast withdrawals
- Efficient transfers

---

## Exception Handling

Custom exceptions:

```text
AccountNotFoundException
InsufficientBalanceException
```

Used for:

- Invalid account numbers
- Low account balance
- Invalid transactions

---

## File I/O & Serialization

Uses

- `Serializable`
- `ObjectOutputStream`
- `ObjectInputStream`

to persist application data locally.

---

# 📂 Project Structure

```text
DigitalBankingSystem_OOP/
│
├── src/
│
├── exceptions/
│   ├── AccountNotFoundException.java
│   └── InsufficientBalanceException.java
│
├── models/
│   ├── Account.java
│   ├── SavingsAccount.java
│   ├── Transaction.java
│   └── User.java
│
├── services/
│   └── Bank.java
│
├── utils/
│   └── FileManager.java
│
├── Main.java
│
└── accounts.dat
```

---

# 🏗️ Architecture

```text
                Console UI
                    │
                    ▼
              Main.java
                    │
                    ▼
             Bank Service Layer
                    │
        ┌───────────┼───────────┐
        ▼           ▼           ▼
   Account      Transaction    User
      Models        Models     Models
                    │
                    ▼
             HashMap Storage
                    │
                    ▼
             FileManager.java
                    │
                    ▼
              accounts.dat
```

---

# 🚀 Getting Started

## Prerequisites

- Java Development Kit (JDK 17 or higher)
- IntelliJ IDEA / Eclipse / VS Code

---

## Installation

Clone the repository

```bash
git clone https://github.com/Victor-dev18/vault-digital-core.git
```

Navigate into the project

```bash
cd vault-digital-core
```

Compile the project

```bash
javac src/Main.java
```

Run the application

```bash
java Main
```

Or simply run `Main.java` from your IDE.

---

# 💻 Sample Console Output

```text
====================================
   WELCOME TO VAULT DIGITAL BANK
====================================

1. Open Savings Account
2. Deposit Money
3. Withdraw Money
4. Transfer Funds
5. Check Balance
6. Exit and Save

Choose an option:
```

---

# 🔄 Banking Workflow

```text
Create Account
      │
      ▼
Generate Account Number
      │
      ▼
Store in HashMap
      │
      ▼
Deposit / Withdraw
      │
      ▼
Transfer Funds
      │
      ▼
Save to accounts.dat
```

---

# 📚 Key Learning Outcomes

This project demonstrates practical knowledge of:

- Core Java
- Object-Oriented Programming
- SOLID-inspired design
- Layered Architecture
- Java Collections Framework
- Custom Exception Handling
- File Serialization
- Console Application Development
- Backend Business Logic Implementation

---


# 👨‍💻 Author

**Victor Devanand**

B.Tech Electronics & Communication Engineering

Passionate about Backend Development, Core Java, Distributed Systems, and Software Engineering.

---

## ⭐ Project Goal

Vault Digital was built to demonstrate strong **Core Java programming skills**, **clean software architecture**, and **backend engineering fundamentals**. It serves as a portfolio-ready project showcasing the implementation of a real-world banking system without relying on external frameworks or databases.
