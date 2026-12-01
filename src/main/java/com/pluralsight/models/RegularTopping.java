package com.pluralsight.models;

public class RegularTopping extends Topping {
    //constructor from super class
    public RegularTopping(String name, boolean extra) {
        super(name, extra);
    }

    //regular toppings are included in the sandwaich, even extra so the price is 0
    @Override
    public double getBasePrice() {
        return 0;
    }
}
