# Fitness Planner

<div align="center">

![Java](https://img.shields.io/badge/Java-Console%20Application-red?style=for-the-badge&logo=openjdk)
![Status](https://img.shields.io/badge/Status-In%20Development-blue?style=for-the-badge)
![Project](https://img.shields.io/badge/Project-Fitness%20Planner-green?style=for-the-badge)

**A menu-driven Java console application for creating simple fitness profiles, calculating BMI, and displaying personalized workout and diet guidance.**

</div>

---

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [How It Works](#how-it-works)
- [Getting Started](#getting-started)
- [Application Menu](#application-menu)
- [Core Classes](#core-classes)
- [Current Project Status](#current-project-status)
- [Future Improvements](#future-improvements)

---

## Overview

**Fitness Planner** is a beginner-friendly Java project that uses object-oriented programming concepts to manage user fitness information. The application allows users to register, log in, update profile details, calculate BMI, and work with diet and workout plan abstractions.

The project is designed as a simple console-based fitness assistant and is useful for learning:

| Concept | Where It Appears |
|---|---|
| Classes and objects | `User`, `VegDiet`, `NonVegDiet`, workout classes |
| Interfaces | `DietPlan`, `WorkoutPlan` |
| Collections | `HashMap<String, User>` for user storage |
| Encapsulation basics | User profile fields and profile update methods |
| Menu-driven programming | Main application loop in `FitnessPlanner` |
| Console input handling | `Scanner` usage throughout the app |

---

## Features

| Feature | Description |
|---|---|
| User Registration | Stores username, name, age, weight, height, and medical history |
| Login System | Allows registered users to access their fitness profile |
| BMI Calculation | Calculates BMI from weight and height |
| BMI Category | Classifies users as underweight, normal weight, overweight, or obese |
| Diet Plan Support | Includes vegetarian and non-vegetarian diet plan classes |
| Workout Plan Support | Includes muscle gain and fat loss workout classes |
| Profile Update | Allows logged-in users to update weight, height, and medical history |
| Logout and Exit | Supports session logout and safe program exit |

---

## Tech Stack

| Tool | Purpose |
|---|---|
| Java | Main programming language |
| Java Collections Framework | Stores registered users in memory |
| Console / Terminal | Runs the interactive menu |
| OpenJDK / JDK | Compiles and executes the program |

---

## Project Structure

```text
Fitness Planner/
├── FitnessPlanner.java
└── README.md
```

### Main File

`FitnessPlanner.java` contains all application classes:

- `User`
- `DietPlan`
- `VegDiet`
- `NonVegDiet`
- `WorkoutPlan`
- `MuscleGainWorkout`
- `FatLossWorkout`
- `FitnessPlanner`

---

## How It Works

```text
Start Application
       |
       v
Show Main Menu
       |
       v
Register or Login
       |
       v
Store / Retrieve User from HashMap
       |
       v
Calculate BMI and Manage Profile
       |
       v
Display Fitness Information
```

The application keeps user data in memory using a `HashMap`. This means all registered users exist only while the program is running. Once the program exits, the data is cleared.

---

## Getting Started

### Prerequisites

Make sure Java is installed:

```bash
java -version
javac -version
```

### Compile

From the project directory:

```bash
javac FitnessPlanner.java
```

### Run

```bash
java FitnessPlanner
```

---

## Application Menu

When the program starts, it displays:

```text
===== Fitness Planner Menu =====
1. Register
2. Login
3. View Fitness Plan
4. Update Details
5. Logout
6. Exit
```

| Option | Action |
|---|---|
| `1` | Register a new user |
| `2` | Log in with an existing username |
| `3` | View the fitness plan after logging in |
| `4` | Update weight, height, and medical history |
| `5` | Log out from the current session |
| `6` | Exit the application |

---

## Core Classes

### `User`

Stores user profile data and handles BMI calculation.

Key responsibilities:

- Store personal fitness details
- Calculate BMI
- Return BMI category
- Display user information
- Update health details

### `DietPlan`

An interface for diet plan classes.

Implemented by:

- `VegDiet`
- `NonVegDiet`

### `WorkoutPlan`

An interface for workout plan classes.

Implemented by:

- `MuscleGainWorkout`
- `FatLossWorkout`

### `FitnessPlanner`

The main controller class.

Key responsibilities:

- Display the menu
- Register users
- Log users in and out
- Manage the active user session
- Route menu choices to the correct methods

---

## Current Project Status

The current source file is close to runnable, but compilation currently fails because the menu calls:

```java
showFitnessPlan(scanner);
```

That method is not yet defined in `FitnessPlanner.java`. Add this method to connect the existing diet and workout plan classes to menu option `3`.

Expected next implementation:

- Ask the user for a goal, such as muscle gain or fat loss
- Ask for workout intensity
- Ask for diet preference, such as vegetarian or non-vegetarian
- Save those choices to the logged-in user
- Display user details
- Display the selected workout plan
- Display the selected diet plan

---

## Future Improvements

| Improvement | Benefit |
|---|---|
| Add `showFitnessPlan()` | Makes menu option `3` fully functional |
| Add password-based login | Improves user authentication |
| Save data to a file | Keeps users after the program exits |
| Validate input values | Prevents invalid age, height, weight, and menu choices |
| Format BMI output | Makes BMI values easier to read |
| Split classes into separate files | Improves project organization |
| Add more workout categories | Supports more fitness goals |
| Add calorie and macro tracking | Makes diet planning more complete |

---

## Sample User Flow

```text
1. Register a user
2. Login with the registered username
3. View fitness plan
4. Update details if weight or height changes
5. Logout
6. Exit
```

---

## Author

Created as a Java console-based fitness planning project.

