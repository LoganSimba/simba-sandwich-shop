package com.pluralsight.models;

//Drink implements interface so it will use methods in the interface
public class Drink implements OrderItem {
    //attributes
    private String size;    // Small, Medium, Large
    private String flavor;

    //constructor
    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    //gettors and setters
    public String getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    //method to get the price
    @Override
    public double getPrice() {
        //if the size is small, set the price to 2$
        if (size.equalsIgnoreCase("Small")) {
            return 2.00;
        }//if the size is small, set the price to 2$
        if (size.equalsIgnoreCase("Medium")) {
            return 2.50;
        }
        return 3.00; //large
    }

    //method to get the description by formatting it well, in a desirable format
    @Override
    public String getDescription() {
        return String.format("%s %s Drink - $%.2f", size, flavor, getPrice());
    }
}