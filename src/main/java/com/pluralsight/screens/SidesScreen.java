package com.pluralsight.screens;

import com.pluralsight.models.Chips;
import com.pluralsight.models.Drink;

import java.util.Scanner;

import static com.pluralsight.util.InputHelper.pickOption;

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
        String size = pickOption(scanner, "Choose a drink size:", DRINK_SIZES);
        String flavor = pickOption(scanner, "Choose a flavor:", DRINK_FLAVORS);
        return new Drink(size, flavor);
    }

    // Asks for chip type, returns the chips
    public Chips addChips() {
        String type = pickOption(scanner, "Choose your chips:", CHIP_TYPES);
        return new Chips(type);
    }


}