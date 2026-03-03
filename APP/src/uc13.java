
import java.util.*;

public class uc13{

    /* =========================================
       Two Pointer Approach
       ========================================= */
    public static boolean twoPointerPalindrome(String input) {

        int start = 0;
        int end = input.length() - 1;

        while (start < end) {
            if (input.charAt(start) != input.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    /* =========================================
       Stack Approach
       ========================================= */
    public static boolean stackPalindrome(String input) {

        Stack<Character> stack = new Stack<>();

        for (char c : input.toCharArray()) {
            stack.push(c);
        }

        for (char c : input.toCharArray()) {
            if (c != stack.pop()) {
                return false;
            }
        }
        return true;
    }

    /* =========================================
       Deque Approach
       ========================================= */
    public static boolean dequePalindrome(String input) {

        Deque<Character> deque = new ArrayDeque<>();

        for (char c : input.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) {
                return false;
            }
        }
        return true;
    }

    /* =========================================
       Main Method
       ========================================= */
    public static void main(String[] args) {

        String input = "neveroddoreven"; // palindrome test string

        // Two Pointer Timing
        long startTime = System.nanoTime();
        boolean result1 = twoPointerPalindrome(input);
        long endTime = System.nanoTime();
        long time1 = endTime - startTime;

        // Stack Timing
        startTime = System.nanoTime();
        boolean result2 = stackPalindrome(input);
        endTime = System.nanoTime();
        long time2 = endTime - startTime;

        // Deque Timing
        startTime = System.nanoTime();
        boolean result3 = dequePalindrome(input);
        endTime = System.nanoTime();
        long time3 = endTime - startTime;

        // Display Results
        System.out.println("Input : " + input);
        System.out.println("\nResults:");
        System.out.println("Two Pointer -> " + result1 + " | Time: " + time1 + " ns");
        System.out.println("Stack       -> " + result2 + " | Time: " + time2 + " ns");
        System.out.println("Deque       -> " + result3 + " | Time: " + time3 + " ns");
    }
}