package com.pluralsight.models;

import com.pluralsight.util.MenuData;

import java.util.ArrayList;
import java.util.List;

// A custom sandwich that can be added to an order
public class Sandwich implements OrderItem {

    private int size;          // 4, 8, or 12
    private String bread;
    private boolean toasted;
    private List<Topping> toppings = new ArrayList<>();

    // Creates a sandwich with no toppings yet
    public Sandwich(int size, String bread, boolean toasted) {
        this.size = size;
        this.bread = bread;
        this.toasted = toasted;
    }

    // The sandwich's display name (signature sandwiches override this)
    // The sandwich's display name (signature sandwiches override this)
    public String getName() {
        return "Custom";
    }

    // Adds one topping to the sandwich
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    // Removes the first topping with this name (e.g. "Ranch")
    public void removeTopping(String name) {
        for (int i = 0; i < toppings.size(); i++) {
            if (toppings.get(i).getName().equals(name)) {
                toppings.remove(i);
                return;
            }
        }
    }

    // getters: getSize(), getBread(), isToasted(), getToppings()
    public int getSize() {
        return size;
    }

    public String getBread() {
        return bread;
    }

    public boolean isToasted() {
        return toasted;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    // Changes whether the sandwich is toasted
    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    // Bread price by size + all toppings
    @Override
    public double getPrice() {

        double total = MenuData.getBreadPrice(size);

        // Part 2: add each topping's price for this size
        for (Topping t : toppings) {
            total += t.getPrice(size);
        }

        return total;
    }

    // e.g. 8" wheat (toasted) - steak, cheddar (extra), lettuce
    @Override
    public String getDescription() {
        // Start with size and bread
        String desc = size + "\" " + bread;

        // Toasted or not
        String toastLabel = "";
        if (toasted) {
            toastLabel = "toasted";
        } else {
            toastLabel = "not toasted";
        }
        desc += " (" + toastLabel + ")";

        // Dash before toppings (only if there are any)
        if (!toppings.isEmpty()) {
            desc += " - ";
        }

        // Add each topping name, and (extra) if it's extra
        for (Topping t : toppings) {
            desc += t.getName();
            if (t.isExtra()) {
                desc += " (extra)";
            }
            desc += ", ";
        }

        // Remove the last ", " if there were toppings
        if (!toppings.isEmpty()) {
            desc = desc.substring(0, desc.length() - 2);
        }

        return desc;
    }
}