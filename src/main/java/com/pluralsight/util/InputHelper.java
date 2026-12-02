package com.pluralsight.util;

import java.util.Scanner;

// Shared input helpers used by all screens
public class InputHelper {

    // Shows a numbered menu card and keeps asking until the choice is valid
    public static String pickOption(Scanner scanner, String title, String[] options) {
        while (true) {
            System.out.println();
            System.out.println(Style.cardHeader(title.replace(":", "")));
            for (int i = 0; i < options.length; i++) {
                if (options[i].equals("Done")) {
                    System.out.println(Style.cardDone(i + 1, options[i]));
                } else {
                    System.out.println(Style.cardOption(i + 1, options[i]));
                }
            }
            System.out.print(Style.prompt());
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= options.length) {
                    return options[choice - 1];
                }
            } catch (NumberFormatException e) {
                // not a number
            }
            System.out.println(Style.color("Invalid choice. Try again.", Style.RED));
        }
    }
}
