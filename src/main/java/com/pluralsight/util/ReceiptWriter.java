package com.pluralsight.util;

import com.pluralsight.models.Order;
import com.pluralsight.models.OrderItem;
import com.pluralsight.models.Sandwich;
import com.pluralsight.models.Topping;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// Saves each confirmed order to its own receipt file (thermal-printer style)
public class ReceiptWriter {

    private static final String FOLDER = "src/main/resources/receipts/";
    private static final int WIDTH = 40;
    private static final String DASHES = "- ".repeat(WIDTH / 2).trim();

    public static void saveReceipt(Order order) {
        // 1. Order number = date and time (also the file name)
        LocalDateTime now = LocalDateTime.now();
        String orderNumber = now.format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        String fileName = FOLDER + orderNumber + ".txt";

        // 2. Write the receipt
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(buildReceipt(order, orderNumber, now));
            System.out.println(Style.color(" ✔ Receipt saved: " + fileName, Style.GREY));
        } catch (IOException e) {
            System.out.println(Style.color("Could not save receipt: " + e.getMessage(), Style.RED));
        }
    }

    // Builds the full receipt text (no colors, so it works in any text editor)
    public static String buildReceipt(Order order, String orderNumber, LocalDateTime when) {
        StringBuilder r = new StringBuilder();
        String name = order.getCustomerName();

        // Header
        r.append(center(Header.LOGO_TOP)).append("\n");
        r.append(center(Header.LOGO_BOTTOM)).append("\n");
        r.append(center(MenuData.TAGLINE)).append("\n");
        r.append(DASHES).append("\n");
        r.append("Order for   ").append(name).append("\n");
        r.append("Order #     ").append(orderNumber).append("\n");
        r.append("Date        ").append(when.format(DateTimeFormatter.ofPattern("MM/dd/yyyy   hh:mm a"))).append("\n");
        r.append(DASHES).append("\n");

        // Items
        List<OrderItem> items = order.getItems();
        for (int i = 0; i < items.size(); i++) {
            for (String line : itemLines(items.get(i), WIDTH)) {
                r.append(line).append("\n");
            }
            boolean isSandwich = items.get(i) instanceof Sandwich;
            if (isSandwich && i < items.size() - 1) {
                r.append("\n");   // breathing room after a sandwich
            }
        }

        // Totals
        r.append(DASHES).append("\n");
        r.append(leftRight("ITEMS", String.valueOf(items.size()), WIDTH)).append("\n");
        r.append(leftRight("TOTAL", String.format("$%.2f", order.getTotal()), WIDTH)).append("\n");
        r.append(DASHES).append("\n");

        // Footer
        r.append(center(name + ", we'll call you when it's")).append("\n");
        r.append(center("toasty!")).append("\n");
        r.append(center("Ready in about " + order.getEstimatedMinutes() + " minutes")).append("\n");
        r.append(DASHES).append("\n");
        r.append(center("How did we do?  ★ ★ ★ ★ ★")).append("\n");
        r.append(center("Thanks for toasting with us!")).append("\n");
        r.append(DASHES).append("\n");
        return r.toString();
    }

    // Lines for one item: "Name ..... price", then details for sandwiches.
    // Shared by the receipt file AND the checkout screen.
    public static List<String> itemLines(OrderItem item, int width) {
        List<String> lines = new ArrayList<>();
        String name = (item instanceof Sandwich) ? ((Sandwich) item).getName() : item.getDescription();
        lines.add(leftRight(name, String.format("%.2f", item.getPrice()), width));

        if (item instanceof Sandwich) {
            Sandwich s = (Sandwich) item;
            lines.add("  " + s.getSize() + "\" " + s.getBread() + (s.isToasted() ? ", toasted" : ", not toasted"));

            // Premium toppings get their own line, free ones are grouped, sides go last
            List<String> free = new ArrayList<>();
            List<String> sides = new ArrayList<>();
            for (Topping t : s.getToppings()) {
                String category = t.getCategory();
                if (category.equals("meat") || category.equals("cheese")) {
                    lines.add("  + " + t.getName() + (t.isExtra() ? " (extra)" : ""));
                } else if (category.equals("side")) {
                    sides.add(t.getName());
                } else {
                    free.add(t.getName());
                }
            }
            if (!free.isEmpty()) {
                lines.addAll(wrap("  + ", String.join(", ", free), width));
            }
            for (String side : sides) {
                lines.add("  + " + side + " (side)");
            }
        }
        return lines;
    }

    // "TOTAL" on the left, "$26.50" on the right, spaces in between
    public static String leftRight(String left, String right, int width) {
        int spaces = Math.max(1, width - left.length() - right.length());
        return left + " ".repeat(spaces) + right;
    }

    // Centers text in the receipt width
    private static String center(String text) {
        int pad = Math.max(0, (WIDTH - text.length()) / 2);
        return " ".repeat(pad) + text;
    }

    // Breaks a long "Lettuce, Tomatoes, ..." line into several lines that fit
    private static List<String> wrap(String prefix, String text, int width) {
        List<String> lines = new ArrayList<>();
        String indent = " ".repeat(prefix.length());
        String current = prefix;
        for (String word : text.split(" ")) {
            if (current.length() + word.length() + 1 > width && !current.isBlank() && !current.equals(prefix)) {
                lines.add(current.stripTrailing());
                current = indent;
            }
            current += word + " ";
        }
        lines.add(current.stripTrailing());
        return lines;
    }
}
