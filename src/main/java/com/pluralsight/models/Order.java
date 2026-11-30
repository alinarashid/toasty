package com.pluralsight.models;

import java.util.ArrayList;
import java.util.List;

// A customer's order: holds sandwiches, drinks, and chips
public class Order {

    private List<OrderItem> items = new ArrayList<>();

    // Adds any item (sandwich, drink, or chips)
    public void addItem(OrderItem item) {
        items.add(item);
    }

    // Returns all items in the order
    public List<OrderItem> getItems() {
        return items;
    }

    // Adds up the price of every item
    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    // Order details for checkout and the receipt
    public String getDetails() {
        String details = "";
        for (OrderItem item : items) {
            details += String.format("%-55s $%.2f%n", item.getDescription(), item.getPrice());
        }
        details += String.format("%nTOTAL: $%.2f", getTotal());
        return details;
    }

    // An order needs at least one item to check out
    public boolean isValid() {
        return !items.isEmpty();
    }
}