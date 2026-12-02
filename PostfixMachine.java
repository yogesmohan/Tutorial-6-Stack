import java.util.Stack;
import java.util.Scanner;

public class PostfixMachine {

    public static int evaluatePostfix(String expression) {

        Stack<Integer> stack = new Stack<>();

        // Check whether expression ends with semicolon
        String[] tokens = expression.trim().split("\\s+");

        if (tokens.length == 0 ||
            !tokens[tokens.length - 1].equals(";")) {
            throw new IllegalArgumentException(
                "ERROR: no END OF STRING in the expression"
            );
        }

        // Process each token before semicolon
        for (int i = 0; i < tokens.length - 1; i++) {

            String token = tokens[i];

            // If token is a number
            if (token.matches("\\d{1,3}")) {
                stack.push(Integer.parseInt(token));
            }

            // If token is an operator
            else if (token.equals("+") ||
                     token.equals("-") ||
                     token.equals("*") ||
                     token.equals("/")) {

                if (stack.size() < 2) {
                    throw new IllegalArgumentException(
                        "ERROR: Invalid postfix expression"
                    );
                }

                int operand2 = stack.pop();
                int operand1 = stack.pop();

                int result = 0;

                switch (token) {
                    case "+":
                        result = operand1 + operand2;
                        break;

                    case "-":
                        result = operand1 - operand2;
                        break;

                    case "*":
                        result = operand1 * operand2;
                        break;

                    case "/":
                        if (operand2 == 0) {
                            throw new ArithmeticException(
                                "ERROR: Division by zero"
                            );
                        }
                        result = operand1 / operand2;
                        break;
                }

                stack.push(result);
            }

            else {
                throw new IllegalArgumentException(
                    "ERROR: Invalid token " + token
                );
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException(
                "ERROR: Invalid postfix expression"
            );
        }

        return stack.pop();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter postfix expression: ");
        String expression = input.nextLine();

        try {
            int result = evaluatePostfix(expression);
            System.out.println(result);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

        input.close();
    }
}
