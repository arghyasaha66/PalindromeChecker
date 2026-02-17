Palindrome Checker App – UC3
Use Case 3: Palindrome Check Using String Reverse
Objective

The objective of Use Case 3 (UC3) is to determine whether a given string is a palindrome by reversing the string and comparing it with the original string.

Description

In this use case, a string is stored in a variable and reversed using a for loop.
The reversed string is then compared with the original string using the equals() method to verify whether the string is a palindrome.

Flow of Execution

Program execution starts from the main() method.

A string value is assigned to the input variable.

The string is iterated in reverse order using a loop.

A reversed string is constructed character by character.

The original string is compared with the reversed string.

The result is displayed on the console.

Program execution ends.

Input

String value: "level"

Output

Displays whether the given string is a palindrome or not.

Example:

The string "level" is a palindrome.

Key Concepts Used

Class

Main Method

Static Keyword

String

String Immutability

String Concatenation (+)

For Loop

Conditional Statement (if-else)

String Comparison (equals())

Console Output (System.out.println)

Data Structure Used

String

Source Code Reference
public class uc3 {
public static void main(String[] args) {
String input = "level";
String reversed = "";

        for (int i = input.length() - 1; i >= 0; i--) {
            reversed = reversed + input.charAt(i);
        }

        if (input.equals(reversed)) {
            System.out.println("The string \"" + input + "\" is a palindrome.");
        } else {
            System.out.println("The string \"" + input + "\" is not a palindrome.");
        }
    }
}

Conclusion

Use Case 3 demonstrates a transformation-based approach to palindrome checking by reversing a string and comparing it with the original value.
It reinforces concepts such as loops, string manipulation, and conditional logic in Java.