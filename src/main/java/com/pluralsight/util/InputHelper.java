package com.pluralsight.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Shared input helpers used by all screens
public class InputHelper {

    // Simple version: just the menu card
    public static String pickOption(Scanner scanner, String title, String[] options) {
        return pickOption(scanner, title, options, null, null);
    }

    // Full version: optional step tracker on top, and an optional panel to the RIGHT of the card
    // (the sandwich builder uses this to show the pixel sandwich next to the menu)
    public static String pickOption(Scanner scanner, String title, String[] options,
                                    List<String> sidePanel, String tracker) {
        String error = null;

        while (true) {
            // Redraw the whole screen each time when there's a side panel
            if (sidePanel != null) {
                Style.clearScreen();
            }
            System.out.println();
            if (tracker != null) {
                System.out.println(" " + tracker);
                System.out.println();
            }

            // Build the card as a list of lines
            List<String> card = new ArrayList<>();
            card.add(Style.cardHeader(title.replace(":", "")));
            for (int i = 0; i < options.length; i++) {
                if (options[i].equals("Done")) {
                    card.add(Style.cardDone(i + 1, options[i]));
                } else {
                    card.add(Style.cardOption(i + 1, options[i]));
                }
            }

            // Print the card and the side panel next to each other, line by line
            int panelSize = (sidePanel == null) ? 0 : sidePanel.size();
            int rows = Math.max(card.size(), panelSize);
            for (int i = 0; i < rows; i++) {
                String left = (i < card.size()) ? card.get(i) : "";
                String right = (i < panelSize) ? sidePanel.get(i) : "";
                if (sidePanel == null) {
                    System.out.println(left);
                } else {
                    System.out.println(Style.padRight(left, Style.CARD_WIDTH) + "    " + right);
                }
            }

            if (error != null) {
                System.out.println("\n" + Style.color(error, Style.RED));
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
            error = "Invalid choice. Try again.";
            if (sidePanel == null) {
                System.out.println(Style.color(error, Style.RED));
                error = null;
            }
        }
    }
}
