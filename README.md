# Abstract Class and Abstract Methods in Java

This program demonstrates the use of an **abstract class** and **abstract methods** in Java, which are used to achieve abstraction in object-oriented programming.

## What is an Abstract Class?
An abstract class is a class that **cannot be instantiated** and is designed to be inherited by other classes. It may contain both abstract methods (without implementation) and concrete methods (with implementation).

## What is an Abstract Method?
An abstract method is a method that **does not have a body** and must be implemented by the subclass.  
Abstract methods in Java are conceptually similar to **pure virtual functions** in C++.

## Key Points
- An abstract class is declared using the `abstract` keyword
- An abstract class **cannot create objects**
- Abstract methods **must be overridden** in the child class
- A class extending an abstract class must implement all abstract methods
- Abstract classes can have constructors and non-abstract methods

## Program Overview
- An abstract class defines one or more abstract methods
- A child class extends the abstract class
- The child class provides implementations for all abstract methods
- Objects are created using the child class reference

## Why Use Abstract Classes?
- To achieve abstraction
- To enforce method implementation in child classes
- To design flexible and maintainable code
