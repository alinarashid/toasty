package com.pluralsight.models;

import com.pluralsight.util.MenuData;

// Chips that can be added to an order
public class Chips implements OrderItem {

    // The kind of chips (e.g. BBQ, plain)
    private String type;

    // Creates chips of the given type
    public Chips(String type) {
        this.type = type;
    }

    // Returns the chip type
    public String getType() {
        return type;
    }

    // Chips are a flat price
    @Override
    public double getPrice() {
        return MenuData.CHIP_PRICE;
    }

    // Text shown at checkout, e.g. "Chips - BBQ"
    @Override
    public String getDescription() {
        return "Chips - " + type;
    }
}