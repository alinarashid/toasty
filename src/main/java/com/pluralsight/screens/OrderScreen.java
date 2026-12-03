package com.pluralsight.screens;

// Models: Order (the data) and OrderItem (anything you can add to it)
import com.pluralsight.models.Order;
import com.pluralsight.models.OrderItem;

// Helpers: ReceiptWriter (item lines), InputHelper (friendly errors), Style (colors + cards)
import com.pluralsight.util.ReceiptWriter;
import com.pluralsight.util.InputHelper;
import com.pluralsight.util.Style;

import java.util.List;
import java.util.Scanner;

// The ordering screen: add items, check out, or cancel
public class OrderScreen {

    // Has-a: the shared Scanner, one order, and the 3 screens it opens
    // (the hollow diamonds in the class diagram)
    private Scanner scanner;
    private Order order;
    private SidesScreen sidesScreen;
    private CheckoutScreen checkoutScreen;
    private SandwichScreen sandwichScreen;

    // Sets up a brand-new empty order and the screens it needs
    public OrderScreen(Scanner scanner) {
        this.scanner = scanner;
        // New screen = new empty order
        this.order = new Order();

        // Every screen gets the same shared Scanner
        this.sidesScreen = new SidesScreen(scanner);
        this.checkoutScreen = new CheckoutScreen(scanner);
        this.sandwichScreen = new SandwichScreen(scanner);
    }

    // Shows the order + menu over and over until the customer checks out or cancels
    public void display() {
        // Flips to false after checkout or cancel
        boolean ordering = true;

        while (ordering) {
            // Show what's in the order so far, then the menu
            printOrder();
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                // 1 to 3: each screen returns an OrderItem, and the order just stores it
                // (polymorphism: a Sandwich, Drink, or Chips all fit in the same list)
                case "1":
                    order.addItem(sandwichScreen.buildSandwich());
                    break;
                case "2":
                    order.addItem(sidesScreen.addDrink());
                    break;
                case "3":
                    order.addItem(sidesScreen.addChips());
                    break;
                case "4":
                    // Only check out if there's at least one item
                    if (order.isValid()) {
                        checkoutScreen.display(order);
                        // Done: back to the home screen
                        ordering = false;
                    } else {
                        System.out.println(Style.color("Your order is empty. Add a sandwich, drink, or chips first.", Style.RED));
                    }
                    break;
                case "0":
                    // Cancel: drop this order and go back to the home screen
                    System.out.println(Style.color("Order cancelled.", Style.GREY));
                    ordering = false;
                    break;
                default:
                    // Anything else: show a friendly random error, then loop again
                    System.out.println(Style.color(InputHelper.oops("0 to 4"), Style.RED));
            }
        }
    }

    // Shows what's in the order so far (newest last) as light, colored text.
    // No box yet: the order isn't confirmed until checkout.
    private void printOrder() {
        List<OrderItem> items = order.getItems();
        System.out.println();

        // Nothing added yet: show a friendly hint and stop here (early return)
        if (items.isEmpty()) {
            System.out.println(" " + Style.color("Your order is empty. Let's add something tasty!", Style.GREY));
            return;
        }

        // Heading like "Your order · 2 items" (ternary picks item vs items)
        String count = items.size() + (items.size() == 1 ? " item" : " items");
        System.out.println(" " + Style.color("Your order", Style.ORANGE) + Style.color(" · " + count, Style.GREY));

        for (OrderItem item : items) {
            // Reuse the receipt's formatting: first line = name + price, the rest = details
            List<String> lines = ReceiptWriter.itemLines(item, 40);

            // First line: name in cream, price in gold
            String first = lines.get(0);
            // The price starts after the last space
            int split = first.lastIndexOf(' ') + 1;
            System.out.println("   " + Style.color(first.substring(0, split), Style.CREAM)
                    + Style.color(first.substring(split), Style.GOLD));

            // The rest (size, toppings): soft tan
            for (int i = 1; i < lines.size(); i++) {
                System.out.println("   " + Style.color(lines.get(i), Style.TAN));
            }
        }

        // Total at the bottom, lined up on the right, in bold gold
        String total = String.format("$%.2f", order.getTotal());
        System.out.println("   " + Style.color(ReceiptWriter.leftRight("Total", total, 40), Style.BOLD + Style.GOLD));
    }

    // Prints the order menu card (Checkout = green bar, Cancel = grey bar)
    private void printMenu() {
        System.out.println();
        System.out.println(Style.cardHeader("What would you like?"));
        System.out.println(Style.cardOption(1, "Add sandwich"));
        System.out.println(Style.cardOption(2, "Add drink"));
        System.out.println(Style.cardOption(3, "Add chips"));
        System.out.println(Style.cardDone(4, "Checkout"));
        System.out.println(Style.cardExit(0, "Cancel order"));
        System.out.print(Style.prompt());
    }
}