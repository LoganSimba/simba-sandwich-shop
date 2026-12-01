package com.pluralsight.models;

public abstract class PremiumTopping extends Topping {
    //attributs of the premium toppings are the base price and extra
    private double basePrice;
    private double extraPrice;

    //constructor
    public PremiumTopping(String name, boolean extra, double basePrice, double extraPrice) {
        super(name, extra);
        this.basePrice = basePrice;
        this.extraPrice = extraPrice;
    }

    //method to get the base price, if extra topping, add the extra price
    public double getBasePrice() {
        if (isExtra()) {
            return basePrice + extraPrice;
        }
        return basePrice;//return base price if no extra
    }
}
