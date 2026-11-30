package com.pluralsight.models;

// A drink that can be added to an order
public class Drink implements OrderItem {

    // Small, Medium, or Large
    private String size;

    // The drink flavor (e.g. Coke, Sprite)
    private String flavor;

    // Creates a drink with a size and flavor
    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    // Returns the drink size
    public String getSize() {
        return size;
    }

    // Returns the drink flavor
    public String getFlavor() {
        return flavor;
    }

    // Price depends on size
    @Override
    public double getPrice() {
        if (size.equalsIgnoreCase("Small")) {
            return 2.00;
        } else if (size.equalsIgnoreCase("Medium")) {
            return 2.50;
        } else if (size.equalsIgnoreCase("Large")) {
            return 3.00;
        } else {
            return 0.00;
        }
    }

    // Text shown at checkout, e.g. "Large Coke"
    @Override
    public String getDescription() {
        return size + " " + flavor;
    }
}