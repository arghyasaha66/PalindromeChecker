
import java.util.*;


/* ========================================================
   Strategy Interface
   ======================================================== */
interface PalindromeStrategy {
    boolean checkPalindrome(String input);
}


/* ========================================================
   Stack Strategy Implementation
   ======================================================== */
class StackStrategy implements PalindromeStrategy {

    @Override
    public boolean checkPalindrome(String input) {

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
}


/* ========================================================
   Deque Strategy Implementation
   ======================================================== */
class DequeStrategy implements PalindromeStrategy {

    @Override
    public boolean checkPalindrome(String input) {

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
}


/* ========================================================
   Context Class
   ======================================================== */
class PalindromeContext {

    private PalindromeStrategy strategy;

    // Inject strategy at runtime
    public void setStrategy(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean execute(String input) {
        return strategy.checkPalindrome(input);
    }
}


/* ========================================================
   Application Class
   ======================================================== */
public class uc12{

    public static void main(String[] args) {

        String input = "refer";

        PalindromeContext context = new PalindromeContext();

        // Choose strategy dynamically
        context.setStrategy(new StackStrategy());
        System.out.println("Using Stack Strategy:");
        System.out.println("Is Palindrome? " + context.execute(input));

        context.setStrategy(new DequeStrategy());
        System.out.println("\nUsing Deque Strategy:");
        System.out.println("Is Palindrome? " + context.execute(input));
    }
}