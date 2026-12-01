package com.pluralsight.models;

import com.pluralsight.util.MenuData;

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
        return MenuData.getToppingBasePrice(category, extra) * (size / 4.00);
    }
}