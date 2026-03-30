# SE 1108 - Delivery System Lab

This repository contains my solution for the Lab 6 assignment of the SE 1108 Programming and Problem Solving II course. It is a simple delivery management system implemented in Java using Object-Oriented Programming (OOP) principles.

## Project Overview

The program processes different types of items and decides whether they can be delivered based on specific rules. It also calculates the delivery cost for each valid item based on its type and priority level (LOW, MEDIUM, HIGH).

### Item Types and Rules:
* **PackageItem:** Can only be delivered if the weight is 20 kg or less.
* **DocumentItem:** Can only be delivered if it has 100 pages or less.
* **FragileItem:** Can only be delivered if it is properly packed.
* **FoodItem:** Cannot be delivered if it is expired.

## Structure

* All items implement the `DeliverableItem` interface.
* The `Priority` enum is used to adjust the final delivery costs.
* `Main.java` is the entry point of the application. It creates sample items, checks their validity, and prints a final delivery report including total costs, rejected item count, and priority statistics.

## How to Run

Simply compile and run the `Main.java` file. The console will output the status of each item and display the final summary report.
