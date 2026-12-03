package com.pluralsight.models;

public class PhillyCheeseSteak extends SignatureSandwich {
    //constructor for default philly cheese steake
    public PhillyCheeseSteak() {
        super("Philly Cheese Steak", 8, "White");
        addTopping(new Meat("Steak", false));
        addTopping(new Cheese("American", false));
        addTopping(new RegularTopping("Peppers", false));
        addTopping(new Sauce("Mayo", false));
        setToasted(true);
    }
}