package CA_2;

import java.util.Scanner;

/** Validates menu, names, and file names. */
public class InputValidator {

    public static int readMenuChoice(Scanner scanner) {
        return readInt(scanner, 1, 7);
    }

    public static int readInt(Scanner scanner, int min, int max) {
        while (true) {
            if (!scanner.hasNextInt()) {
                System.out.println("Enter a number " + min + "-" + max + ".");
                scanner.nextLine();
                continue;
            }
            int value = scanner.nextInt();
            scanner.nextLine();
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Out of range. Try again.");
        }
    }

    public static String readLine(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public static boolean isValidFileName(String filename) {
        return filename != null && !filename.isEmpty()
                && !filename.contains("..") && !filename.contains("/") && !filename.contains("\\");
    }

    public static boolean isValidPersonName(String name) {
        if (name == null || name.length() < 2) {
            return false;
        }
        for (char c : name.toCharArray()) {
            if (!Character.isLetter(c) && c != ' ' && c != '\'' && c != '-') {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidFullName(String fullName) {
        if (!isValidPersonName(fullName)) {
            return false;
        }
        return fullName.trim().contains(" ");
    }
}
