package com.pluralsight.screens;

import com.pluralsight.models.Sandwich;
import java.util.Scanner;

import static com.pluralsight.util.InputHelper.pickOption;

// Walks the customer through building a sandwich
public class SandwichScreen {

    private Scanner scanner;

    // Options (move to MenuData later)
    private static final String[] BREADS = {"White", "Wheat", "Rye", "Wrap"};
    private static final String[] SIZES = {"4", "8", "12"};
    private static final String[] YES_NO = {"Yes", "No"};

    public SandwichScreen(Scanner scanner) {
        this.scanner = scanner;
    }

    // Asks each step in order and returns the finished sandwich
    public Sandwich buildSandwich() {
        String bread = pickOption(scanner, "Select your bread:", BREADS);

        String sizeText = pickOption(scanner, "Sandwich size (inches):", SIZES);
        int size = Integer.parseInt(sizeText);

        // Toppings go here (Part 2)

        String toastedText = pickOption(scanner, "Would you like it toasted?", YES_NO);
        boolean toasted = toastedText.equals("Yes");

        return new Sandwich(size, bread, toasted);
    }
}