package com.pluralsight.util;

import java.util.Scanner;

// Shared input helpers used by all screens
public class InputHelper {

    // Shows a numbered list and keeps asking until the choice is valid
    public static String pickOption(Scanner scanner, String title, String[] options) {
        while (true) {
            System.out.println("\n" + title);
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ") " + options[i]);
            }
            System.out.print("Choose: ");
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= options.length) {
                    return options[choice - 1];
                }
            } catch (NumberFormatException e) {
                // not a number
            }
            System.out.println("Invalid choice. Try again.");
        }
    }
}