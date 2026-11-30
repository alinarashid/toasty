package com.pluralsight;

import com.pluralsight.models.Sandwich;
import com.pluralsight.models.Topping;

public class Main {
    public static void main(String[] args) {

        // 1. Make the sandwich: 8" wheat, toasted
        Sandwich s = new Sandwich(8, "wheat", true);

        // 2. Add toppings
        // Option A: steak + extra steak = ONE topping with extra = true
        s.addTopping(new Topping("steak", "meat", true));
        s.addTopping(new Topping("cheddar", "cheese", false));

        // 3. Print and check
        System.out.println(s.getDescription());
        System.out.printf("Price: $%.2f%n", s.getPrice());
        System.out.println("Expected: $11.50");
    }
}