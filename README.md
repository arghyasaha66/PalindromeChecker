Palindrome Checker App (UC6 – Queue + Stack)
Overview

This console-based Java application checks whether a given string is a palindrome using two data structures: Queue and Stack.

The goal of this use case is to demonstrate the difference between FIFO (First In First Out) and LIFO (Last In First Out) and how both structures can be used together to validate symmetric strings.

Objective

Practice core Java programming concepts

Understand how Queue (FIFO) works

Understand how Stack (LIFO) works

Perform logical comparison using two data structures

Strengthen understanding of palindrome logic

How It Works

A string input is defined in the program.

Each character of the string is:

Enqueued into a Queue (FIFO)

Pushed into a Stack (LIFO)

Characters are removed:

From the front of the Queue

From the top of the Stack

The characters are compared one by one.

If all characters match, the string is a palindrome.

This works because:

Queue returns characters in original order.

Stack returns characters in reverse order.

If both match completely, the string reads the same forward and backward.

Technologies Used

Java

Queue (LinkedList implementation)

Stack

Basic control structures (loops, conditionals)

Project Structure
UseCase6PalindromeCheckerApp.java
README.md
How to Compile and Run
Compile
javac UseCase6PalindromeCheckerApp.java
Run
java UseCase6PalindromeCheckerApp
Sample Output
Input : civic
Is Palindrome? : true
Key Concepts Covered

FIFO vs LIFO behavior

Enqueue and Dequeue operations

Push and Pop operations

Logical comparison using loops

Basic boolean flag handling

Learning Outcome

After completing this use case, you should be comfortable with:

Implementing Queue and Stack in Java

Understanding how different data structures behave

Applying data structures to
solve real logical problems

Author

Developer
Version 6.0