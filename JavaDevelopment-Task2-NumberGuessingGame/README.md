# Number Guessing Game — Java Console Application

A feature-rich, interactive Java console application developed as part of the **Java Development Internship** at **Oasis Infobyte**. This program challenges players to guess a randomly generated number within a set number of attempts across selectable difficulty levels, tracking scores and performance across multiple rounds.

---

## 📌 Project Overview

* **Company:** Oasis Infobyte
* **Role:** Java Development Intern
* **Task:** Task 2 — Number Guessing Game
* **Language/Platform:** Java (JDK 26)
* **IDE Used:** VS Code

---

## ✨ Features Checklist

- [x] **Random Number Generation:** Automatically generates a random secret number at the start of each round based on the chosen difficulty.
- [x] **User Input Handling:** Accepts real-time user guesses via standard console input (`Scanner`).
- [x] **Dynamic Feedback:** Evaluates guesses instantly and gives immediate feedback: `"Too High!"`, `"Too Low!"`, or `"Correct!"`.
- [x] **Attempt Counter:** Displays the current attempt count relative to the allowed limit throughout each round.
- [x] **Attempt Limit & Loss Detection:** Enforces strict attempt limits per level; displays a `"You Lost!"` message along with the secret number if limits are exceeded.
- [x] **Play Again Option:** Prompt after each round allowing players to play another round or exit.
- [x] **Round & Score Tracking:** Tracks round summaries and calculates dynamic scores based on performance and average total scores across multiple rounds.
- [x] **Difficulty Levels (Bonus):**
  - **Easy:** Range 1–50, 10 Attempts
  - **Medium:** Range 1–100, 7 Attempts
  - **Hard:** Range 1–200, 5 Attempts
- [x] **Robust Error Handling:** Employs `try-catch` blocks for `InputMismatchException` to prevent application crashes when non-numeric inputs are entered.

---

## ⚙️ Development Process Followed

1. **Requirement Analysis:** Defined key features including random range limits, attempt tracking, feedback conditions, dynamic scoring, and replay options.
2. **Logic & Flow Architecture:** Designed the game flow using a `while` loop for attempts, switch-case statements for difficulty selection, and custom methods to handle round scoring.
3. **Input Validation:** Wrapped inputs in a `try-catch` block (`InputMismatchException`) to gracefully handle invalid user entries without crashing.
4. **Scoring Logic:** Applied a relative formula ((Max Attempts - Attempts Used) / Max Attempts ) * 100 to reward efficiency, tracking round and cumulative averages.
5. **Testing & Verification:** Executed multi-round runs across Easy, Medium, and Hard modes to verify edge cases, out-of-bounds input warnings, and final game termination.

---

## 🛠️ Prerequisites

Make sure you have Java Development Kit (JDK) installed on your system.

* **Java Version:** JDK 26 (or JDK 8+)
* **Terminal / Command Prompt**

---

## 🚀 How to Run the Project

1. **Clone the main repository:**
   ```bash 
   git clone https://github.com/sayyidakalaighar-prog/OIBSIP.git 
   ```

2. **Navigate to Task 2 folder:**
   ```bash
   cd OIBSIP/JavaDevelopment-Task2-NumberGuessingGame
   ```

3. **Compile and run:**
   ```bash
   javac NumberGuessGame.java
   java NumberGuessGame
   ```
   


## 🎮 How to Play
1. Run the application and enter your Gamer Name when prompted.

2. Select your preferred Difficulty Level (1 for Easy, 2 for Medium, 3 for Hard).

3. Enter your guesses within the displayed numerical range.

4. Follow the feedback provided after each guess (Too High!, Too Low!).

5. Complete the round, check your round score, and decide whether to play another round!


## 📸 Output & Proof of Execution

### Round 1: Easy Level
![Easy Level Demo](./Round-1_Easy_level_game.png)

### Round 2: Medium Level
![Medium Level Demo](./Round-2_Medium_level_game.png)

### Round 3: Hard Level
![Hard Level Demo](./Round-3_Hard_level_game.png)