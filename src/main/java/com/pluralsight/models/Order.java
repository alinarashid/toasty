package com.pluralsight.models;

import java.util.ArrayList;
import java.util.List;

// A customer's order: holds sandwiches, drinks, and chips
public class Order {

    private String customerName = "";
    private List<OrderItem> items = new ArrayList<>();

    public String getCustomerName() {
        return customerName;
    }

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

    // An order needs at least one item to check out
    public boolean isValid() {
        return !items.isEmpty();
    }


    // Rough wait time: 3 min base, +2 per sandwich, +1 if it's toasted
    public int getEstimatedMinutes() {
        int minutes = 3;
        for (OrderItem item : items) {
            if (item instanceof Sandwich) {
                Sandwich s = (Sandwich) item;
                minutes += 2;
                if (s.isToasted()) {
                    minutes += 1;
                }
            }
        }
        return minutes;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }





}