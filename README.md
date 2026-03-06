# Generator Tabeli Bergera - Wersja Desktop (Clean)

## Opis Projektu
Aplikacja Java służąca do generowania harmonogramu rozgrywek sportowych systemem kołowym (tabela Bergera). Projekt został napisany z dbałością o czystość kodu (Clean Code) i realizuje architekturę **MVC (Model-View-Controller)**.

## Funkcjonalności
- **Interfejs Graficzny (GUI):** Wykorzystuje bibliotekę Swing do interaktywnego wprowadzania danych.
- **Interfejs Konsolowy (CLI):** Możliwość uruchomienia z parametrami linii komend lub w trybie interaktywnym.
- **Logika Bergera:** Stabilny algorytm generujący rundy dla parzystej i nieparzystej liczby drużyn.
- **Lombok:** Wykorzystanie adnotacji w celu uproszczenia kodu (gettery, settery, boilerplate).

## Wymagania
- **Java JDK 21** lub nowsza.
- **Maven 3.x** do budowania projektu.

## Jak uruchomić
1. Skompiluj projekt:
   ```bash
   mvn clean install
   ```
2. Uruchom aplikację (domyślnie GUI):
   ```bash
   mvn exec:java
   ```
3. Uruchom z parametrami CLI (liczba drużyn + nazwy):
   ```bash
   mvn exec:java -Dexec.args="4 DrużynaA DrużynaB DrużynaC DrużynaD"
   ```

## Struktura Pakietów
- `pl.polsl.hetnal.model`: Logika biznesowa i wyjątki.
- `pl.polsl.hetnal.view`: Implementacje widoku (GraphicalView, ConsoleView).
- `pl.polsl.hetnal.controller`: Obsługa logiki sterowania.
- `pl.polsl.hetnal.main`: Punkt wejścia aplikacji.

---
*Autor: Jakub Hetnal*
