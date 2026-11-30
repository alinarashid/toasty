package com.pluralsight.screens;

import com.pluralsight.models.Chips;
import com.pluralsight.models.Drink;
import java.util.Scanner;

// Screens for adding drinks and chips
public class SidesScreen {

    private Scanner scanner;

    // Options (move to MenuData later)
    private static final String[] DRINK_SIZES = {"Small", "Medium", "Large"};
    private static final String[] DRINK_FLAVORS = {"Coke", "Sprite", "Lemonade", "Iced Tea"};
    private static final String[] CHIP_TYPES = {"Plain", "BBQ", "Sour Cream & Onion", "Salt & Vinegar"};

    public SidesScreen(Scanner scanner) {
        this.scanner = scanner;
    }

    // Asks for size and flavor, returns the drink
    public Drink addDrink() {
        String size = pickOption("Choose a drink size:", DRINK_SIZES);
        String flavor = pickOption("Choose a flavor:", DRINK_FLAVORS);
        return new Drink(size, flavor);
    }

    // Asks for chip type, returns the chips
    public Chips addChips() {
        String type = pickOption("Choose your chips:", CHIP_TYPES);
        return new Chips(type);
    }

    // Shows a numbered list and keeps asking until the choice is valid
    private String pickOption(String title, String[] options) {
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
                    return options[choice-1];
                }
            } catch (NumberFormatException e) {
                // not a number, fall through to the error message
            }
            System.out.println("Invalid choice. Try again.");
        }
    }
}