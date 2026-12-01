package com.pluralsight.models;

public class Sauce extends Topping {
    //constructor from its parent class
    public Sauce(String name, boolean extra) {
        super(name, extra);
    }

    //sauce is included in the sandwhich so its price is 0
    @Override
    public double getBasePrice() {
        return 0;
    }
}
