package com.pluralsight.screens;

import com.pluralsight.models.Order;
import com.pluralsight.models.OrderItem;
import com.pluralsight.util.ReceiptWriter;

import com.pluralsight.util.InputHelper;
import com.pluralsight.util.Style;

import java.util.List;
import java.util.Scanner;

// Build an order: add items, check out, or cancel
public class OrderScreen {

    private Scanner scanner;
    private Order order;
    private SidesScreen sidesScreen;
    private CheckoutScreen checkoutScreen;
    private SandwichScreen sandwichScreen;

    // Starts a brand-new empty order
    public OrderScreen(Scanner scanner) {
        this.scanner = scanner;
        this.order = new Order();
        this.sidesScreen = new SidesScreen(scanner);
        this.checkoutScreen = new CheckoutScreen(scanner);
        this.sandwichScreen = new SandwichScreen(scanner);
    }

    // Loops until the user checks out or cancels
    public void display() {
        boolean ordering = true;

        while (ordering) {
            printOrder();
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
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
                    if (order.isValid()) {
                        checkoutScreen.display(order);
                        ordering = false;
                    } else {
                        System.out.println(Style.color("Your order is empty. Add a sandwich, drink, or chips first.", Style.RED));
                    }
                    break;
                case "0":
                    System.out.println(Style.color("Order cancelled.", Style.GREY));
                    ordering = false;
                    break;
                default:
                    System.out.println(Style.color(InputHelper.oops("0 to 4"), Style.RED));
            }
        }
    }

    // Shows what's in the order so far (newest last) as light, colored text.
    // No box yet: the order isn't confirmed until checkout.
    private void printOrder() {
        List<OrderItem> items = order.getItems();
        System.out.println();

        if (items.isEmpty()) {
            System.out.println(" " + Style.color("Your order is empty. Let's add something tasty!", Style.GREY));
            return;
        }

        String count = items.size() + (items.size() == 1 ? " item" : " items");
        System.out.println(" " + Style.color("Your order", Style.ORANGE) + Style.color(" · " + count, Style.GREY));

        for (OrderItem item : items) {
            List<String> lines = ReceiptWriter.itemLines(item, 40);

            // First line: name in cream, price in gold
            String first = lines.get(0);
            int split = first.lastIndexOf(' ') + 1;
            System.out.println("   " + Style.color(first.substring(0, split), Style.CREAM)
                    + Style.color(first.substring(split), Style.GOLD));

            // The rest (size, toppings): soft tan
            for (int i = 1; i < lines.size(); i++) {
                System.out.println("   " + Style.color(lines.get(i), Style.TAN));
            }
        }

        String total = String.format("$%.2f", order.getTotal());
        System.out.println("   " + Style.color(ReceiptWriter.leftRight("Total", total, 40), Style.BOLD + Style.GOLD));
    }

    // Prints the order menu as a solid card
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