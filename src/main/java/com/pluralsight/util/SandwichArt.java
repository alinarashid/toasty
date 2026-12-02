package com.pluralsight.util;

import com.pluralsight.models.Sandwich;
import com.pluralsight.models.Topping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// Draws any Sandwich as pixel art: bread on top, one strip per topping, bread on bottom.
// Each strip is a pattern of letters: UPPERCASE = main color, lowercase = second color, '.' = empty.
public class SandwichArt {

    // ---------- Patterns (24 pixels wide) ----------
    private static final String[] TOP_BUN = {
            "......BBBBBBBBBBBB......",
            "...BBBbBBBBBBBBbBBBBB...",
            "..BBbBBBBBbBBBBBBBbBBBB.",
            ".BBBBBBBBBBBBBBBBBBBBBB.",
            ".bbbbbbbbbbbbbbbbbbbbbb."
    };
    private static final String[] BOTTOM_BUN = {
            ".bbbbbbbbbbbbbbbbbbbbbb.",
            ".BBBBBBBBBBBBBBBBBBBBBB.",
            "..BBBBBBBBBBBBBBBBBBBB.."
    };
    private static final String[] MEAT = {
            "AaAaAaAaAaAaAaAaAaAaAaAa",
            ".AaaaAaAaaaAaAaaaAaAaaa."
    };
    private static final String[] CHEESE = {
            ".AAAAAAAAAAAAAAAAAAAAAA.",
            ".aaAaAaaaAaaAaaAaaAaAaa."
    };
    private static final String[] LETTUCE = {
            "aAaAAaAaAAaAaAAaAaAAaAaA",
            ".AaaAaAaaAaAaaAaAaaAaAa."
    };
    private static final String[] TOMATOES = {
            ".AAAAaaAAAAaaAAAAaaAAAA."
    };
    private static final String[] VEGGIE = {
            ".AaAaaaAaaAaaAaAaaaAaaA."
    };
    private static final String[] SAUCE = {
            ".aaaaaaaaaaaaaaaaaaaaaa."
    };

    // ---------- Colors: {main, second} from the 256-color palette ----------
    private static final Map<String, int[]> COLORS = Map.ofEntries(
            // meats
            Map.entry("Steak", new int[]{94, 130}),
            Map.entry("Ham", new int[]{211, 218}),
            Map.entry("Salami", new int[]{124, 203}),
            Map.entry("Roast Beef", new int[]{88, 131}),
            Map.entry("Chicken", new int[]{223, 180}),
            Map.entry("Bacon", new int[]{160, 210}),
            // cheeses
            Map.entry("American", new int[]{214, 208}),
            Map.entry("Provolone", new int[]{230, 223}),
            Map.entry("Cheddar", new int[]{208, 166}),
            Map.entry("Swiss", new int[]{229, 186}),
            // veggies
            Map.entry("Lettuce", new int[]{70, 112}),
            Map.entry("Tomatoes", new int[]{196, 203}),
            Map.entry("Peppers", new int[]{34, 196}),
            Map.entry("Onions", new int[]{183, 225}),
            Map.entry("Jalapeños", new int[]{28, 34}),
            Map.entry("Cucumbers", new int[]{71, 151}),
            Map.entry("Pickles", new int[]{106, 142}),
            Map.entry("Guacamole", new int[]{107, 149}),
            Map.entry("Mushrooms", new int[]{180, 137}),
            // sauces
            Map.entry("Mayo", new int[]{230, 230}),
            Map.entry("Mustard", new int[]{220, 220}),
            Map.entry("Ketchup", new int[]{160, 160}),
            Map.entry("Ranch", new int[]{255, 255}),
            Map.entry("Thousand Island", new int[]{216, 216}),
            Map.entry("Vinaigrette", new int[]{143, 143})
    );

    // Bread colors: {main, crust}
    private static final Map<String, int[]> BREAD_COLORS = Map.of(
            "White", new int[]{223, 180},
            "Wheat", new int[]{173, 137},
            "Rye", new int[]{137, 94},
            "Wrap", new int[]{230, 187}
    );

    // Golden-brown bread for toasted sandwiches
    public static final int[] TOASTED = {179, 130};

    // Draws the sandwich using its own bread (toasted if it is toasted)
    public static List<String> draw(Sandwich sandwich) {
        int[] bread = sandwich.isToasted()
                ? TOASTED
                : BREAD_COLORS.getOrDefault(sandwich.getBread(), new int[]{223, 180});
        return draw(sandwich, bread);
    }

    // Draws the sandwich with a specific bread color (the toasting animation uses this)
    public static List<String> draw(Sandwich sandwich, int[] breadColors) {
        List<int[]> rows = new ArrayList<>();

        addStrip(rows, TOP_BUN, breadColors);
        for (Topping t : sandwich.getToppings()) {
            String[] pattern = patternFor(t);
            if (pattern != null) {
                int[] colors = COLORS.getOrDefault(t.getName(), new int[]{250, 245});
                addStrip(rows, pattern, colors);
            }
        }
        addStrip(rows, BOTTOM_BUN, breadColors);

        return PixelArt.render(rows);
    }

    // The right-hand panel: pixel sandwich + list of toppings + price, side by side
    public static List<String> panel(Sandwich sandwich) {
        List<String> art = draw(sandwich);

        List<String> info = new ArrayList<>();
        info.add(Style.color(sandwich.getSize() + "\" " + sandwich.getBread()
                + (sandwich.isToasted() ? ", toasted" : ""), Style.GREY));
        info.add("");
        for (Topping t : sandwich.getToppings()) {
            int[] colors = COLORS.getOrDefault(t.getName(), new int[]{250, 245});
            String square = "\u001B[38;5;" + colors[0] + "m" + "■ " + Style.RESET;
            info.add(square + t.getName() + (t.isExtra() ? Style.color(" (extra)", Style.GREY) : ""));
        }
        info.add("");
        info.add(Style.BG_GREEN + Style.DARK + String.format(" $%.2f ", sandwich.getPrice()) + Style.RESET);

        List<String> panel = new ArrayList<>();
        int rows = Math.max(art.size(), info.size());
        for (int i = 0; i < rows; i++) {
            String left = (i < art.size()) ? art.get(i) : "";
            String right = (i < info.size()) ? info.get(i) : "";
            panel.add(Style.padRight(left, 24) + "   " + right);
        }
        return panel;
    }

    // Picks the strip shape for a topping (sides are not drawn)
    private static String[] patternFor(Topping t) {
        switch (t.getCategory()) {
            case "meat":
                return MEAT;
            case "cheese":
                return CHEESE;
            case "sauce":
                return SAUCE;
            case "regular":
                if (t.getName().equals("Lettuce")) return LETTUCE;
                if (t.getName().equals("Tomatoes")) return TOMATOES;
                return VEGGIE;
            default:
                return null;
        }
    }

    // Turns letters into color numbers and adds the rows
    private static void addStrip(List<int[]> rows, String[] pattern, int[] colors) {
        for (String line : pattern) {
            int[] row = new int[line.length()];
            for (int i = 0; i < line.length(); i++) {
                char ch = line.charAt(i);
                if (ch == '.') {
                    row[i] = PixelArt.EMPTY;
                } else if (Character.isUpperCase(ch)) {
                    row[i] = colors[0];
                } else {
                    row[i] = colors[1];
                }
            }
            rows.add(row);
        }
    }
}
