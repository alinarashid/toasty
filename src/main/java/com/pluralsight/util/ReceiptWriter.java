package com.pluralsight.util;

import com.pluralsight.models.Order;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Saves each confirmed order to its own receipt file
public class ReceiptWriter {

    private static final String FOLDER = "src/main/resources/receipts/";

    public static void saveReceipt(Order order) {
        // 1. Build the file name from the current date and time
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String fileName = FOLDER + now.format(fmt) + ".txt";

        // 2. Write the receipt
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(MenuData.SHOP_NAME + " Receipt\n");
            writer.write("Order date: " + now.format(DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a")) + "\n");
            writer.write("--------------------------------------------\n");
            writer.write(order.getDetails());
            writer.write("\n--------------------------------------------\n");
            writer.write("Thank you for your order!\n");
            System.out.println("Receipt saved: " + fileName);
        } catch (IOException e) {
            System.out.println("Could not save receipt: " + e.getMessage());
        }
    }
}