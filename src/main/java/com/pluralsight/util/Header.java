package com.pluralsight.util;

import java.util.List;
import java.util.Map;
import java.util.Random;

// The Toasty welcome header: pixel mascot + block logo + tagline + random tip
public class Header {

    // Pixel toast mascot ('.' = empty)
    private static final String[] MASCOT = {
            "..dddddddd..",
            ".dBBBBBBBBd.",
            "dBbbBBBBbbBd",
            "dBBBBBBBBBBd",
            "dBBkBBBBkBBd",
            "dBBBBBBBBBBd",
            "dBpBBkkBBpBd",
            "dBBBBBBBBBBd",
            ".dddddddddd."
    };

    private static final Map<Character, Integer> MASCOT_COLORS = Map.of(
            'd', 130,   // crust
            'B', 179,   // bread
            'b', 222,   // shine
            'k', 52,    // face
            'p', 211    // blush
    );

    // Two-tone block logo: orange top, golden bottom
    private static final String LOGO_TOP = "▀█▀ █▀█ ▄▀█ █▀ ▀█▀ █▄█";
    private static final String LOGO_BOTTOM = " █  █▄█ █▀█ ▄█  █   █ ";

    private static final String[] TIPS = {
            "try a signature sandwich for a quick order",
            "extra meat or cheese? we'll ask after each pick",
            "toasted sandwiches get the golden treatment",
            "you can add drinks and chips without a sandwich",
            "changed your mind? remove toppings from signatures"
    };

    private static final Random random = new Random();

    // Prints the whole header
    public static void printWelcome() {
        List<String> mascot = PixelArt.render(MASCOT, MASCOT_COLORS);

        String[] right = {
                Style.color(LOGO_TOP, Style.ORANGE),
                Style.color(LOGO_BOTTOM, Style.YELLOW),
                "",
                Style.color(MenuData.TAGLINE, Style.LIGHT),
                Style.color("✻ sandwich kiosk · ", Style.GREY) + Style.color("kitchen is open", Style.GREEN)
        };

        System.out.println();
        for (int i = 0; i < Math.max(mascot.size(), right.length); i++) {
            String left = i < mascot.size() ? mascot.get(i) : "";
            String text = i < right.length ? right[i] : "";
            System.out.println(" " + Style.padRight(left, 12) + "   " + text);
        }

        String tip = TIPS[random.nextInt(TIPS.length)];
        System.out.println();
        System.out.println(" " + Style.color("tip", Style.YELLOW) + Style.color(" · " + tip, Style.GREY));
    }
}
