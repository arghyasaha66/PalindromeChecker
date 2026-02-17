PalindromeChecker
Objective

The objective of the Palindrome Checker App is to design a simple Java-based console application that introduces users to basic Java programming concepts while solving a real-world logical problem — checking whether a given input is a palindrome or not.

This project focuses on clarity, structured flow, and beginner-friendly implementation.

Running Procedure

Open the project in any Java-supported IDE (IntelliJ IDEA, Eclipse, or VS Code).

Compile the Java file using the Java compiler.

Run the main() method of the class.

The application starts and displays the welcome screen.

The user proceeds with different use cases of the application.

Flow of the Project

Application starts execution from the main() method.

Welcome screen and application details are displayed.

User is guided to different use cases.

Input is taken from the user.

Logical processing is performed.

Output is displayed based on the logic.

Application terminates.

Topics Covered

Java Class and Object

main() Method

Standard Output (System.out.println)

Control Flow

String Manipulation

Loops

Conditional Statements

User Input Handling

Palindrome Logic

Use Cases
Use Case 1: Application Initialization

Displays application title and metadata.

Confirms successful startup of the application.

Code Reference:

public class uc1 {
public static void main(String[] args){
System.out.println("=======================================");
System.out.println("          Welcome to palindrome checker         ");
System.out.println("=======================================");
System.out.println("Application name : Palindrome Checker App");
System.out.println("Version        :1.0.0");
System.out.println("Author         : Arghya");
System.out.println("=======================================");
System.out.println("Application started Successfully");
}
}

Use Case 2: Palindrome Checking

This use case checks whether a given input (string or number) is a palindrome.

Working of Use Case 2

The user is prompted to enter a value.

The input is stored in a variable.

The input is reversed using a loop or string methods.

The original value is compared with the reversed value.

If both values match, the input is a palindrome.

Otherwise, it is not a palindrome.

The result is displayed to the user.

Conclusion

The Palindrome Checker project demonstrates how basic Java concepts can be combined to build a meaningful console-based application. It helps beginners understand program structure, logical thinking, and real-world problem solving using Java.