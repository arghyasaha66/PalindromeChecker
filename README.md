# Palindrome Checker App
## UC9: Recursive Palindrome Checker

---

## Objective

The objective of the Palindrome Checker App is to design and implement a console-based Java application that validates whether a given string is a palindrome using recursion.

This use case focuses on understanding recursive problem-solving techniques, base conditions, and the role of the call stack while strengthening core programming fundamentals and algorithmic thinking.

---

## Topics Covered

- Recursion
- Base condition in recursive functions
- Call stack concept
- String character comparison
- Problem decomposition using recursion
- Java method implementation
- Algorithm design fundamentals

---

## Flow of Program

1. Define the input string.
2. Call a recursive method with starting and ending indices.
3. Compare characters at the start and end positions.
4. If characters match, make a recursive call moving inward.
5. Continue recursion until the base condition is reached.
6. Base condition stops recursion when indices meet or cross.
7. Display whether the string is a palindrome.

---

## Working of Use Case

In this use case, the palindrome check is performed using recursion. The program compares the first and last characters of the string. If they match, the method calls itself with updated indices that move toward the center of the string.

Each recursive call is stored in the call stack until the base condition is reached. The base condition occurs when the start index becomes greater than or equal to the end index, indicating that all characters have been successfully matched.

If any pair of characters does not match during recursion, the method immediately returns false and terminates further recursive calls. Otherwise, the recursion continues until the palindrome condition is verified.

---

## Running Procedure

### Step 1: Compile the Program


javac UseCase9PalindromeCheckerApp.java


### Step 2: Run the Program


java UseCase9PalindromeCheckerApp


---

## Learning Outcome

After completing this use case, the learner will be able to:

- Understand recursion and its practical applications
- Identify and implement base conditions
- Explain the role of the call stack in recursive execution
- Solve problems by breaking them into smaller subproblems
- Implement palindrome checking using recursive logic
- Improve logical thinking and algorithm design skills