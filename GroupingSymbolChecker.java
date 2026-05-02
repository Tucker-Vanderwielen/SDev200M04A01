import java.io.*;
import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;

/**
 * GroupingSymbolChecker
 * Author: Tucker Vanderwielen
 * Date: 5/1/2026
 * Description: Reads a Java source file and verifies that all grouping symbols
 * ( ), { }, [ ] are correctly paired and do not overlap.
 *
 * Usage:  java GroupingSymbolChecker <filename>
 */
public class GroupingSymbolChecker {

    public static void main(String[] args) {

        // == 1. Validate command-line argument ============================
        if (args.length != 1) {
            System.out.println("Usage: java GroupingSymbolChecker <filename>");
            System.exit(1);
        }

        String filename = args[0];

        // == 2. Read entire file into a String ============================
        StringBuilder source = new StringBuilder();
        try (Scanner fileScanner = new Scanner(new File(filename))) {
            while (fileScanner.hasNextLine()) {
                source.append(fileScanner.nextLine()).append('\n');
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found – " + filename);
            System.exit(1);
        }

        // == 3. Check grouping symbols with a stack =======================
        Deque<Character> stack = new ArrayDeque<>();


        for (int i = 0; i < source.length(); i++) {
            char ch = source.charAt(i);

            // Push opening symbols
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }

            // Check closing symbols
            else if (ch == ')' || ch == '}' || ch == ']') {

                if (stack.isEmpty()) {
                    System.out.printf("Error: '%c' has no matching opener.%n",
                                    ch);
                    System.exit(1);
                }

                char top = stack.pop();
                if (!isMatchingPair(top, ch)) {
                    System.out.printf(
                        "Error: '%c' opened then closed by '%c' – symbols overlap or mismatch.%n",
                         top,  ch);
                    System.exit(1);
                }
            }
        }

        // == 4. Check for unclosed openers ================================
        if (!stack.isEmpty()) {
            char unmatched    = stack.pop();
            System.out.printf(
                "Error: '%c' was never closed.%n",
                unmatched);
            System.exit(1);
        }

        System.out.println("OK – all grouping symbols in \"" + filename + "\" are correctly matched.");
    }


    private static boolean isMatchingPair(char open, char close) {
        return (open == '(' && close == ')')
            || (open == '{' && close == '}')
            || (open == '[' && close == ']');
    }
}