Palindrome Checker App – UC2
Use Case 2: Print a Hardcoded Palindrome Result
Objective

The objective of Use Case 2 (UC2) is to check whether a hardcoded string is a palindrome and display the result on the console.
This use case focuses on understanding basic string manipulation and conditional logic in Java.

Description

In this use case, a predefined string is stored in a variable.
The program reverses the string using a loop and compares it with the original string to determine whether it is a palindrome.

Actor

User

Flow of Execution

Program execution starts from the main() method.

A hardcoded string is assigned to a variable.

The string is reversed using a for loop.

The original string is compared with the reversed string.

If both strings are equal, the string is a palindrome.

The result is printed on the console.

Program execution ends.

Input

Hardcoded string: "madam"

Output

Displays whether the given string is a palindrome or not.

Example:

The string "madam" is a palindrome.

Key Concepts Used

Class

Main Method

Static Keyword

String

String Literal

For Loop

Conditional Statement (if-else)

String Comparison (equals())

Console Output (System.out.println)

Source Code Reference
public class uc2 {
public static void main(String[] args) {

        String word = "madam";
        String reversed = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }

        if (word.equals(reversed)) {
            System.out.println("The string \"" + word + "\" is a palindrome.");
        } else {
            System.out.println("The string \"" + word + "\" is not a palindrome.");
        }
    }
}

Conclusion

Use Case 2 demonstrates how a simple Java program can solve a logical problem using loops and conditional statements.
It strengthens understanding of string handling and control flow in Java.