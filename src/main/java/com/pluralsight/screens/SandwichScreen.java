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

    // Options (move to MenuData later)
//    private static final String[] BREADS = {"White", "Wheat", "Rye", "Wrap"};
//    private static final String[] SIZES = {"4", "8", "12"};
    private static final String[] YES_NO = {"Yes", "No"};
//    private static final String[] MEATS = {"Steak", "Ham", "Salami", "Roast Beef", "Chicken", "Bacon"};
//    private static final String[] CHEESES = {"American", "Provolone", "Cheddar", "Swiss"};
//    private static final String[] REGULAR = {"Lettuce", "Peppers", "Onions", "Tomatoes", "Jalapeños",
//            "Cucumbers", "Pickles", "Guacamole", "Mushrooms"};
//    private static final String[] SAUCES = {"Mayo", "Mustard", "Ketchup", "Ranch", "Thousand Island", "Vinaigrette"};
//    private static final String[] SIDES = {"Au Jus", "Sauce"};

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