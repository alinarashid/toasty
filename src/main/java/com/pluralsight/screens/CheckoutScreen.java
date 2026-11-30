package com.pluralsight.screens;

import com.pluralsight.models.Order;
import com.pluralsight.util.ReceiptWriter;

import java.util.Scanner;

// Shows the final order and lets the user confirm or cancel
public class CheckoutScreen {

    private Scanner scanner;

    public CheckoutScreen(Scanner scanner) {
        this.scanner = scanner;
    }

    public void display(Order order) {
        System.out.println("\n========== CHECKOUT ==========");
        System.out.println(order.getDetails());
        System.out.println("==============================");

        while (true) {
            System.out.println("1) Confirm");
            System.out.println("0) Cancel");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                ReceiptWriter.saveReceipt(order);
                System.out.println("Thank you for your order!");
                return;
            } else if (choice.equals("0")) {
                System.out.println("Order cancelled.");
                return;
            } else {
                System.out.println("Invalid choice. Please enter 1 or 0.");
            }
        }
    }
}