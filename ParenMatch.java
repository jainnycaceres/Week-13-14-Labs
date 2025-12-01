import java.util.*;

public class ParenMatch {

    public static void main(String[] args) {

        Stack<Character> s = new Stack<>();
        String line;
        Scanner scan = new Scanner(System.in);

        System.out.println("\nParenthesis Matching");
        System.out.print("Enter a parenthesized expression: ");
        line = scan.nextLine();

        boolean error = false;
        int errorIndex = -1;

        // Process characters
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '(') {
                s.push(c);
            }
            else if (c == ')') {
                if (s.isEmpty()) {
                    // Too many RIGHT parentheses
                    error = true;
                    errorIndex = i;
                    System.out.println("Error: Too many RIGHT parentheses.");
                    break;
                }
                s.pop();
            }
        }

        // If no error but stack not empty: too many LEFT parentheses
        if (!error && !s.isEmpty()) {
            error = true;
            errorIndex = line.length();
            System.out.println("Error: Too many LEFT parentheses.");
        }

        if (!error) {
            System.out.println("Parentheses MATCH.");
        }

        // Print part of string up to error
        if (errorIndex != -1) {
            System.out.println("Up to error: " + line.substring(0, errorIndex));
        }
    }
}
