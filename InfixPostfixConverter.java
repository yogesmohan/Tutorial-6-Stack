import java.util.Stack;
import java.util.Scanner;

public class InfixPostfixConverter {

    // Return operator precedence
    public static int precedence(String operator) {
        if (operator.equals("+") || operator.equals("-")) {
            return 1;
        } else if (operator.equals("*") || operator.equals("/")) {
            return 2;
        }
        return 0;
    }

    // Convert infix expression to postfix
    public static String convertToPostfix(String expression) {

        Stack<String> stack = new Stack<>();
        StringBuilder output = new StringBuilder();

        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {

            // If token is an operand
            if (token.matches("\\d+")) {
                output.append(token).append(" ");
            }

            // If opening parenthesis
            else if (token.equals("(")) {
                stack.push(token);
            }

            // If closing parenthesis
            else if (token.equals(")")) {
                while (!stack.isEmpty() &&
                       !stack.peek().equals("(")) {
                    output.append(stack.pop()).append(" ");
                }

                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }

            // If token is an operator
            else {
                while (!stack.isEmpty() &&
                       precedence(stack.peek()) >= precedence(token)) {
                    output.append(stack.pop()).append(" ");
                }

                stack.push(token);
            }
        }

        // Pop remaining operators
        while (!stack.isEmpty()) {
            output.append(stack.pop()).append(" ");
        }

        return output.toString().trim();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter infix expression: ");
        String expression = input.nextLine();

        String result = convertToPostfix(expression);

        System.out.println("Postfix expression: " + result);

        input.close();
    }
}
