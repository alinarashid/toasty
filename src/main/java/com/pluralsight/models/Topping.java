package com.pluralsight.models;

// A topping that goes on a sandwich (meat, cheese, regular, sauce, side)
public class Topping {

    private String name;
    private String category;
    private boolean extra;

    // Creates a topping
    public Topping(String name, String category, boolean extra) {
        this.name = name;
        this.category = category;
        this.extra = extra;
    }

    // getters: getName(), getCategory(), isExtra()
    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public boolean isExtra() {
        return extra;
    }

    // Price depends on category, size, and whether it's extra
    public double getPrice(int size) {
        // Free toppings: return early
        if (category.equalsIgnoreCase("regular") || category.equalsIgnoreCase("sauce") || category.equalsIgnoreCase("side")) {
            return 0.00;
        }

        // 4" base prices (move to MenuData later)
        double basePrice = 0;
        if (category.equalsIgnoreCase("meat")) {
            basePrice = extra ? 1.50 : 1.00;
        } else if (category.equalsIgnoreCase("cheese")) {
            basePrice = extra ? 1.05 : 0.75;
        }

        // Scale by size: 4" = x1, 8" = x2, 12" = x3
        return basePrice * (size/4.00);
    }
}