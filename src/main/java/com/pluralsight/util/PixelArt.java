package com.pluralsight.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// Turns a small "pixel map" into colored terminal lines.
// Each character is 2 pixels tall: the top pixel is the text color of '▀',
// the bottom pixel is its background color. Empty pixels are left blank.
public class PixelArt {

    public static final int EMPTY = -1;

    // Letter grid + color key (used by the mascot)
    public static List<String> render(String[] rows, Map<Character, Integer> palette) {
        List<int[]> colorRows = new ArrayList<>();
        for (String row : rows) {
            int[] colors = new int[row.length()];
            for (int c = 0; c < row.length(); c++) {
                colors[c] = palette.getOrDefault(row.charAt(c), EMPTY);
            }
            colorRows.add(colors);
        }
        return render(colorRows);
    }

    // Grid of color numbers (used by the sandwich); EMPTY = nothing there
    public static List<String> render(List<int[]> rows) {
        List<String> lines = new ArrayList<>();

        for (int r = 0; r < rows.size(); r += 2) {
            int[] top = rows.get(r);
            int[] bottom = (r + 1 < rows.size()) ? rows.get(r + 1) : emptyRow(top.length);
            StringBuilder line = new StringBuilder();

            for (int c = 0; c < top.length; c++) {
                int topColor = top[c];
                int bottomColor = bottom[c];

                if (topColor == EMPTY && bottomColor == EMPTY) {
                    line.append(" ");                                            // both empty
                } else if (bottomColor == EMPTY) {
                    line.append(fg(topColor)).append("▀").append(Style.RESET);    // only top
                } else if (topColor == EMPTY) {
                    line.append(fg(bottomColor)).append("▄").append(Style.RESET); // only bottom
                } else {
                    line.append(fg(topColor)).append(bg(bottomColor)).append("▀").append(Style.RESET);
                }
            }
            lines.add(line.toString());
        }
        return lines;
    }

    private static int[] emptyRow(int width) {
        int[] row = new int[width];
        java.util.Arrays.fill(row, EMPTY);
        return row;
    }

    private static String fg(int code) {
        return "\u001B[38;5;" + code + "m";
    }

    private static String bg(int code) {
        return "\u001B[48;5;" + code + "m";
    }
}
