# Berger Table Generator - Desktop Version (Clean)

## Project Description
A Java application for generating sports match schedules using the round-robin system (Berger's table). The project was written with clean code principles (Clean Code) and implements the **MVC (Model-View-Controller)** architecture.

It is worth noting that the web version of the application was created based on this developing desktop project.

## Features
- **Graphical User Interface (GUI):** Uses the Swing library for interactive data entry.
- **Console User Interface (CLI):** Can be run with command-line arguments or in interactive mode.
- **Berger Logic:** A stable algorithm generating rounds for both even and odd numbers of teams.
- **Lombok:** Uses annotations to simplify code (getters, setters, boilerplate).

## Requirements
- **Java JDK 21** or newer.
- **Maven 3.x** for building the project.

## How to Run
1. Compile the project:
   ```bash
   mvn clean install
   ```
2. Run the application (GUI by default):
   ```bash
   mvn exec:java
   ```
3. Run with CLI parameters (number of teams + names):
   ```bash
   mvn exec:java -Dexec.args="4 TeamA TeamB TeamC TeamD"
   ```

## Package Structure
- `pl.polsl.hetnal.model`: Business logic and exceptions.
- `pl.polsl.hetnal.view`: View implementations (GraphicalView, ConsoleView).
- `pl.polsl.hetnal.controller`: Control logic handling.
- `pl.polsl.hetnal.main`: Application entry point.

---
*Author: Jakub Hetnal*
