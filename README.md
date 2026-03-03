# Palindrome Checker App
## UC11: Object-Oriented Palindrome Service

---

## Objective

The objective of the Palindrome Checker App is to design and implement a console-based Java application that validates whether a given string is a palindrome using an object-oriented approach.

This use case focuses on applying Object-Oriented Programming (OOP) principles by encapsulating palindrome logic inside a dedicated service class, thereby improving code organization, maintainability, and reusability.

---

## Topics Covered

- Object-Oriented Programming (OOP)
- Encapsulation
- Single Responsibility Principle
- Class and Object creation
- Method abstraction
- String processing
- Two-pointer comparison algorithm

---

## Flow of Program

1. Create a separate `PalindromeChecker` class.
2. Encapsulate palindrome logic inside the class.
3. Expose a public method `checkPalindrome()` to perform validation.
4. Accept or define an input string in the main application.
5. Create an object of the `PalindromeChecker` class.
6. Call the `checkPalindrome()` method using the object.
7. Display whether the string is a palindrome.

---

## Working of Use Case

In this use case, palindrome checking functionality is separated into a dedicated service class called `PalindromeChecker`. This class is responsible only for validating whether a string is a palindrome, following the Single Responsibility Principle.

The main application creates an instance of the service class and invokes the `checkPalindrome()` method. Internally, the method converts the string into a uniform format and compares characters from both ends using a two-pointer technique.

Encapsulation ensures that the internal implementation details remain hidden while providing a simple public interface for palindrome validation. This improves modularity and promotes reusable and maintainable code design.

---

## Running Procedure

### Step 1: Compile the Program


javac UseCase11PalindromeCheckerApp.java


### Step 2: Run the Program


java UseCase11PalindromeCheckerApp


---

## Learning Outcome

After completing this use case, the learner will be able to:

- Understand encapsulation in object-oriented programming
- Apply the Single Responsibility Principle in program design
- Create and use service classes effectively
- Separate business logic from application logic
- Implement palindrome checking using reusable components
- Improve software design using OOP concepts