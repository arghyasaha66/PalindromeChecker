# Palindrome Checker App
## UC13: Performance Comparison

---

## Objective

The objective of the Palindrome Checker App is to design and implement a console-based Java application that compares the performance of multiple palindrome checking algorithms.

This use case focuses on analyzing algorithm efficiency by measuring execution time, helping learners understand how different data structures and approaches impact program performance while strengthening core programming and analytical skills.

---

## Topics Covered

- Algorithm performance comparison
- Execution time measurement using `System.nanoTime()`
- Two-pointer palindrome algorithm
- Stack-based palindrome checking
- Deque-based palindrome checking
- Time complexity awareness
- Performance evaluation techniques in Java

---

## Flow of Program

1. Define an input string for palindrome testing.
2. Execute the Two-Pointer palindrome algorithm.
3. Capture execution start and end time using `System.nanoTime()`.
4. Calculate total execution time.
5. Repeat the process for Stack-based palindrome checking.
6. Repeat the process for Deque-based palindrome checking.
7. Display results along with execution times.
8. Compare performance among algorithms.

---

## Working of Use Case

In this use case, multiple palindrome checking algorithms are executed sequentially to evaluate their performance. Each algorithm processes the same input string to ensure fair comparison.

Before executing an algorithm, the program records the start time using `System.nanoTime()`. After execution, the end time is recorded, and the difference between the two values represents the execution duration in nanoseconds.

The following algorithms are compared:

- Two-Pointer Method: Compares characters from both ends directly.
- Stack Method: Pushes characters onto a stack and compares while popping.
- Deque Method: Uses double-ended queue operations to compare front and rear characters.

The program then displays whether each algorithm identified the palindrome correctly along with its execution time, enabling performance analysis.

---

## Running Procedure

### Step 1: Compile the Program


javac UseCase13PalindromeCheckerApp.java


### Step 2: Run the Program


java UseCase13PalindromeCheckerApp


---

## Learning Outcome

After completing this use case, the learner will be able to:

- Measure program execution time using `System.nanoTime()`
- Compare multiple algorithms objectively
- Understand performance differences between data structures
- Analyze algorithm efficiency in practical scenarios
- Apply benchmarking concepts in Java programs
- Improve analytical and optimization skills in software development