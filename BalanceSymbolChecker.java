import java.util.Stack;
import java.util.Scanner;

public class BalanceSymbolChecker {

    public static boolean isBalanced(String expression) {

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {

            char ch = expression.charAt(i);

            if (ch == '(' || ch == '[') {
                stack.push(ch);
            }

            else if (ch == ')' || ch == ']') {

                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter expression: ");
        String expression = input.nextLine();

        if (!expression.trim().endsWith(";")) {
            System.out.println(
                "ERROR: no END OF STRING in the expression"
            );
        }

        else {
            // Remove the ending semicolon
            expression = expression.trim();
            expression = expression.substring(
                0, expression.length() - 1
            );

            if (isBalanced(expression)) {
                System.out.println("Balance");
            } else {
                System.out.println("Unbalance");
            }
        }

        input.close();
    }
}
