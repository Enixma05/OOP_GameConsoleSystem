# 🎮 Game Console OOP Simulation

This project is a Java-based simulation of various video game consoles (PS5, Nintendo Switch OLED, Xbox Series X).  
It was created as a college assignment to demonstrate **Object-Oriented Programming (OOP)** concepts.

---

## 🧩 Overview

The program models different game consoles with unique behaviors, showcasing how inheritance, abstraction, polymorphism, and encapsulation can be applied in Java.

### Implemented OOP Concepts

- **Abstraction** – The `GameConsole` abstract class defines a general blueprint for all consoles.  
- **Inheritance** – Subclasses (`PS5`, `SwitchOLED`, `XboxSeriesX`) extend the base class.  
- **Polymorphism** – Each console overrides the same method (`mainkanGame()`, `connectOnline()`) with different outputs.  
- **Encapsulation** – All attributes are private and accessed through getters and setters.  
- **Interface** – The `OnlineService` interface defines an online connectivity feature implemented by all consoles.

---

## 🧠 Class Structure

OnlineService (interface)

↑

GameConsole (abstract)

↑ ↑ ↑

PS5 SwitchOLED XboxSeriesX

---
