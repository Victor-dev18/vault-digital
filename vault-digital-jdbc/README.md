---

# 🏦 Vault Digital | JDBC & MySQL Banking System

A robust, console-based digital banking application built using **Core Java** and **JDBC (Java Database Connectivity)**. This iteration upgrades the original core architecture by integrating a **MySQL relational database**, demonstrating fundamental backend engineering concepts like database connectivity, raw SQL execution, and stateless application design.

---

## 📌 Project Overview

**Vault Digital (JDBC Version)** is a banking system designed to simulate real-world backend operations.

Instead of relying on volatile memory (`HashMap`) and file serialization, this version persists all account, user, and transaction data instantly to a MySQL database. The application is completely **stateless**—meaning it fetches and updates data in real-time, preventing data loss and allowing for a true enterprise-like data flow.

This project showcases:

* Clean Object-Oriented Design
* Layered Application Architecture
* Relational Database Management (RDBMS)
* Java Database Connectivity (JDBC) Integration
* SQL CRUD Operations & SQL Injection Prevention
* Real-time Transaction Tracking
* Custom Exception Handling

---

# ✨ Features

### 🏦 Account Management

* Create new savings accounts linked to customer profiles.
* Auto-generated unique 10-digit account numbers.
* Secure relational mapping between `users` and `accounts`.

### 💰 Banking Operations

* Deposit and withdraw money with real-time database updates.
* Check real-time account balances via SQL `SELECT` queries.

### 🔄 Fund Transfer

* Transfer money securely between two bank accounts.
* Enforces ACID-like logical checks (minimum balance, valid accounts).
* Updates both sender and receiver balances simultaneously.

### 📜 Transaction History Ledger *(New in this version)*

* Automatically records every deposit, withdrawal, and transfer.
* Fetches and displays a chronological ledger of account activity using SQL `ORDER BY timestamp DESC`.

### ✅ Business Rule Validation

* Minimum balance enforcement.
* Prevent transfers to the same account.
* Gracefully handles runtime errors using custom exceptions (`AccountNotFoundException`, `InsufficientBalanceException`).

### 💾 Real-Time Database Persistence

All banking data is instantly saved into a **MySQL Database** (`vault_digital`).
There is no "Save and Exit" requirement—if the application crashes, the data remains perfectly intact in the database.

---

# 🛠️ Tech Stack

| Category | Technology |
| --- | --- |
| Language | Java 21 |
| IDE | IntelliJ IDEA / Eclipse / VS Code |
| Architecture | Layered Architecture |
| Database | MySQL 8.x |
| Database API | JDBC (Java Database Connectivity) |
| Driver | MySQL Connector/J |

---

# 🧠 Core Java & Database Concepts Demonstrated

## JDBC & Relational Databases

* **DriverManager & Connection:** Establishing secure links to MySQL.
* **PreparedStatements:** Executing parameterized SQL queries to completely prevent SQL Injection attacks.
* **ResultSet Processing:** Mapping database rows back into Java Objects (`User`, `Account`, `Transaction`).
* **SQL Operations:** Extensive use of `INSERT`, `UPDATE`, `SELECT`, and `JOIN` queries.

## Object-Oriented Programming (OOP)

* **Encapsulation:** Private fields mapped to database columns.
* **Inheritance & Abstraction:** Abstract `Account` base class extended by `SavingsAccount`.
* **Polymorphism:** Overridden transaction methods for specific account types.

## Architecture Refactoring

* Transitioned from a **Stateful** architecture (RAM/Collections) to a **Stateless** architecture (Database-driven).

---

# 📂 Project Structure

```text
vault-digital-jdbc/
│
├── src/
│   ├── exceptions/
│   │   ├── AccountNotFoundException.java
│   │   └── InsufficientBalanceException.java
│   │
│   ├── models/
│   │   ├── Account.java
│   │   ├── SavingsAccount.java
│   │   ├── Transaction.java
│   │   └── User.java
│   │
│   ├── services/
│   │   └── Bank.java (Executes SQL Business Logic)
│   │
│   ├── utils/
│   │   └── DatabaseConnection.java (JDBC Setup)
│   │
│   └── Main.java (Console UI)
│
└── vault_digital_schema.sql (Database setup script)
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
        ┌───────────┴───────────┐
        ▼                       ▼
 Object Mapping           JDBC Execution
 (Models)                       │
                                ▼
                      DatabaseConnection.java
                                │
                                ▼
                       MySQL Database
                    (vault_digital schema)
```

---

# 🚀 Getting Started

## Prerequisites

* Java Development Kit (JDK 17 or higher)
* MySQL Server installed and running
* MySQL Connector/J `.jar` file (or Maven dependency)

---

## Installation & Database Setup

**1. Clone the repository**

```bash
git clone https://github.com/Victor-dev18/vault-digital.git
cd vault-digital/vault-digital-jdbc
```

**2. Setup the MySQL Database**

Open your MySQL CLI or Workbench and run the schema setup:

```sql
CREATE DATABASE vault_digital;
USE vault_digital;
-- (Execute the table creation scripts for users, accounts, and transactions)
```

**3. Configure Credentials**

Open `src/utils/DatabaseConnection.java` and update the database password to match your local MySQL setup:

```java
private static final String USER = "root";
private static final String PASSWORD = "your_password_here";
```

**4. Run the application**

Compile and run `Main.java` from your IDE, ensuring the JDBC connector is added to your project libraries.

---

# 💻 Sample Console Output

```text
✅ Successfully connected to the MySQL Database!

====================================
   WELCOME TO VAULT DIGITAL BANK
====================================

1. Open Savings Account
2. Deposit Money
3. Withdraw Money
4. Transfer Funds
5. Check Balance
6. Transaction History
7. Exit

Choose an option:
```

---

# 🔄 Banking Workflow

```text
User Input
      │
      ▼
Bank Service validation
      │
      ▼
PreparedStatement compiles SQL
      │
      ▼
Execute against MySQL
      │
      ▼
ResultSet maps data back to Java Object
      │
      ▼
Display to User
```

---

# 👨‍💻 Author

**Victor Devanand Kongala**

B.Tech Electronics & Communication Engineering

Passionate about Backend Development, Core Java, Distributed Systems, and Software Engineering.

---

## ⭐ Project Goal

This JDBC iteration of Vault Digital serves to demonstrate growth from basic file-handling to **enterprise-level database integration**. It proves an understanding of how backend applications actually communicate with persistent data stores, setting the perfect foundation for transitioning into ORM frameworks like Hibernate and Spring Data JPA.