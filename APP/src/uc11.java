


class uc11{

    // Public method exposed to users
    public boolean checkPalindrome(String input) {

        if (input == null) {
            return false;
        }

        // Convert string to lowercase for uniform comparison
        String normalized = input.toLowerCase();

        char[] chars = normalized.toCharArray();

        int start = 0;
        int end = chars.length - 1;

        // Two-pointer comparison
        while (start < end) {
            if (chars[start] != chars[end]) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }
}

// Application class
public class UseCase11PalindromeCheckerApp {

    public static void main(String[] args) {

        String input = "Level";

        // Create service object
        PalindromeChecker checker = new PalindromeChecker();

        boolean result = checker.checkPalindrome(input);

        System.out.println("Input : " + input);
        System.out.println("Is Palindrome? : " + result);
    }
}