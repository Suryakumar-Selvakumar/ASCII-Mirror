package asciimirror;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Input the file path:");
        String filePath = sc.nextLine();

        ArrayList<String> lines = new ArrayList<>();

        try (Scanner scanner = new Scanner(new File(filePath))) {
            while (scanner.hasNextLine()) {
                lines.add(scanner.nextLine().stripTrailing());
            }
        } catch (IOException e) {
            System.out.println("File not found!");
        }

        int longestLineLength = AsciiMirror.getLongestLineLength(lines);

        AsciiMirror.updateLinesToLongestLength(lines, longestLineLength);

        AsciiMirror.printAsciiImage(lines);
    }
}