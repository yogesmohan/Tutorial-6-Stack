import java.util.Stack;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BalanceHTMLTags {

    public static boolean isBalanced(String html) {

        Stack<String> stack = new Stack<>();

        Pattern pattern = Pattern.compile(
            "<(/?)(p|b|i|u)>"
        );

        Matcher matcher = pattern.matcher(html);

        while (matcher.find()) {

            String slash = matcher.group(1);
            String tag = matcher.group(2);

            // Opening tag
            if (slash.isEmpty()) {
                stack.push(tag);
            }

            // Closing tag
            else {

                if (stack.isEmpty()) {
                    return false;
                }

                String top = stack.pop();

                if (!top.equals(tag)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter HTML text: ");
        String html = input.nextLine();

        if (isBalanced(html)) {
            System.out.println("Balance");
        } else {
            System.out.println("Not balance");
        }

        input.close();
    }
}
