import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class program1 {
    public static boolean isValid(String input) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : input.toCharArray()) {
            switch (ch) {
                case '(': 
                case '[':
                case '{':
                    stack.push(ch);
                    break;
                case ')':
                    if (stack.isEmpty() || stack.pop() != '(') return false;
                    break;
                case ']':
                    if (stack.isEmpty() || stack.pop() != '[') return false;
                    break;
                case '}':
                    if (stack.isEmpty() || stack.pop() != '{') return false;
                    break;
                default:
                    return false; // Reject characters other than brackets.
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String input = scanner.hasNextLine() ? scanner.nextLine() : "";
            System.out.println(isValid(input));
        }
    }
}
