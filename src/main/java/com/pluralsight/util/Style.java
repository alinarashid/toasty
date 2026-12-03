package com.pluralsight.util;

// All terminal colors and drawing helpers live here
public class Style {

    // Reset back to normal text (always use after a color!)
    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";

    // Text colors (256-color palette, works in IntelliJ and Mac Terminal)
    public static final String ORANGE = "\u001B[38;5;208m";   // headers, logo
    public static final String YELLOW = "\u001B[38;5;221m";   // highlights
    public static final String GREEN = "\u001B[38;5;43m";     // prices, success
    public static final String RED = "\u001B[38;5;203m";      // errors
    public static final String GREY = "\u001B[38;5;245m";     // hints
    public static final String DARK = "\u001B[38;5;234m";     // text on fills
    public static final String BROWN = "\u001B[38;5;94m";     // text on cream
    public static final String LIGHT = "\u001B[38;5;252m";    // text on dark grey
    public static final String CREAM = "\u001B[38;5;223m";    // item names (draft order)
    public static final String GOLD = "\u001B[38;5;214m";     // prices (draft order)
    public static final String TAN = "\u001B[38;5;137m";      // details (sizes, toppings)

    // Background colors (same codes, but 48 instead of 38)
    public static final String BG_ORANGE = "\u001B[48;5;208m";     // card header
    public static final String BG_CREAM = "\u001B[48;5;230m";      // card body
    public static final String BG_YELLOW = "\u001B[48;5;214m";     // number badge
    public static final String BG_GREEN = "\u001B[48;5;35m";       // Done bar
    public static final String BG_DARK_GREEN = "\u001B[48;5;22m";  // badge on Done bar
    public static final String BG_GREY = "\u001B[48;5;237m";       // Exit / Cancel bar
    public static final String BG_DARK = "\u001B[48;5;234m";       // badge on grey bar

    // How wide every menu card is (in visible characters)
    public static final int CARD_WIDTH = 36;

    // Wraps text in a color and resets after
    public static String color(String text, String color) {
        return color + text + RESET;
    }

    // Length of text WITHOUT the invisible color codes
    public static int visibleLength(String text) {
        return text.replaceAll("\u001B\\[[0-9;]*m", "").length();
    }

    // Adds spaces on the right until the VISIBLE text is 'width' wide
    public static String padRight(String text, int width) {
        int missing = width - visibleLength(text);
        return missing > 0 ? text + " ".repeat(missing) : text;
    }

    // ---------- Menu card pieces ----------

    // Orange header bar, e.g. " CHEESES"
    public static String cardHeader(String title) {
        return BG_ORANGE + BOLD + DARK + padRight(" " + title.toUpperCase(), CARD_WIDTH) + RESET;
    }

    // Cream row with a yellow number badge
    public static String cardOption(int number, String label) {
        String badge = BG_YELLOW + DARK + " " + number + " " + BG_CREAM + BROWN;
        return BG_CREAM + BROWN + padRight("" + badge + " " + label, CARD_WIDTH) + RESET;
    }

    // Green row for "Done" / confirm actions
    public static String cardDone(int number, String label) {
        String badge = BG_DARK_GREEN + LIGHT + " " + number + " " + BG_GREEN + DARK;
        return BG_GREEN + DARK + padRight("" + badge + " " + label, CARD_WIDTH) + RESET;
    }

    // Dark grey row for "Exit" / "Cancel" actions
    public static String cardExit(int number, String label) {
        String badge = BG_DARK + LIGHT + " " + number + " " + BG_GREY + LIGHT;
        return BG_GREY + LIGHT + padRight("" + badge + " " + label, CARD_WIDTH) + RESET;
    }

    // Step tracker pills: green = done, orange = now, grey = still to come
    public static String tracker(String[] steps, int current) {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < steps.length; i++) {
            if (i < current) {
                line.append(BG_GREEN).append(DARK);
            } else if (i == current) {
                line.append(BG_ORANGE).append(BOLD).append(DARK);
            } else {
                line.append(BG_GREY).append(LIGHT);
            }
            line.append(" ").append(steps[i]).append(" ").append(RESET).append(" ");
        }
        return line.toString();
    }

    // The "› Choose:" prompt
    public static String prompt() {
        return "\n" + YELLOW + "› " + RESET + "Choose: ";
    }

    // Clears the terminal (works in Mac Terminal; IntelliJ's console ignores it)
    public static void clearScreen() {
        System.out.print("\u001B[H\u001B[2J");
        System.out.flush();
    }
}
