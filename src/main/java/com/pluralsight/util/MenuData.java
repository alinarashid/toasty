package com.pluralsight.util;

// All menu items and prices live here, so changing the menu = editing one file
public class MenuData {

    public static final String SHOP_NAME = "Toasty";
    public static final String TAGLINE = "code it, load it, toast it";

    // ---------- Sandwich options ----------
    public static final String[] BREADS = {"White", "Wheat", "Rye", "Wrap"};
    public static final String[] SIZES = {"4", "8", "12"};
    public static final String[] MEATS = {"Steak", "Ham", "Salami", "Roast Beef", "Chicken", "Bacon"};
    public static final String[] CHEESES = {"American", "Provolone", "Cheddar", "Swiss"};
    public static final String[] REGULAR = {"Lettuce", "Peppers", "Onions", "Tomatoes", "Jalapeños",
            "Cucumbers", "Pickles", "Guacamole", "Mushrooms"};
    public static final String[] SAUCES = {"Mayo", "Mustard", "Ketchup", "Ranch", "Thousand Island", "Vinaigrette"};
    public static final String[] SIDES = {"Au Jus", "Sauce"};

    // ---------- Sides options ----------
    public static final String[] DRINK_SIZES = {"Small", "Medium", "Large"};
    public static final String[] DRINK_FLAVORS = {"Coke", "Sprite", "Lemonade", "Iced Tea"};
    public static final String[] CHIP_TYPES = {"Plain", "BBQ", "Sour Cream & Onion", "Salt & Vinegar"};

    // ---------- Prices ----------
    public static final double CHIP_PRICE = 1.50;

    // Bread price by sandwich size
    public static double getBreadPrice(int size) {
        if (size == 4) return 5.50;
        if (size == 8) return 7.00;
        if (size == 12) return 8.50;
        return 0;
    }

    // 4" base price for premium toppings (scaled by size in Topping)
    public static double getToppingBasePrice(String category, boolean extra) {
        if (category.equalsIgnoreCase("meat")) return extra ? 1.50 : 1.00;
        if (category.equalsIgnoreCase("cheese")) return extra ? 1.05 : 0.75;
        return 0;   // regular, sauce, side are free
    }

    // Drink price by size
    public static double getDrinkPrice(String size) {
        if (size.equalsIgnoreCase("Small")) return 2.00;
        if (size.equalsIgnoreCase("Medium")) return 2.50;
        if (size.equalsIgnoreCase("Large")) return 3.00;
        return 0;
    }
}