package com.pluralsight.models;

public class Chips implements OrderItem {
    //attrributes with a final price of the chips and its type
    private static final double PRICE = 1.50;
    private String type;
    //Constructor
    public Chips(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
    //method to get the price,return the final set price of the chisp
    @Override
    public double getPrice() {
        return PRICE;
    }
    //method to getDescription in the desired format
    @Override
    public String getDescription() {
        return String.format("%s Chips - $%.2f", type, getPrice());
    }
}