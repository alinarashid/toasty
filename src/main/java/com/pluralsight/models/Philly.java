package com.pluralsight.models;

public class Philly extends Sandwich {
    public Philly() {
        super(8, "White", true);

        // Preset toppings
        addTopping(new Topping("Steak", "meat", false));
        addTopping(new Topping("American", "cheese", false));
        addTopping(new Topping("Peppers", "regular", false));
        addTopping(new Topping("Mayo", "sauce", false));


    }
}
