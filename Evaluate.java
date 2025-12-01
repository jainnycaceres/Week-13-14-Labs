import java.util.*;

public class Evaluate {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a fully parenthesized expression: ");
        String input = scan.nextLine();

        String[] tokens = input.split("\\s+");

        Stack<String> ops = new Stack<>();
        Stack<Double> vals = new Stack<>();

        for (String token : tokens) {

            if (token.equals("(")) {
                continue;
            }
            else if (token.equals("+") || token.equals("-") ||
                    token.equals("*") || token.equals("/") ||
                    token.equals("sqrt")) {
                ops.push(token);
            }
            else if (token.equals(")")) {
                // Pop operator
                String op = ops.pop();

                // Pop value
                double v = vals.pop();

                if (op.equals("+"))        v = vals.pop() + v;
                else if (op.equals("-"))   v = vals.pop() - v;
                else if (op.equals("*"))   v = vals.pop() * v;
                else if (op.equals("/"))   v = vals.pop() / v;
                else if (op.equals("sqrt")) v = Math.sqrt(v);

                vals.push(v);
            }
            else {
                // number
                vals.push(Double.parseDouble(token));
            }
        }

        System.out.println(vals.pop());
    }
}

