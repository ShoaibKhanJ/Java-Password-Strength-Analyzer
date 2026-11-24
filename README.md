# 🔐 Java Password Strength Analyzer

A console-based Password Strength Analyzer built using **Java** and Object-Oriented Programming (OOP) principles. It evaluates password strength based on length, uppercase letters, lowercase letters, digits, and special characters.

## 🚀 Features

- **Password Strength Analysis** – Evaluates password strength using a scoring system.
- **Character Validation** – Checks uppercase, lowercase, digits, and special characters.
- **Password Suggestions** – Provides recommendations based on missing security requirements.
- **Interactive CUI** – Menu-driven console interface.
- **Password Strength Guide** – Explains the application's strength categories.
- **Security Recommendations** – Displays basic password security practices.
- **Continuous Navigation** – Returns to the main menu after each operation.
- **Exit Option** – Closes the application gracefully.

## 🛠️ Technologies Used

- Java
- Java Scanner Class
- Object-Oriented Programming (OOP)
- Conditional Statements
- Loops
- String Handling
- Character Class

## 📁 Project Structure

```text
Java-Password-Strength-Analyzer/
│
├── src/
│   ├── Main.java
│   ├── PasswordAnalyzer.java
│   ├── PasswordResult.java
│   └── SecurityRules.java
│
├── FlowChart/
│
└── README.md
```

## 🧠 OOP Architecture

The project is divided into four classes, each with a specific responsibility.

| Class | Responsibility |
|---|---|
| `Main` | Controls the application and handles user interaction. |
| `PasswordAnalyzer` | Analyzes passwords and calculates strength scores. |
| `PasswordResult` | Stores and displays analysis results and suggestions. |
| `SecurityRules` | Defines password length requirements. |

## 📊 Password Scoring System

The analyzer uses a 100-point scoring system.

| Security Criteria | Points |
|---|---:|
| Minimum 8 characters | 20 |
| At least one uppercase letter | 20 |
| At least one lowercase letter | 20 |
| At least one digit | 20 |
| At least one special character | 20 |
| **Total** | **100** |

### Strength Classification

| Score | Password Strength |
|---|---|
| 0–40 | Weak |
| 60–80 | Medium |
| 100 | Strong |

The application also provides suggestions when a password does not meet a security requirement.

## ⚙️ Installation & Execution

### Prerequisites

- Java Development Kit (JDK)
- Visual Studio Code or any Java IDE
- Basic knowledge of running Java programs

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/Java-Password-Strength-Analyzer.git
```

### 2. Navigate to the Project

```bash
cd Java-Password-Strength-Analyzer
```

### 3. Compile the Java Files

```bash
javac -d out src/*.java
```

### 4. Run the Application

```bash
java -cp out Main
```

## 🖥️ Application Menu

```text
========================================
          SHOVY SECURITY SYSTEM
========================================
          PASSWORD ANALYZER v2.0
========================================

  [1] Analyze Password
  [2] Password Strength Guide
  [3] Security Recommendations
  [4] About Application
  [0] Exit Application

----------------------------------------
  Select an option:
```

After completing an operation, the application waits for the user to press Enter before returning to the main menu.

## 🎯 Learning Objectives

This project was developed to practice fundamental Java programming concepts:

- Classes and Objects
- Constructors
- Encapsulation
- Object Composition
- Methods and Method Calls
- Conditional Statements
- While and Do-While Loops
- String Manipulation
- Character Validation
- Scanner Input Handling


## 👨‍💻 Developer

**Shoaib Khan (2k26/CSM/120)  | Abdul Rafiu (2k26/CSM/7)**

Built as a hands-on Java and OOP learning project.

---

⭐ If you find this project useful, consider giving the repository a star!
