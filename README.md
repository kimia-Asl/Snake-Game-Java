# 🐍 Snake Game - Java

A classic Snake game developed in Java using the Swing GUI framework.

The project demonstrates object-oriented programming principles, game logic, event handling, keyboard interaction, and graphical user interface development.

## 🎮 Gameplay

The player controls a snake that moves around the game board, collects food, and grows in length.

The objective is to achieve the highest possible score without hitting the walls or colliding with the snake's own body.

## 📸 Screenshot

![Snake Game Screenshot](screenshots/snake-game.jpg)

## ✨ Features

- Graphical User Interface built with Java Swing
- Real-time snake movement
- Keyboard controls using Arrow Keys and WASD
- Random food generation
- Snake growth after eating food
- Collision detection with walls and the snake's body
- Dynamic scoring system
- Game Over screen
- Restart functionality
- Win condition when the board is completely filled

## 🛠️ Technologies

- Java
- Java Swing
- Java AWT
- Object-Oriented Programming (OOP)
- Java Collections Framework

## 📁 Project Structure

```text
Snake-Game-Java/
│
├── src/
│   └── snake/
│       ├── Main.java
│       ├── BoardPanel.java
│       ├── GamePanel.java
│       ├── Snake.java
│       ├── Food.java
│       └── Point.java
│
├── .gitignore
└── README.md
```

## 🎯 Controls

| Key | Action |
|---|---|
| ↑ | Move Up |
| ↓ | Move Down |
| ← | Move Left |
| → | Move Right |
| W | Move Up |
| S | Move Down |
| A | Move Left |
| D | Move Right |
| Space | Restart after Game Over |

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK 8 or later)
- A Java-compatible terminal or IDE

### Clone the Repository

```bash
git clone https://github.com/kimia-Asl/Snake-Game-Java.git
cd Snake-Game-Java
```

### Compile the Project

```bash
mkdir -p out
javac -d out src/snake/*.java
```

### Run the Game

```bash
java -cp out snake.Main
```

## 🧠 Concepts Demonstrated

- Object-Oriented Programming
- Classes and Objects
- Encapsulation
- Separation of Responsibilities
- Event Handling
- GUI Development with Swing
- Game Loops and Timers
- Collision Detection
- Random Number Generation
- Java Collections

## 📌 Future Improvements

- Difficulty levels
- High score tracking
- Sound effects
- Pause and resume functionality
- Improved animations
- Customizable game themes

## 👩‍💻 Author

**Kimia Asl**

GitHub: [@kimia-Asl](https://github.com/kimia-Asl)

---

If you enjoyed this project, feel free to explore the repository!
