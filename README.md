Palindrome Checker App – UC5
Use Case 5: Stack-Based Palindrome Checker
Objective

The objective of Use Case 5 (UC5) is to validate whether a given string is a palindrome using a Stack data structure.
This use case demonstrates how the Last In First Out (LIFO) principle of a stack can be applied to reverse a string and perform palindrome validation.

Description

In this use case, each character of the input string is pushed onto a stack.
Since a stack follows the LIFO principle, popping characters from the stack retrieves them in reverse order.
These popped characters are compared with the original string characters to determine whether the string is a palindrome.

Flow of Execution

Program execution starts from the main() method.

A string value is assigned to the input variable.

Each character of the string is pushed into the stack.

The program iterates through the original string again.

Characters are popped from the stack and compared.

If a mismatch is found, the string is not a palindrome.

The result is printed on the console.

Program execution ends.

Input

String value: "noon"

Output

Displays whether the given string is a palindrome or not.

Example:

Input : noon
Is Palindrome? : true

Key Concepts Used

Class

Main Method

Static Keyword

Stack

Push Operation

Pop Operation

For-Each Loop

Conditional Statement

Console Output (System.out.println)

Data Structure Used

Stack (java.util.Stack)

Source Code Reference
import java.util.Stack;

public class uc5 {
public static void main(String[] args) {

        String input = "noon";
        Stack<Character> stack = new Stack<>();

        for (char c : input.toCharArray()) {
            stack.push(c);
        }

        boolean isPalindrome = true;

        for (char c : input.toCharArray()) {
            if (c != stack.pop()) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + isPalindrome);
    }
}

Conclusion

Use Case 5 demonstrates how a stack can be effectively used to validate a palindrome by leveraging its LIFO behavior.
This approach clearly maps stack operations to string reversal logic and strengthens understanding of data structures in Java.