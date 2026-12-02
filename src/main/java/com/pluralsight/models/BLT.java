package com.pluralsight.models;

public class BLT extends Sandwich {

    public BLT() {
        super(8, "White", true);


        // Preset toppings
        addTopping(new Topping("Bacon", "meat", false));
        addTopping(new Topping("Cheddar", "cheese", false));
        addTopping(new Topping("Lettuce", "regular", false));
        addTopping(new Topping("Tomatoes", "regular", false));
        addTopping(new Topping("Ranch", "sauce", false));
    }

    @Override
    public String getName() {
        return "BLT";
    }

}
