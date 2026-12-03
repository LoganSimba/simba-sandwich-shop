package com.pluralsight.models;

public class BLT extends SignatureSandwich {
    //constructor for blt sandwich
    public BLT() {
        super("BLT", 8, "White");
        addTopping(new Meat("Bacon", false));
        addTopping(new Cheese("Cheddar", false));
        addTopping(new RegularTopping("Lettuce", false));
        addTopping(new RegularTopping("Tomatoes", false));
        addTopping(new Sauce("Ranch", false));
        setToasted(true);
    }
}