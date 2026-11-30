package com.pluralsight;

import com.pluralsight.models.*;

public class Main {
    public static void main(String[] args) {

        // 1. Make the sandwich: 8" wheat, toasted
        Sandwich s = new Sandwich(8, "wheat", true);

        // 2. Add toppings
        // Option A: steak + extra steak = ONE topping with extra = true
        s.addTopping(new Topping("steak", "meat", true));
        s.addTopping(new Topping("cheddar", "cheese", false));

        // 3. Build a full order
        Order order = new Order();
        order.addItem(s);
        order.addItem(new Drink("Large", "Coke"));
        order.addItem(new Chips("BBQ"));

        System.out.println(order.getDetails());
        System.out.println("Expected total: $16.00");
    }
}