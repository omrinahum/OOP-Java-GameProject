# Breakout/Arkanoid Game 🎮

A classic Breakout-style arcade game built for an Object-Oriented Programming course. Control a paddle, bounce a ball, and destroy colorful blocks to score points!

![Game Screenshot](screenshots/game_example.png)


## 📁 Project Structure

This project is divided into 4 assignments, each building on the previous:

- **ass1** - Boolean expression evaluator (separate logic project)
- **ass2** - Basic animations (bouncing balls, physics)
- **ass3** - First playable game (blocks, paddle, collision)
- **ass4** - **Final complete game** ⭐ (scoring, events, advanced features)

## 🎮 What's This?

A **Breakout/Arkanoid** game where you:
- Control a paddle (yellow bar) with arrow keys
- Bounce a ball to break colored blocks
- Score points for each block destroyed
- Try not to let the ball fall!

## 🧠 OOP Concepts Used

This project demonstrates key Object-Oriented Programming principles:

### Core Principles
- **Encapsulation** - Classes hide internal data (Point, Ball, Rectangle)
- **Inheritance** - Shared behavior in base classes (BaseExpression)
- **Polymorphism** - Interfaces for uniform treatment (Sprite, Collidable)
- **Abstraction** - Interfaces define contracts (HitListener, Expression)

### Design Patterns
- **Observer Pattern** - Blocks notify listeners when hit (scoring, removal)
- **MVC Separation** - Game logic separated from rendering
- **Interface Segregation** - Different interfaces for different capabilities

### Package Organization (Assignment 4)
```
Collidables/  → Collision detection (Block, Paddle)
Game/         → Main game loop and environment
Geometry/     → Math primitives (Point, Line, Rectangle)
Hit/          → Event system (listeners for scoring, removal)
Sprites/      → Visual elements (Ball, ScoreIndicator)
```

## 🚀 How to Run

### Quick Start (Windows)

**Easiest Way - Use the script:**
```bash
run-game.bat
```

**Or manually:**
```powershell
cd ass4
javac -cp "..\biuoop-1.4.jar;bin" -d bin src\*.java src\Collidables\*.java src\Game\*.java src\Geometry\*.java src\Hit\*.java src\Other\*.java src\Sprites\*.java
java -cp "bin;..\biuoop-1.4.jar" Ass4Game
```

### Controls
- **← →** Arrow keys to move paddle
- Don't let the ball fall!

### Run Other Versions

**Assignment 3 (simpler game):**
```powershell
cd ass3
javac -cp "..\biuoop-1.4.jar;bin" -d bin src\*.java
java -cp "bin;..\biuoop-1.4.jar" Ass3Game
```

**Assignment 2 (animations):**
```powershell
cd ass2
javac -cp "..\biuoop-1.4.jar;bin" -d bin src\*.java
java -cp "bin;..\biuoop-1.4.jar" MultipleBouncingBallsAnimation 50 100 150
```

**Assignment 1 (boolean expressions):**
```powershell
cd ass1
javac -cp "bin" -d bin src\*.java
java -cp "bin" ExpressionsTest
```

### Linux/Mac
Replace `;` with `:` in classpath:
```bash
javac -cp "../biuoop-1.4.jar:bin" -d bin src/*.java ...
java -cp "bin:../biuoop-1.4.jar" Ass4Game
```

## 📝 Requirements

- Java JDK 8 or higher
- `biuoop-1.4.jar` (included in project)

---

**Author:** Omri Nahum | Bar-Ilan University OOP Course
