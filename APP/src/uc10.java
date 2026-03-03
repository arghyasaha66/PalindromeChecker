

public class uc10{

    // Method to check palindrome
    public static boolean isPalindrome(String input) {

        // Normalize string:
        // remove spaces and convert to lowercase
        String normalized = input.replaceAll("\\s+", "").toLowerCase();

        int start = 0;
        int end = normalized.length() - 1;

        // Compare characters
        while (start < end) {
            if (normalized.charAt(start) != normalized.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }

    // Main method
    public static void main(String[] args) {

        String input = "Never Odd Or Even";

        boolean result = isPalindrome(input);

        System.out.println("Input : " + input);
        System.out.println("Normalized : " +
                input.replaceAll("\\s+", "").toLowerCase());
        System.out.println("Is Palindrome? : " + result);
    }
}