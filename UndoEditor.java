import java.util.Stack;
import java.util.Scanner;

public class UndoEditor {

    private Stack<String> textStack;
    private Stack<String> undoStack;

    // Constructor
    public UndoEditor() {
        textStack = new Stack<>();
        undoStack = new Stack<>();
    }

    // Add a word to the editor
    public void addText(String word) {
        textStack.push(word);
    }

    // Remove the last word
    public String undo() {

        if (textStack.isEmpty()) {
            return null;
        }

        String removedWord = textStack.pop();
        undoStack.push(removedWord);

        return removedWord;
    }

    // Display undo history
    public void displayUndoHistory() {

        System.out.println("Undo history:");

        for (String word : undoStack) {
            System.out.print(word + " ");
        }

        System.out.println();
    }

    // Display final sentence
    public void displayFinalSentence() {

        System.out.println("Final sentence:");

        for (String word : textStack) {
            System.out.print(word + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        UndoEditor editor = new UndoEditor();

        while (true) {

            String word = input.nextLine();

            if (word.equals("EXIT")) {
                break;
            }

            if (word.equalsIgnoreCase("UNDO")) {

                String removedWord = editor.undo();

                if (removedWord == null) {
                    System.out.println("Nothing to undo.");
                }

            } else {
                editor.addText(word);
            }
        }

        editor.displayFinalSentence();
        editor.displayUndoHistory();

        input.close();
    }
}
