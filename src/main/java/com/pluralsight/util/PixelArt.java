package com.pluralsight.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// Turns a small "pixel map" into colored terminal lines.
// Each character is 2 pixels tall: the top pixel is the text color of '▀',
// the bottom pixel is its background color. '.' means transparent.
public class PixelArt {

    public static List<String> render(String[] rows, Map<Character, Integer> palette) {
        List<String> lines = new ArrayList<>();

        for (int r = 0; r < rows.length; r += 2) {
            String top = rows[r];
            String bottom = (r + 1 < rows.length) ? rows[r + 1] : ".".repeat(top.length());
            StringBuilder line = new StringBuilder();

            for (int c = 0; c < top.length(); c++) {
                Integer topColor = palette.get(top.charAt(c));
                Integer bottomColor = palette.get(bottom.charAt(c));

                if (topColor == null && bottomColor == null) {
                    line.append(" ");                                            // both empty
                } else if (bottomColor == null) {
                    line.append(fg(topColor)).append("▀").append(Style.RESET);    // only top
                } else if (topColor == null) {
                    line.append(fg(bottomColor)).append("▄").append(Style.RESET); // only bottom
                } else {
                    line.append(fg(topColor)).append(bg(bottomColor)).append("▀").append(Style.RESET);
                }
            }
            lines.add(line.toString());
        }
        return lines;
    }

    private static String fg(int code) {
        return "\u001B[38;5;" + code + "m";
    }

    private static String bg(int code) {
        return "\u001B[48;5;" + code + "m";
    }
}
