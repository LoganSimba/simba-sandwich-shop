package com.pluralsight.models;

public class Cheese extends PremiumTopping {
    //attributes for the cheese class
    private static final double BASE_PRICE = 0.75;
    private static final double EXTRA_PRICE = 0.30;

    //constructor
    public Cheese(String name, boolean extra) {
        super(name, extra, BASE_PRICE, EXTRA_PRICE);
    }

}
