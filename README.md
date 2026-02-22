# Drone Control System (JavaBasics_Task_161_V0.1)

## 📖 Description
This project demonstrates the use of **Switch Expressions** with `String` objects. It simulates a drone's command processing unit where incoming text commands are mapped to specific operational statuses. The modern arrow (`->`) syntax is used to ensure code conciseness and safety.

## 📋 Requirements Compliance
- **Task**: Map drone string commands to status messages.
- **Logic**:
    - "start" -> "Launching!"
    - "stop" -> "Stopping!"
    - "pause" -> "Pausing..."
    - Default -> "Unknown command"
- **Mechanism**: Modern `switch` expression with arrow syntax.

## 🚀 Architectural Stack
- Java 14+

## 🏗️ Implementation Details
Using a switch expression instead of a traditional switch statement allows for direct assignment of the result to the `droneStatusMessage` variable. This approach follows **Clean Code** principles by removing redundant `break` statements and reducing the chance of logic errors.

## 📋 Expected result
```text
Drone Status: Pausing...
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

public class Solution {
    public static void main(String[] args) {

        String droneCommand = "pause";

        String droneStatusMessage = switch (droneCommand) {
            case "start" -> "Launching!";
            case "stop" -> "Stopping!";
            case "pause" -> "Pausing...";
            default -> "Unknown command";
        };

        System.out.println("Drone Status: " + droneStatusMessage);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
