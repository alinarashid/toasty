package com.pluralsight.screens;

import com.pluralsight.models.Sandwich;

import java.util.Arrays;
import java.util.Scanner;

import static com.pluralsight.util.InputHelper.pickOption;
import com.pluralsight.models.Topping;
import com.pluralsight.util.MenuData;

// Walks the customer through building a sandwich
public class SandwichScreen {

    private Scanner scanner;

    // Option
    private static final String[] YES_NO = {"Yes", "No"};

    public SandwichScreen(Scanner scanner) {
        this.scanner = scanner;
    }

    // Asks each step in order and returns the finished sandwich
    public Sandwich buildSandwich() {
        String bread = pickOption(scanner, "Select your bread:", MenuData.BREADS);
        int size = Integer.parseInt(pickOption(scanner, "Sandwich size (inches):", MenuData.SIZES));


        // Make the sandwich now, so toppings have something to go on
        Sandwich sandwich = new Sandwich(size, bread, false);

        // Toppings: one helper call per group
        addToppings(sandwich, "Meats", MenuData.MEATS, "meat", true);
        addToppings(sandwich, "Cheeses", MenuData.CHEESES, "cheese", true);
        addToppings(sandwich, "Other toppings", MenuData.REGULAR, "regular", false);
        addToppings(sandwich, "Sauces", MenuData.SAUCES, "sauce", false);
        addToppings(sandwich, "Sides", MenuData.SIDES, "side", false);

        // Toasted last, like the spec
        String toastedText = pickOption(scanner, "Would you like it toasted?", YES_NO);
        sandwich.setToasted(toastedText.equals("Yes"));

        return sandwich;
    }

    // Lets the user add as many toppings from one group as they want
    private void addToppings(Sandwich sandwich, String title, String[] options,
                             String category, boolean allowExtra) {

        // Same list + "Done" at the end
        String[] withDone = Arrays.copyOf(options, options.length + 1);
        withDone[options.length] = "Done";

        while (true) {
            String choice = pickOption(scanner, title + " (pick one at a time):",withDone);

            if (choice.equals("Done")) {
                return;   // leave the method
            }

            boolean extra = false;
            if (allowExtra) {
                String extraText = pickOption(scanner, "Extra " + choice + "?", YES_NO);
                extra = extraText.equals("Yes");
            }

            sandwich.addTopping(new Topping(choice,category, extra));
            System.out.println("Added " + choice + (extra ? " (extra)" : ""));
        }
    }

}