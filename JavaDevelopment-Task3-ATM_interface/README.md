# ATM Interface — Java Console Application

A robust, multi-class Java console application developed as part of the **Java Development Internship** at **Oasis Infobyte**. This program simulates an interactive ATM machine system supporting secure user authentication, account balance management, dynamic transaction logs, deposits, withdrawals, and inter-account fund transfers across multiple pre-registered accounts.

---

## 📌 Project Overview

* **Company:** Oasis Infobyte
* **Role:** Java Development Intern
* **Task:** Task 3 — ATM Interface
* **Language/Platform:** Java (JDK 26 / JDK 8+)
* **IDE Used:** VS Code
* **Architecture:** Object-Oriented Programming (6 Modular Java Classes)

---

## ✨ Features Checklist

- [x] **Secure Authentication:** Prompts users for User ID and PIN; denies access and terminates after 3 failed attempts.
- [x] **Pre-Registered Accounts Database:** Pre-configured with multiple registered bank accounts (`Bank of Andhra`) initialized with default balances and credentials.
- [x] **Interactive Main Menu:** Displays a structured menu for easy navigation after successful login.
- [x] **1. Transaction History:** Records and displays a real-time sequential log of all session activities (Initial Deposits, Withdrawals, Deposits, Transfers).
- [x] **2. Withdraw:** Prompts for withdrawal amount, checks for sufficient balance, updates account balance, and logs the transaction.
- [x] **3. Deposit:** Prompts for deposit amount, updates account balance, and logs the transaction.
- [x] **4. Transfer:** Prompts for recipient account number, validates recipient existence, checks sender balance, updates both sender and recipient accounts, and records transaction logs for both parties.
- [x] **5. Quit:** Displays a personalized thank-you message and exits the ATM session.
- [x] **Insufficient Balance Validation:** Automatically checks available funds before processing withdrawals or transfers, blocking transactions if funds are insufficient.
- [x] **Dynamic Transaction Storage:** Utilizes Java `ArrayList` collections to maintain historical records for every individual user.
- [x] **Robust Error Handling:** Employs `try-catch` blocks to capture `InputMismatchException` for invalid non-integer login inputs.

---

## ⚙️ Development Process Followed

1. **Requirement Analysis:** Mapped out core banking operations including PIN authentication, transaction logging, fund transfers, and balance checks across accounts.
2. **Object-Oriented Design (OOP):** Architecture divided across 6 dedicated classes:
   * `Main`: Entry point executing the login attempt loop.
   * `Login_Customer`: Handles user authentication inputs and manages exception trapping.
   * `Customer_Account`: Validates User ID/PIN against database and controls attempt counters.
   * `RegisteredBank_Accounts`: Data model storing customer attributes, credentials, initial balances, and `ArrayList` transaction logs.
   * `AtmInterface`: Driver menu routing options (History, Withdraw, Deposit, Transfer, Quit) and managing session loops.
   * `Money_Transactions`: Core business logic processing calculations, transfers, balance verifications, and history logging.
3. **Data Encapsulation & Validation:** Applied private fields with explicit getters and setters in `RegisteredBank_Accounts` to secure sensitive customer information.
4. **Inter-Account Transfers:** Developed `checkAccountExistence` to dynamic-search registered user database, enabling bi-directional ledger logging upon successful transfers.
5. **Testing & Verification:** Verified system stability across edge cases (incorrect PINs, non-existent account transfers, insufficient funds, and session exit prompts).

---

## 🛠️ Prerequisites

* **Java Development Kit:** JDK 26 (or JDK 8+)
* **Terminal / Command Prompt**

---

## 🚀 How to Run the Project

1. **Clone the main repository:**
   ```bash
   git clone https://github.com/sayyidakalaighar-prog/OIBSIP.git
   ```
2. **Navigate to Task 3 folder:**
   ```bash
   cd OIBSIP/JavaDevelopment-Task3-ATM_interface
   ```
3. **Compile and run:**
   ```bash
   javac Main.java
   java Main
   ```

## 🎮 How to Use the ATM
1. Run the application and enter your User ID and PIN when prompted (e.g., User ID: 100109, PIN: 1234).

2. Upon authentication, select an option from the main menu (1–5):

    1: View your complete Transaction History.

    2: Perform a Withdrawal.

    3: Make a Deposit.

    4: Perform an inter-bank Transfer to another registered account (e.g., Account No: 529002).

    5: Select Quit to end your session.


## 📸 Output & Proof of Execution

### 🔒 1. Secure Authentication & Attempt Limits
![Secure Authentication](./Screenshots/img1_Secure_Authentication.png)

### 📋 2. Main Menu & Exit Sequence
![Main Menu Display](./Screenshots/img2_MainMenu_Display.png)

### 💸 3. Withdrawal & Insufficient Balance Check
![Withdrawal Demo](./Screenshots/img3_Withdrawal.png)

### 💵 4. Deposit Operations
![Deposit Demo](./Screenshots/img4_Deposit.png)

### 🔄 5. Inter-Account Transfers
![Transfer Demo](./Screenshots/img5_Transfer.png)

### 📜 6. Complete Session Transaction History
![Transaction History](./Screenshots/img6_Transaction_History.png)