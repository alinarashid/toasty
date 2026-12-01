package com.pluralsight.screens;

import com.pluralsight.models.Order;
import com.pluralsight.models.OrderItem;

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
                        System.out.println("Your order is empty. Add a sandwich, drink, or chips first.");
                    }
                    break;
                case "0":
                    System.out.println("Order cancelled.");
                    ordering = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 0-4.");
            }
        }
    }

    // Shows what's in the order so far (newest last)
    private void printOrder() {
        System.out.println("\n--- Your Order ---");
        if (order.getItems().isEmpty()) {
            System.out.println("(empty)");
        } else {
            for (OrderItem item : order.getItems()) {
                System.out.printf("%-55s $%.2f%n", item.getDescription(), item.getPrice());
            }
        }
    }

    // Prints the order menu
    private void printMenu() {
        System.out.println("\n1) Add Sandwich");
        System.out.println("2) Add Drink");
        System.out.println("3) Add Chips");
        System.out.println("4) Checkout");
        System.out.println("0) Cancel Order");
        System.out.print("Choose an option: ");
    }
}