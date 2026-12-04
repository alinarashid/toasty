package com.pluralsight.screens;

import com.pluralsight.models.Order;
import com.pluralsight.models.OrderItem;
import com.pluralsight.models.Sandwich;
import com.pluralsight.util.MenuData;
import com.pluralsight.util.ReceiptWriter;
import com.pluralsight.util.InputHelper;
import com.pluralsight.util.Style;
import com.pluralsight.util.SoundFx;

import java.util.List;
import java.util.Scanner;

// Shows the order as a solid card, asks for a name, then confirm or cancel
public class CheckoutScreen {

    // How wide the order card is
    private static final int WIDTH = 44;
    // Brown color for detail lines
    private static final String TOPPING_TEXT = "\u001B[38;5;137m";   // softer brown for details

    // The shared Scanner
    private Scanner scanner;

    public CheckoutScreen(Scanner scanner) {
        this.scanner = scanner;
    }

    public void display(Order order) {
        // Fresh screen: It feels like a real kiosk moving to the next page
        Style.clearScreen();
        System.out.println();
        // Small title
        System.out.println(" " + Style.color(MenuData.SHOP_NAME, Style.ORANGE) + Style.color(" · checkout", Style.GREY));
        System.out.println();
        printOrderCard(order);

        // Ask for a name
        String name = askName();
        // Save it in the order
        order.setCustomerName(name);

        while (true) {
            System.out.println();
            System.out.println(Style.cardHeader("Ready, " + name + "?"));
            System.out.println(Style.cardDone(1, "Confirm and pay"));
            System.out.println(Style.cardExit(0, "Cancel order"));
            System.out.print(Style.prompt());
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                System.out.println();
                ReceiptWriter.saveReceipt(order);

                // Happy bell: the order is confirmed
                SoundFx.orderConfirmed();

                System.out.println();
                System.out.println(" " + Style.color("✔ Thanks, " + name + "! We'll call you when it's toasty 🍞", Style.GREEN));
                System.out.println(" " + Style.color("Ready in about " + order.getEstimatedMinutes() + " minutes.", Style.GREY));
                return;
            } else if (choice.equals("0")) {
                System.out.println(Style.color("Order cancelled.", Style.GREY));
                return;
            } else {
                System.out.println(Style.color(InputHelper.oops("1 or 0"), Style.RED));
            }
        }
    }

    // Orange header, cream body with each item, green total bar
    private static void printOrderCard(Order order) {
        List<OrderItem> items = order.getItems();
        String count = items.size() + (items.size() == 1 ? " item " : " items ");

        System.out.println(Style.BG_ORANGE + Style.BOLD + Style.DARK
                + Style.padRight(ReceiptWriter.leftRight(" YOUR ORDER", count, WIDTH), WIDTH) + Style.RESET);

        for (int i = 0; i < items.size(); i++) {
            List<String> lines = ReceiptWriter.itemLines(items.get(i), WIDTH - 2);
            for (int j = 0; j < lines.size(); j++) {
                String color = (j == 0) ? Style.BROWN : TOPPING_TEXT;
                System.out.println(Style.BG_CREAM + color + Style.padRight(" " + lines.get(j), WIDTH) + Style.RESET);
            }
            if (items.get(i) instanceof Sandwich && i < items.size() - 1) {
                System.out.println(Style.BG_CREAM + " ".repeat(WIDTH) + Style.RESET);
            }
        }

        String total = String.format("$%.2f ", order.getTotal());
        System.out.println(Style.BG_GREEN + Style.BOLD + Style.DARK
                + Style.padRight(ReceiptWriter.leftRight(" TOTAL", total, WIDTH), WIDTH) + Style.RESET);
    }

    // Keeps asking until they type a name (up to 20 characters)
    private String askName() {
        while (true) {
            System.out.print("\n" + Style.YELLOW + "› " + Style.RESET + "Name for your order: ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty() && name.length() <= 20) {
                // Capitalize the first letter: "sarah" -> "Sarah"
                return name.substring(0, 1).toUpperCase() + name.substring(1);
            }
            System.out.println(Style.color("Please enter a name (up to 20 characters).", Style.RED));
        }
    }
}
