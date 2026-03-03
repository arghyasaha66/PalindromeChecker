# Palindrome Checker App
## UC10: Case-Insensitive & Space-Ignored Palindrome Checker

---

## Objective

The objective of the Palindrome Checker App is to design and implement a console-based Java application that validates whether a given string is a palindrome while ignoring differences in letter case and spaces.

This use case focuses on string preprocessing techniques and strengthens understanding of text normalization, regular expressions, and algorithm implementation using basic data structures.

---

## Topics Covered

- String preprocessing
- Case normalization
- Removing spaces using regular expressions
- Two-pointer comparison technique
- Palindrome checking algorithm
- Java String manipulation methods
- Basic array/string data handling

---

## Flow of Program

1. Define the input string.
2. Normalize the string by removing spaces.
3. Convert all characters to lowercase.
4. Initialize two pointers at the beginning and end of the string.
5. Compare characters at both positions.
6. Move pointers toward the center after each successful comparison.
7. If all characters match, declare the string a palindrome.
8. Display the result.

---

## Working of Use Case

In this use case, the program first preprocesses the input string to ensure accurate palindrome checking. All spaces are removed using regular expressions, and the string is converted to lowercase so that character comparisons become case-insensitive.

After normalization, the program compares characters from both ends of the string using a two-pointer approach. One pointer starts from the beginning, and the other starts from the end. If characters match, both pointers move inward.

If any mismatch occurs, the string is not a palindrome. If all comparisons succeed, the string is confirmed as a palindrome. This approach ensures that formatting differences such as spaces and letter casing do not affect the result.

---

## Running Procedure

### Step 1: Compile the Program


javac UseCase10PalindromeCheckerApp.java


### Step 2: Run the Program


java UseCase10PalindromeCheckerApp


---

## Learning Outcome

After completing this use case, the learner will be able to:

- Understand string preprocessing techniques
- Use regular expressions for text manipulation
- Perform case-insensitive comparisons
- Implement palindrome checking ignoring formatting differences
- Apply two-pointer algorithms effectively
- Improve problem-solving skills using Java string operations