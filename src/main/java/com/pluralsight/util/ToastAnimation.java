package com.pluralsight.util;

import com.pluralsight.models.Sandwich;

// Plays the "toasting" moment: bread goes from pale to golden brown
public class ToastAnimation {

    // Bread colors from pale to golden brown: {main, crust}
    private static final int[][] SHADES = {
            {223, 180}, {222, 180}, {221, 179}, {215, 173}, {179, 137}, {179, 130}
    };

    public static void play(Sandwich sandwich) {
        // true = real Terminal (can redraw), false = IntelliJ console
        boolean realTerminal = System.console() != null;

        for (int i = 0; i < SHADES.length; i++) {
            int percent = (i + 1) * 100 / SHADES.length;

            if (realTerminal) {
                // Full animation: clear and redraw the sandwich in the next shade
                Style.clearScreen();
                System.out.println();
                for (String line : SandwichArt.draw(sandwich, SHADES[i])) {
                    System.out.println("   " + line);
                }
                System.out.println("\n   " + Style.color("Toasting... " + percent + "%", Style.GOLD));
            } else {
                // IntelliJ: a progress bar on ONE line (\r jumps back to the start of the line)
                System.out.print("\r   " + Style.color("Toasting " + "▮".repeat(i + 1) + " " + percent + "%", Style.GOLD));
            }
            pause(350);
        }

        System.out.println();

        // IntelliJ can't redraw, so show the finished golden sandwich once
        if (!realTerminal) {
            System.out.println();
            for (String line : SandwichArt.draw(sandwich, SHADES[SHADES.length - 1])) {
                System.out.println("   " + line);
            }
        }
        System.out.println("   " + Style.color("✔ Toasted to perfection!", Style.GREEN));

        // Ding! The toast is done
        SoundFx.toastDone();

        pause(700);
    }

    // Waits a little (in milliseconds)
    private static void pause(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            // fine to ignore
        }
    }
}