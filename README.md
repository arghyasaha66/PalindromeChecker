Palindrome Checker App – UC7 (Deque-Based Optimized Palindrome Checker)
 Overview

The Palindrome Checker App is a console-based Java application designed to verify whether a given string is a palindrome using different data structure approaches.

Use Case 7 (UC7) implements an optimized palindrome checking technique using a Deque (Double Ended Queue) to compare characters from both ends efficiently without reversing the string.

 Objective

The goal of this use case is to:

Validate whether a string is a palindrome

Use a Deque for bidirectional comparison

Strengthen understanding of Java collections and data structures

Demonstrate optimized data handling techniques

 Concept Used
Deque (Double Ended Queue)

A Deque allows insertion and deletion of elements from both ends:

Front operations → removeFirst()

Rear operations → removeLast()

This enables direct comparison between the first and last characters.

 Working Principle
Flow of Execution

Insert all characters of the input string into a deque.

Remove one character from the front.

Remove one character from the rear.

Compare both characters.

Repeat until the deque becomes empty or mismatch occurs.

Display palindrome result.

 Data Structure Used

Deque

Implementation: ArrayDeque (Java Collections Framework)

 Project Structure
PalindromeCheckerApp/
│
└── UseCase7PalindromeCheckerApp.java
 Implementation Details

Language: Java

Application Type: Console-Based

Approach: Deque-Based Comparison

Optimization: Avoids string reversal

▶How to Compile and Run
Step 1: Compile
javac UseCase7PalindromeCheckerApp.java
Step 2: Run
java UseCase7PalindromeCheckerApp
 Sample Input
refer
 Sample Output
Input : refer
Is Palindrome? : true
 Key Features

Efficient front-to-back comparison

No extra reversal data structure required

Optimized memory usage

Simple and readable implementation

Demonstrates bidirectional traversal

 Learning Outcomes

After completing this use case, you will understand:

Deque operations in Java

ArrayDeque implementation

Palindrome validation logic

Optimized algorithm design

Java Collections Framework basics

 Author

Developer

 Version

Version 7.0 – UC7 Implementation