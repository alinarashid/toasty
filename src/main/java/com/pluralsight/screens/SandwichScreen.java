package com.pluralsight.screens;

import com.pluralsight.models.BLT;
import com.pluralsight.models.Philly;
import com.pluralsight.models.Sandwich;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import static com.pluralsight.util.InputHelper.pickOption;
import com.pluralsight.models.Topping;
import com.pluralsight.util.MenuData;
import com.pluralsight.util.SandwichArt;
import com.pluralsight.util.Style;
import com.pluralsight.util.ToastAnimation;

// Walks the customer through building a sandwich
public class SandwichScreen {

    private Scanner scanner;

    // Option
    private static final String[] YES_NO = {"Yes", "No"};
    private static final String[] SANDWICH_TYPES = {"Build your own", "Signature sandwich"};
    private static final String[] SIGNATURES = {"BLT", "Philly Cheese Steak"};
    private static final String[] CUSTOMIZE = {"Add toppings", "Remove a topping", "Done"};

    // Steps shown in the tracker while building a custom sandwich
    private static final String[] STEPS = {"Bread", "Size", "Meat", "Cheese", "Veggies", "Sauce", "Side", "Toast"};

    public SandwichScreen(Scanner scanner) {
        this.scanner = scanner;
    }

    // First question: custom or signature?
    public Sandwich buildSandwich() {
        String type = pickOption(scanner, "What kind of sandwich?", SANDWICH_TYPES);
        if (type.equals("Signature sandwich")) {
            return buildSignature();
        }
        return buildCustom();
    }

    // Start from a preset sandwich, then let the customer change it
    private Sandwich buildSignature() {
        String pick = pickOption(scanner, "Choose a signature sandwich:", SIGNATURES);

        Sandwich sandwich;
        if (pick.equals("BLT")) {
            sandwich = new BLT();
        } else {
            sandwich = new Philly();
        }

        while (true) {
            String action = pickOption(scanner, "Customize your " + pick + "?", CUSTOMIZE,
                    SandwichArt.panel(sandwich), null);

            if (action.equals("Done")) {
                return sandwich;
            } else if (action.equals("Add toppings")) {
                addToppings(sandwich, "Meats", MenuData.MEATS, "meat", true, -1);
                addToppings(sandwich, "Cheeses", MenuData.CHEESES, "cheese", true, -1);
                addToppings(sandwich, "Other toppings", MenuData.REGULAR, "regular", false, -1);
                addToppings(sandwich, "Sauces", MenuData.SAUCES, "sauce", false, -1);
                addToppings(sandwich, "Sides", MenuData.SIDES, "side", false, -1);
            } else {
                removeOneTopping(sandwich);
            }
        }
    }


    // Asks each step in order and returns the finished sandwich
    private Sandwich buildCustom() {
        String bread = pickOption(scanner, "Select your bread:", MenuData.BREADS,
                null, Style.tracker(STEPS, 0));
        int size = Integer.parseInt(pickOption(scanner, "Sandwich size (inches):", MenuData.SIZES,
                null, Style.tracker(STEPS, 1)));

        // Make the sandwich now, so toppings have something to go on
        Sandwich sandwich = new Sandwich(size, bread, false);

        // Toppings: one helper call per group (the number = which step lights up)
        addToppings(sandwich, "Meats", MenuData.MEATS, "meat", true, 2);
        addToppings(sandwich, "Cheeses", MenuData.CHEESES, "cheese", true, 3);
        addToppings(sandwich, "Other toppings", MenuData.REGULAR, "regular", false, 4);
        addToppings(sandwich, "Sauces", MenuData.SAUCES, "sauce", false, 5);
        addToppings(sandwich, "Sides", MenuData.SIDES, "side", false, 6);

        // Toasted last, like the spec
        String toastedText = pickOption(scanner, "Would you like it toasted?", YES_NO,
                SandwichArt.panel(sandwich), Style.tracker(STEPS, 7));
        sandwich.setToasted(toastedText.equals("Yes"));

        if (sandwich.isToasted()) {
            ToastAnimation.play(sandwich);
        }


        return sandwich;
    }

    // Lets the user add as many toppings from one group as they want
    // step = which tracker pill to light up (-1 = no tracker, used by signatures)
    private void addToppings(Sandwich sandwich, String title, String[] options,
                             String category, boolean allowExtra, int step) {
        String tracker = (step >= 0) ? Style.tracker(STEPS, step) : null;

        // Same list + "Done" at the end
        String[] withDone = Arrays.copyOf(options, options.length + 1);
        withDone[options.length] = "Done";

        while (true) {
            String choice = pickOption(scanner, title + " (pick one at a time):", withDone,
                    SandwichArt.panel(sandwich), tracker);

            if (choice.equals("Done")) {
                return;   // leave the method
            }

            boolean extra = false;
            if (allowExtra) {
                String extraText = pickOption(scanner, "Extra " + choice + "?", YES_NO,
                        SandwichArt.panel(sandwich), tracker);
                extra = extraText.equals("Yes");
            }

            sandwich.addTopping(new Topping(choice,category, extra));
            System.out.println("Added " + choice + (extra ? " (extra)" : ""));
        }
    }

    // Shows the sandwich's current toppings and removes the one they pick
    private void removeOneTopping(Sandwich sandwich) {
        List<Topping> current = sandwich.getToppings();

        if (current.isEmpty()) {
            System.out.println("There are no toppings to remove.");
            return;
        }

        // Turn the toppings into a list of names, plus "Done"
        String[] names = new String[current.size() + 1];
        for (int i = 0; i < current.size(); i++) {
            names[i] = current.get(i).getName();
        }
        names[current.size()] = "Done";

        String choice = pickOption(scanner, "Remove which topping?", names,
                SandwichArt.panel(sandwich), null);
        if (!choice.equals("Done")) {
            sandwich.removeTopping(choice);
            System.out.println("Removed " + choice);
        }
    }


}