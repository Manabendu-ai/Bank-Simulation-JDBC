# 🏦 Bank Account Simulation

![Java](https://img.shields.io/badge/Java-8%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)

> A robust, console-based banking application built with Java and JDBC, demonstrating core OOP principles and secure database integration with MySQL.

## ✨ Features

* **🔐 Secure Authentication:** Login with a 4-digit PIN.
* **💸 Core Banking Operations:** Deposit, withdraw, and transfer funds.
* **📈 Transaction History:** View a timestamped log of all account activity.
* **🛡️ Robust Error Handling:** Custom exceptions for invalid inputs, insufficient funds, and invalid accounts.
* **💾 Persistent Storage:** All user data and transactions are saved securely in a MySQL database.

## 🛠️ Tech Stack

* **Backend:** Java 8+
* **Database:** MySQL
* **Driver:** MySQL Connector/J (JDBC)

## 🚀 Getting Started

### Prerequisites

* Java 8 or higher (JDK)
* MySQL Server
* MySQL Connector/J (`.jar` file)

### Installation

1.  Clone the repository:
    ```sh
    git clone [https://github.com/yourusername/Bank_Account_Simulation.git](https://github.com/yourusername/Bank_Account_Simulation.git)
    ```
2.  Set up your MySQL database and the required tables.
3.  Add your database credentials (URL, user, password) to the connection logic in the Java files.
4.  Ensure the `mysql-connector-j.jar` file is included in your project's build path.
5.  Compile and run the main class:
    ```sh
    java Simulation.java
    ```

## 📁 Project Structure

<details>
<summary>Click to view project structure</summary>

```bash
src/main/java/com/yourusername/bank/
├── credentials/
│   ├── Authenticate.java     # Handles login verification
├── Bank.java                 # Core banking operations
├── InsufficientBalanceException.java
├── InvalidAccountException.java
├── InvalidReceiverException.java
├── LoginAccount.java
├── OpenAccount.java
├── Operations.java           # Menu and operation logic
├── Simulation.java           # Main class to run the project
└── resources/                # Any resources or SQL scripts
