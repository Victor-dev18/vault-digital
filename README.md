# 🏦 Vault Digital: The Java Backend Journey

Welcome to the Vault Digital monorepo! This repository serves as a showcase of my backend engineering evolution. Instead of building a single static project, I am building the same banking system multiple times, upgrading the architecture, tech stack, and design patterns with each iteration.

## 🗺️ Project Architecture Map

This repository contains completely independent versions of the Vault Digital backend:

### 1. [Vault Digital (Core Java + File I/O)](./vault-digital-core)
* **Status:** Built
* **Tech:** Core Java 21, OOP, Collections, File Serialization.
* **Concept:** A completely stateless architecture relying on `.dat` files for persistent storage.

### 2. [Vault Digital (JDBC + MySQL)](./vault-digital-jdbc)
* **Status:** Built
* **Tech:** Core Java 21, JDBC, MySQL, Relational Database Design.
* **Concept:** Upgraded to a true database-driven architecture, eliminating local memory states in favor of real-time SQL transactions.

---
*Built by Victor Devanand Kongala to demonstrate progressive backend engineering competence.*