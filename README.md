# Palindrome Checker App
## UC12: Strategy Pattern for Palindrome Algorithms (Advanced)

---

## Objective

The objective of the Palindrome Checker App is to design and implement a console-based Java application that validates whether a given string is a palindrome using dynamically selectable algorithms.

This use case demonstrates advanced Object-Oriented Programming concepts by applying the Strategy Design Pattern, allowing different palindrome checking algorithms to be chosen at runtime while promoting flexibility, scalability, and clean code design.

---

## Topics Covered

- Interface design in Java
- Polymorphism
- Strategy Design Pattern
- Runtime behavior selection
- Encapsulation and abstraction
- Stack data structure
- Deque data structure
- Modular software design

---

## Flow of Program

1. Define a `PalindromeStrategy` interface with a common method for palindrome checking.
2. Implement multiple strategies such as `StackStrategy` and `DequeStrategy`.
3. Create a context class to hold and execute the selected strategy.
4. Inject the desired strategy dynamically at runtime.
5. Pass the input string to the selected strategy.
6. Execute the palindrome checking algorithm.
7. Display the result based on the chosen strategy.

---

## Working of Use Case

In this use case, palindrome checking logic is separated into multiple algorithm implementations using the Strategy Design Pattern. A common interface named `PalindromeStrategy` defines the method `checkPalindrome()`.

Different classes implement this interface using different data structures:
- `StackStrategy` uses a stack to reverse and compare characters.
- `DequeStrategy` compares characters from both ends using a deque.

A context class manages which strategy is currently active. The main application dynamically injects the desired strategy at runtime, demonstrating polymorphism and flexible behavior selection.

This design allows new palindrome algorithms to be added easily without modifying existing code, making the system extensible and maintainable.

---

## Running Procedure

### Step 1: Compile the Program


javac UseCase12PalindromeCheckerApp.java


### Step 2: Run the Program


java UseCase12PalindromeCheckerApp


---

## Learning Outcome

After completing this use case, the learner will be able to:

- Understand and implement the Strategy Design Pattern
- Use interfaces to define common behavior
- Apply polymorphism for dynamic method execution
- Design flexible and extensible applications
- Compare multiple algorithms using interchangeable strategies
- Strengthen advanced object-oriented programming concepts