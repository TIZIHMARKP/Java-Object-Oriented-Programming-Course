# Java Object-Oriented Programming Course

## Course Overview

This 5-hour Java OOP course covered fundamental object-oriented programming concepts and their practical implementation through two complete projects: an ATM system and a calculator application.

## Topics Covered

### 1. Classes and Objects

Classes are blueprints for creating objects. Objects are instances of classes that contain data (fields) and behavior (methods). The 'new' keyword creates objects from a class.

### 2. Inheritance and Protected Access

Inheritance allows a class to acquire properties from another class using the 'extends' keyword. The 'protected' access modifier allows members to be accessed within the same package and by subclasses. Method overriding lets subclasses provide specific implementations of parent class methods.

### 3. Encapsulation

Encapsulation bundles data and methods together while hiding internal details. Private variables with public getter and setter methods protect data and allow validation. The 'this' keyword refers to the current object instance.

### 4. Abstract Classes

Abstract classes cannot be instantiated and serve as blueprints. They can contain both abstract methods (no body) and concrete methods (with implementation). Subclasses must implement all abstract methods.

### 5. Interfaces

Interfaces define contracts that implementing classes must follow. All interface methods are abstract by default. Classes use the 'implements' keyword and can implement multiple interfaces. The '@Override' annotation indicates a method is being overridden.

### 6. ATM Project

[Screenshot: ATM Login Screen]

The ATM project simulates a real banking system with user authentication, balance inquiry, withdrawals, and deposits.

Class Structure:
- Account: Handles data storage and banking operations (private variables, getters/setters)
- OptionMenu: Manages menu navigation and user interaction (extends Account)
- ATM: Contains main method (extends OptionMenu)

Key Features:
- HashMap stores valid customer number and PIN pairs
- try-catch blocks handle invalid input
- Switch statements control menu navigation
- Balance validation prevents negative balances

[Screenshot: Account Selection Menu]

Business Logic Methods:
- calcCheckingWithdraw / calcSavingWithdraw: Subtract amounts
- calcCheckingDeposit / calcSavingDeposit: Add amounts

[Screenshot: Withdrawal Screen]

### 7. Calculator Project

[Screenshot: Calculator Input Example]

The calculator project processes mathematical expressions using interfaces and polymorphism.

Components:
- Operate interface: Defines the getResult method contract
- Add, Subtract, Multiply, Divide: Implement the Operate interface
- ReadInput: Handles user input with Scanner
- MainApp: Contains calculation logic using Queues

How It Works:
1. User inputs expression like "4+5*3/2"
2. split() methods separate numbers and operations into arrays
3. LinkedList converts arrays to Queue data structures
4. poll() method retrieves first number as initial result
5. While loop processes remaining numbers with corresponding operations
6. Polymorphism allows the same getResult() call to perform different math operations

[Screenshot: Calculator Result Display]

String Splitting Patterns:
- split("[-+*/]"): Splits on mathematical operators
- split("[0-9]+"): Splits on digit sequences

Queue Operations:
- numbers.poll(): Removes and returns first number
- operations.poll(): Removes and returns first operator

Important Note: This calculator processes expressions left to right, not following mathematical operator precedence (PEMDAS/BODMAS).

## Key OOP Concepts Applied

Encapsulation: Private variables exposed through getters/setters
Inheritance: ATM extends OptionMenu extends Account
Polymorphism: Same method name produces different behaviors
Abstraction: Hidden implementation details behind interfaces
Interfaces: Contract-based programming with Operate interface

## Skills Acquired

Creating classes and objects
Implementing inheritance hierarchies
Writing getter and setter methods
Using abstract classes and interfaces
Building menu-driven applications
Processing user input with validation
Using HashMap and Queue data structures
Handling exceptions with try-catch
Using varargs (Double... numbers) for flexible parameters

## Common Java Keywords Learned

private, public, protected
extends, implements
abstract, interface
this, super, new
try, catch, throws
switch, case, break
continue, do-while
final, static, void
@Override annotation

## Projects Summary

ATM Project: Complete banking system with authentication, multiple account types, and transaction processing.

Calculator Project: Expression evaluator demonstrating interface-based design and polymorphic behavior.

## Conclusion

This course provided practical, hands-on experience with Java OOP concepts through real-world projects. The skills learned are fundamental to professional Java development and serve as a foundation for more advanced topics.