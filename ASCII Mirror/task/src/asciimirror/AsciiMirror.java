package asciimirror;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class AsciiMirror {

    public static int getLongestLineLength(ArrayList<String> lines) {
        int maxLength = Integer.MIN_VALUE;

        for (String line : lines) {
            maxLength = Math.max(line.length(), maxLength);
        }

        return maxLength;
    }

    public static void updateLinesToLongestLength(ArrayList<String> lines, int longestLineLength) {
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.length() < longestLineLength) {
                lines.remove(i);
                lines.add(i, line + " ".repeat(longestLineLength - line.length()));
            }
        }
    }

    public static void printAsciiImage(ArrayList<String> lines) {
        for (String line : lines) {
            System.out.println(line + " | " + reverseLine(line));
        }
    }

    public static String reverseLine(String line) {
        StringBuilder reversedString = new StringBuilder();

        for (int i = line.length() - 1; i >= 0; i--) {
            reversedString.append(substituteOpposite(line.charAt(i)));
        }

        return reversedString.toString();
    }

    public static char substituteOpposite(char ch) {
        return switch (ch) {
            case '<' -> '>';
            case '>' -> '<';
            case '[' -> ']';
            case ']' -> '[';
            case '{' -> '}';
            case '}' -> '{';
            case '(' -> ')';
            case ')' -> '(';
            case '/' -> '\\';
            case '\\' -> '/';
            default -> ch;
        };
    }
}
