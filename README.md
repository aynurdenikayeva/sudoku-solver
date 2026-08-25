# 🎮 Sudoku Game

A simple and interactive Sudoku game built with **Java 17**, **Spring Boot**, and **Thymeleaf**.

The application generates a new Sudoku puzzle automatically, allows the user to enter numbers directly into empty cells, validates answers, and detects when the puzzle is completed.

---

## 🚀 Features

- 🎲 Automatically generates a new Sudoku puzzle
- 🧩 Generates a complete valid Sudoku solution
- 🔢 Removes numbers to create the playable puzzle
- ✍️ Enter numbers directly into empty cells
- ✅ Validates user answers
- ❌ Shows an error when the entered number is incorrect
- 🔒 Prevents modification of predefined cells
- 🎉 Detects when the Sudoku is completed
- 🔄 Start a new game at any time
- 📱 Responsive design for smaller screens
- 🎨 Simple and clean user interface

---

## 🛠️ Technologies

- **Java 17**
- **Spring Boot 4.1.1**
- **Spring MVC**
- **Thymeleaf**
- **HTML5**
- **CSS3**
- **Maven**

---

## 📂 Project Structure

```text
sudoku/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── sudoku/
│   │   │               ├── SudokuApplication.java
│   │   │               │
│   │   │               ├── controller/
│   │   │               │   └── SudokuController.java
│   │   │               │
│   │   │               └── service/
│   │   │                   └── SudokuService.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   └── style.css
│   │       │
│   │       └── templates/
│   │           └── sudoku.html
│   │
│   └── test/
│
├── pom.xml
└── README.md
---
## 📸 Screenshot

![Sudoku Game]<img width="607" height="836" alt="Screenshot 2026-08-25 174120" src="https://github.com/user-attachments/assets/4a9e62c2-7cac-4a3b-9e95-90f2bf6c067d" />
![Sudoku Game]<img width="520" height="826" alt="Screenshot 2026-08-25 180617" src="https://github.com/user-attachments/assets/61c64cd3-ea28-4d59-b373-dce39dce2a03" />
