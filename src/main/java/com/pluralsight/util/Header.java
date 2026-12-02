package com.pluralsight.util;

import java.time.LocalTime;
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
    public static final String LOGO_TOP = "▀█▀ █▀█ ▄▀█ █▀ ▀█▀ █▄█";
    public static final String LOGO_BOTTOM = " █  █▄█ █▀█ ▄█  █   █ ";

    private static final String[] TIPS = {
            "Try a signature sandwich for a quick order",
            "Extra meat or cheese? We'll ask after each pick",
            "Toasted sandwiches get the golden treatment",
            "You can add drinks and chips without a sandwich",
            "Changed your mind? Remove toppings from signatures"
    };

    private static final Random random = new Random();

    // Prints the whole header
    public static void printWelcome() {
        List<String> mascot = PixelArt.render(MASCOT, MASCOT_COLORS);

        String[] right = {
                Style.color(LOGO_TOP, Style.ORANGE),
                Style.color(LOGO_BOTTOM, Style.YELLOW),
                Style.color(greeting() + "! What are we toasting today?", Style.CREAM),
                Style.color(MenuData.TAGLINE, Style.LIGHT),
                Style.color("✻ Sandwich kiosk · ", Style.GREY) + Style.color("Kitchen is open", Style.GREEN)
        };

        System.out.println();
        for (int i = 0; i < Math.max(mascot.size(), right.length); i++) {
            String left = i < mascot.size() ? mascot.get(i) : "";
            String text = i < right.length ? right[i] : "";
            System.out.println(" " + Style.padRight(left, 12) + "   " + text);
        }

        String tip = TIPS[random.nextInt(TIPS.length)];
        System.out.println();
        System.out.println(" " + Style.color("Tip", Style.YELLOW) + Style.color(" · " + tip, Style.GREY));
    }

    // Goodbye screen: the mascot + a warm send-off
    public static void printGoodbye() {
        List<String> mascot = PixelArt.render(MASCOT, MASCOT_COLORS);

        String[] right = {
                "",
                Style.color("Thanks for visiting " + MenuData.SHOP_NAME + "!", Style.ORANGE),
                Style.color("Stay golden ✨ See you soon.", Style.CREAM),
                "",
                ""
        };

        System.out.println();
        for (int i = 0; i < mascot.size(); i++) {
            System.out.println(" " + Style.padRight(mascot.get(i), 12) + "   " + right[i]);
        }
        System.out.println();
    }

    // "Good morning" / "Good afternoon" / "Good evening" based on the clock
    private static String greeting() {
        int hour = LocalTime.now().getHour();   // 0 to 23
        if (hour < 12) {
            return "Good morning";
        } else if (hour < 17) {
            return "Good afternoon";
        } else {
            return "Good evening";
        }
    }
}
