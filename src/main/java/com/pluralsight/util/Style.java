package com.pluralsight.util;

// All terminal colors and drawing helpers live here
public class Style {

    // Reset back to normal text (always use after a color!)
    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";

    // Brand colors (256-color palette, works in IntelliJ and Mac Terminal)
    public static final String ORANGE = "\u001B[38;5;208m";   // headers, logo
    public static final String YELLOW = "\u001B[38;5;221m";   // option numbers
    public static final String GREEN = "\u001B[38;5;43m";     // prices, success
    public static final String RED = "\u001B[38;5;203m";      // errors
    public static final String GREY = "\u001B[38;5;245m";     // borders, hints

    // Wraps text in a color and resets after
    public static String color(String text, String color) {
        return color + text + RESET;
    }
}
