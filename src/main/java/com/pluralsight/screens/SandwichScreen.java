package com.pluralsight.screens;

// Models: the sandwich types and their toppings
import com.pluralsight.models.BLT;
import com.pluralsight.models.Philly;
import com.pluralsight.models.Sandwich;
import com.pluralsight.models.Topping;

// Helpers: menu lists, pixel sandwich, colors + step tracker, toasting animation
import com.pluralsight.util.MenuData;
import com.pluralsight.util.SandwichArt;
import com.pluralsight.util.Style;
import com.pluralsight.util.ToastAnimation;
import com.pluralsight.util.SoundFx;

// Java tools: Arrays (copy a list), List, Scanner (keyboard input)
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

// Static import: lets us write pickOption(...) instead of InputHelper.pickOption(...)
import static com.pluralsight.util.InputHelper.pickOption;

// Walks the customer through building a sandwich (custom or signature)
public class SandwichScreen {

    // The shared Scanner from Main
    private Scanner scanner;

    // Menu choices used on this screen (static final = one shared copy that never changes)
    private static final String[] YES_NO = {"Yes", "No"};
    private static final String[] SANDWICH_TYPES = {"Build your own", "Signature sandwich"};
    private static final String[] SIGNATURES = {"BLT", "Philly Cheese Steak"};
    private static final String[] CUSTOMIZE = {"Add toppings", "Remove a topping", "Done"};

    // Steps shown in the tracker while building a custom sandwich
    private static final String[] STEPS = {"Bread", "Size", "Meat", "Cheese", "Veggies", "Sauce", "Side", "Toast"};

    // Saves the shared Scanner that OrderScreen passes in
    public SandwichScreen(Scanner scanner) {
        this.scanner = scanner;
    }

    // The front door (the only public method): custom or signature?
    // Then hands off to the right private method and returns the finished sandwich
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

        // Declared as Sandwich, but holds a BLT or Philly (they extend Sandwich)
        Sandwich sandwich;
        if (pick.equals("BLT")) {
            sandwich = new BLT();
        } else {
            sandwich = new Philly();
        }

        // Keep asking until they pick Done; the sandwich picture updates on the side
        while (true) {
            String action = pickOption(scanner, "Customize your " + pick + "?", CUSTOMIZE,
                    SandwichArt.panel(sandwich), null);

            if (action.equals("Done")) {
                return sandwich;
            } else if (action.equals("Add toppings")) {
                // Same topping steps as custom, but -1 = no step tracker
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

    // Asks each step in order (bread, size, toppings, toast) and returns the finished sandwich
    private Sandwich buildCustom() {
        // Bread and size first; the tracker shows which step they are on
        String bread = pickOption(scanner, "Select your bread:", MenuData.BREADS,
                null, Style.tracker(STEPS, 0));
        // Sizes are stored as text ("4", "8", "12"), so turn the pick into a number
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

        // Play the toasting animation only for toasted sandwiches
        if (sandwich.isToasted()) {
            ToastAnimation.play(sandwich);
        }

        return sandwich;
    }

    // Lets the customer add as many toppings from one group as they want.
    // One method for all groups: the parameters say which list, category, and step.
    // step = which tracker pill to light up (-1 = no tracker, used by signatures)
    private void addToppings(Sandwich sandwich, String title, String[] options,
                             String category, boolean allowExtra, int step) {
        // Ternary: build the tracker only if there is a step to show
        String tracker = (step >= 0) ? Style.tracker(STEPS, step) : null;

        // Same list + "Done" at the end
        String[] withDone = Arrays.copyOf(options, options.length + 1);
        withDone[options.length] = "Done";

        // One topping per loop, until they pick Done
        while (true) {
            String choice = pickOption(scanner, title + " (pick one at a time):", withDone,
                    SandwichArt.panel(sandwich), tracker);

            // Done: leave the method (return with no value, since it is void)
            if (choice.equals("Done")) {
                return;
            }

            // Only meat and cheese can be extra (allowExtra = true for those)
            boolean extra = false;
            if (allowExtra) {
                String extraText = pickOption(scanner, "Extra " + choice + "?", YES_NO,
                        SandwichArt.panel(sandwich), tracker);
                extra = extraText.equals("Yes");
            }

            // Add the topping, then confirm it (ternary adds "(extra)" when needed)
            sandwich.addTopping(new Topping(choice,category, extra));

            // Sizzle for meat, pop for everything else
            SoundFx.toppingAdded(category);

            System.out.println("Added " + choice + (extra ? " (extra)" : ""));
        }
    }

    // Shows the sandwich's current toppings and removes the one they pick
    private void removeOneTopping(Sandwich sandwich) {
        List<Topping> current = sandwich.getToppings();

        // Nothing to remove: say so and stop here (early return)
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

        // Remove the one they picked (unless they picked Done)
        String choice = pickOption(scanner, "Remove which topping?", names,
                SandwichArt.panel(sandwich), null);
        if (!choice.equals("Done")) {
            sandwich.removeTopping(choice);
            System.out.println("Removed " + choice);
        }
    }
}