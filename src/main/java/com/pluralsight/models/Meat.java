package com.pluralsight.models;

public class Meat extends PremiumTopping {
    //attributes for meat
    private static final double BASE_PRICE = 1.00;
    private static final double EXTRA_PRICE = 0.50;

    //constructor
    public Meat(String name, boolean extra) {
        super(name, extra, BASE_PRICE, EXTRA_PRICE);
    }
}
