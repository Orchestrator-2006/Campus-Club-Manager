# Campus Club Manager

A simple, console-based Core Java application built for **Task 3** of the **Ascent Labs Java Programming Internship**. It models college club members with different roles and demonstrates core Object-Oriented Programming (OOP) principles.

## Project Overview

Campus Club Manager represents a college club's roster using a base `Member` class and specialized role subclasses (`President`, `Treasurer`, and `Volunteer`). All member objects are stored together in a `Member[]` array and processed uniformly through runtime polymorphism.

## Features

- Stores member details (`name` and `memberId`) securely using encapsulation.
- Supports distinct club roles: **President**, **Treasurer**, and **Volunteer**.
- Displays each member's ID, name, role, and responsibilities in a neatly formatted console output.
- Reports the total number of club members.

## OOP Concepts Demonstrated

- **Classes & Objects**: Blueprints (`Member`, `President`, `Treasurer`, `Volunteer`) instantiated as objects in `Main`.
- **Encapsulation**: `name` and `memberId` are declared `private` in `Member` and accessed via public getter methods (`getName()`, `getMemberId()`).
- **Inheritance**: `President`, `Treasurer`, and `Volunteer` extend `Member` using the `extends` keyword and initialize inherited fields via `super(name, memberId)`.
- **`this` & `super` Keywords**: `this` disambiguates instance variables in `Member`'s constructor; `super` invokes the parent constructor from each subclass.
- **Method Overriding & Runtime Polymorphism**: Each subclass overrides `getRole()` and `getResponsibility()` with `@Override`. Iterating over a `Member[]` array in `Main` resolves the appropriate subclass method at runtime.

## Project Structure

```text
Task 3/
├── Member.java      # Base class with private fields, constructor, getters, and role methods
├── President.java   # Subclass of Member for the club President
├── Treasurer.java   # Subclass of Member for the club Treasurer
├── Volunteer.java   # Subclass of Member for club Volunteers
├── Main.java        # Entry point demonstrating Member[] array and runtime polymorphism
└── README.md        # Project documentation
```

## Compilation and Execution

Open a terminal in the `Task 3` directory and run:

```bash
javac Member.java President.java Treasurer.java Volunteer.java Main.java
java Main
```

## Sample Output

```text
============================================================
                  CAMPUS CLUB MANAGER
============================================================
Member ID      : 101
Name           : Aarav Sharma
Role           : President
Responsibility : Lead the club, manage activities and organize events.
------------------------------------------------------------
Member ID      : 102
Name           : Priya Verma
Role           : Treasurer
Responsibility : Manage club finances, budgets and expenses.
------------------------------------------------------------
Member ID      : 103
Name           : Rohan Mehta
Role           : Volunteer
Responsibility : Assist in events and support club activities.
------------------------------------------------------------
Member ID      : 104
Name           : Sneha Nair
Role           : Volunteer
Responsibility : Assist in events and support club activities.
------------------------------------------------------------
Total Members  : 4
============================================================
```
