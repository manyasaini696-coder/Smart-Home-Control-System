# 🏠 Smart Home Control System

## 📌 Project Overview

The **Smart Home Control System** is a Java-based console application that allows users to manage and control different household devices such as Lights, Fans, and Air Conditioners (ACs).

The application allows users to turn devices ON/OFF, customize device settings, control multiple devices, and monitor their current operating status.

This project demonstrates the practical implementation of Object-Oriented Programming (OOP) concepts in Java.

## 🎯 Objectives

- Manage different household devices.
- Turn devices ON and OFF.
- Customize device-specific behaviors.
- Control multiple devices simultaneously.
- Monitor the current status of devices.
- Implement important Java OOP concepts.

## ✨ Features

- **Add Devices:** Add Lights, Fans, and ACs with unique device IDs.
- **Individual Device Control:** Turn a selected device ON or OFF.
- **Device Configuration:** 
  - Light – Adjust brightness (0–100%).
  - Fan – Adjust speed (1–5).
  - AC – Adjust temperature (16–30°C).
- **Multiple Device Control:** Turn all registered devices ON or OFF.
- **Device Status Monitoring:** Display device ID, name, operating status, and settings.
- **Input Validation:** Handles invalid numeric inputs and duplicate device IDs.

## 🛠️ Technologies Used

- Programming Language: Java
- Concepts: Object-Oriented Programming
- Collection Framework: ArrayList
- Interface and Abstract Classes
- VS Code
- Git and GitHub

## 🧠 OOP Concepts Implemented

| Concept | Implementation |
|---|---|
| Interface | Controllable |
| Abstraction | SmartDevice abstract class |
| Inheritance | Light, Fan, and AC extend SmartDevice |
| Polymorphism | Method overriding using showStatus() and configure() |
| Collections | ArrayList<SmartDevice> |

### 1. Interface
The `Controllable` interface defines common operations such as `turnOn()`, `turnOff()`, and `showStatus()`.

### 2. Abstraction
The abstract class `SmartDevice` provides common properties and functionality for all smart devices.

### 3. Inheritance
The `Light`, `Fan`, and `AC` classes inherit common features from the `SmartDevice` class.

### 4. Polymorphism
Method overriding allows different devices to implement their own versions of `showStatus()` and `configure()`.

### 5. Collections
`ArrayList<SmartDevice>` stores and manages multiple smart devices in a single collection.

## 📂 Project Structure

```text
Smart-Home-Control-System
