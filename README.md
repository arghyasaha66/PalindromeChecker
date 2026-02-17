Palindrome Checker App – UC4
Use Case 4: Character Array Based Palindrome Check
Objective

The objective of Use Case 4 (UC4) is to verify whether a given string is a palindrome by converting the string into a character array and comparing characters using the two-pointer technique.

This use case focuses on improving efficiency by avoiding unnecessary string creation.

Description

In this use case, the input string is converted into a char[].
Two pointers are used—one starting from the beginning and the other from the end of the array.
Characters at both positions are compared until the pointers meet.

Flow of Execution

Program execution starts from the main() method.

A string value is assigned to the input variable.

The string is converted into a character array.

Two pointers are initialized: start and end.

Characters at start and end positions are compared.

If a mismatch is found, the string is not a palindrome.

The result is displayed on the console.

Program execution ends.

Input

String value: "radar"

Output

Displays whether the given string is a palindrome or not.

Example:

Input : radar
Is Palindrome? : true

Key Concepts Used

Class

Main Method

Static Keyword

Character Array (char[])

Array Indexing

Two-Pointer Technique

While Loop

Conditional Statement

Console Output (System.out.println)

Data Structure Used

Character Array (char[])

Source Code Reference
public class UseCase4PalindromeCheckerApp {
public static void main(String[] args) {

        String input = "radar";
        char[] chars = input.toCharArray();

        int start = 0;
        int end = chars.length - 1;
        boolean isPalindrome = true;

        while (start < end) {
            if (chars[start] != chars[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + isPalindrome);
    }
}

Conclusion

Use Case 4 demonstrates an efficient palindrome validation approach using a character array and the two-pointer technique.
It reduces extra memory usage and improves performance compared to string reversal methods.