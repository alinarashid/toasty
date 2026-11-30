package com.pluralsight.models;

// Anything that can go on an order: sandwich, drink, or chips
public interface OrderItem {

    // Returns the price of the item
    double getPrice();

    // Returns a short description for checkout and the receipt
    String getDescription();

}