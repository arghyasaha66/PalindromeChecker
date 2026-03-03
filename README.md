# Palindrome Checker App
## UC8: Linked List Based Palindrome Checker

---

## Objective

The objective of the Palindrome Checker App is to design and implement a console-based Java application that determines whether a given string is a palindrome using a Singly Linked List data structure.

This use case strengthens understanding of linked list operations, pointer techniques, and efficient algorithm design while reinforcing core programming fundamentals and data structure concepts.

---

## Topics Covered

- Singly Linked List
- Node creation and traversal
- Fast and Slow Pointer technique
- In-place linked list reversal
- Palindrome checking algorithm
- Java Object-Oriented Programming concepts
- Data Structures implementation

---

## Flow of Program

1. Define the input string.
2. Convert each character of the string into nodes of a singly linked list.
3. Traverse the linked list using fast and slow pointers to find the middle node.
4. Reverse the second half of the linked list.
5. Compare nodes from the first half and the reversed second half.
6. Determine whether all characters match.
7. Display whether the string is a palindrome.

---

## Working of Use Case

In this use case, the input string is first converted into a singly linked list where each node stores a single character. The program then uses the fast and slow pointer technique to efficiently locate the middle of the linked list. The fast pointer moves two nodes at a time while the slow pointer moves one node at a time.

After reaching the middle, the second half of the linked list is reversed in-place without using additional memory. The program compares the nodes of the first half with the nodes of the reversed second half sequentially.

If all corresponding characters match, the string is identified as a palindrome; otherwise, it is not. This method provides an optimized solution using linked list manipulation techniques.

---

## Running Procedure

### Step 1: Compile the Program


javac UseCase8PalindromeCheckerApp.java


### Step 2: Run the Program


java UseCase8PalindromeCheckerApp


---

## Learning Outcome

After completing this use case, the learner will be able to:

- Understand the structure and working of a singly linked list
- Implement node traversal using references
- Apply the fast and slow pointer technique
- Perform in-place reversal of a linked list
- Design an optimized palindrome checking algorithm
- Improve problem-solving skills using data structures in Java