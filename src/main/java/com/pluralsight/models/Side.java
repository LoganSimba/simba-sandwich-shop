package com.pluralsight.models;

public class Side extends Topping {
    //constructor
    public Side(String name, boolean extra) {
        super(name, extra);
    }

    // Sides are included in the sandwich price, so they're free.
    @Override
    public double getBasePrice() {
        return 0;
    }
}