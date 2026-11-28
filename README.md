# Electricity Bill Calculator Using Java

| | |
|---|---|
| **Student Name** | Rupayan Mitra |
| **Roll Number** | 24bcon0381 |
| **Language** | Java (Core Java) |
| **Type** | Console-based application |

## Project Description

This is a menu-driven console application that calculates an electricity bill from meter readings. The user enters the consumer's name, ID and address along with the previous and current meter readings. The program finds the units consumed, applies a progressive (slab-wise) tariff, adds a fixed charge and prints a formatted bill receipt.

The tariff rates used are **sample academic rates**, not official electricity-board tariffs.

## Features

1. **Meter reading system:** accepts consumer details and readings, then calculates `Units Consumed = Current Reading - Previous Reading`.
2. **Bill calculation:** progressive tariff plus a fixed charge of Rs. 50.
3. **Detailed bill receipt:** neatly aligned output using `printf()`.
4. **Menu system:** Generate Bill / View Tariff / Exit, repeated until the user exits.
5. **Input validation:** negative readings, current reading lower than previous, invalid menu choices and non-numeric input are all handled without crashing.

## Tariff

| Units | Rate per unit |
|---|---|
| First 100 units | Rs. 1.50 |
| Next 100 units | Rs. 2.50 |
| Next 200 units | Rs. 4.00 |
| Above 400 units | Rs. 6.00 |

Fixed charge: Rs. 50 on every bill.

**Example:** 250 units = 100 x 1.50 + 100 x 2.50 + 50 x 4.00 = 150 + 250 + 200 = Rs. 600. Adding the fixed charge gives Rs. 650.

## Java Concepts Used

- Classes and static methods
- Variables and data types (`int`, `double`, `String`)
- `Scanner` class for input
- `if-else` statements
- `switch` statement
- `do-while` loop (menu) and `while` loop (re-asking on invalid input)
- Arithmetic operators
- Basic input validation with `try-catch` for `NumberFormatException`
- Formatted output using `printf()`

## Project Files

| File | Purpose |
|---|---|
| `ElectricityBillCalculator.java` | Complete source code |
| `README.md` | Project description (this file) |
| `Sample_Output.txt` | Example program run |
| `Code_Explanation_and_Viva.md` | Section-by-section explanation and viva Q&A |

## How to Run

### In VS Code

1. Install the **JDK** (version 8 or later) and the **Extension Pack for Java** in VS Code.
2. Open the project folder with **File > Open Folder**.
3. Open `ElectricityBillCalculator.java`.
4. Click the **Run** button above `main`, or press `Ctrl + F5`.
5. Type your inputs in the **Terminal** panel at the bottom.

### From the terminal

```
javac ElectricityBillCalculator.java
java ElectricityBillCalculator
```

## Note on the Rupee Symbol

The program prints `Rs.` instead of the rupee sign because some Windows consoles display the symbol as `?`. If your terminal supports UTF-8, you can replace `Rs.` with the rupee symbol in the source. In that case, compile with `javac -encoding UTF-8 ElectricityBillCalculator.java`.
