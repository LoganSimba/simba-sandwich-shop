package com.pluralsight.models;

import java.util.ArrayList;

public class Sandwich implements OrderItem {
    //attributes
    private int size;// 4, 8, 12 inches
    private String bread;// White, Wheat, Rye, Wrap
    private boolean toasted;
    private ArrayList<Topping> toppings;

    //constructor for the sandwich
    public Sandwich(int size, String bread) {
        this.size = size;
        this.bread = bread;
        this.toasted = false;
        this.toppings = new ArrayList<>();
    }

    // method to add toppings
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    //method to remove a topping
    public boolean removeTopping(String name) {
        //iterate through the list, if the name matches a name in out list, remove the topping
        for (Topping topping : toppings) {
            if (topping.getName().equalsIgnoreCase(name)) {
                toppings.remove(topping);
                return true;// removed it, return
            }
        }
        return false; //the match was not found
    }

    //method to get topping
    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    //getters and setters
    public int getSize() {
        return size;
    }

    public String getBread() {
        return bread;
    }

    public boolean isToasted() {
        return toasted;
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    //method to get the pricing
    public double getBreadPrice() {
        //if the bread sice is, price is 5.50
        if (size == 4) {
            return 5.50;
        }//if the bread is 8 inch, bread price is 7$
        if (size == 8) {
            return 7.00;
        }

        return 8.50;// 12"
    }

    //method for multiplier beacuse toppings price increase with sandwich size
    public int getMultiplier() {
        return size / 4;
    }

    //method to get the price
    @Override
    public double getPrice() {
        double total = getBreadPrice();//get the bead price per inch
        //iterate in toppings , for each topping ,
        for (Topping topping : toppings) {
            total += topping.getBasePrice() * getMultiplier();
        }
        return total;
    }

    // method to get the description by appending on the string builder
    @Override
    public String getDescription() {
        //initialize the stringBuilder
        StringBuilder sb = new StringBuilder();
        sb.append(size).append("\" ").append(bread).append(" Sandwich");//append the size, bread in a desired format
        if (toasted) {//if the bread is toasted, append a message to let the user know
            sb.append(" (Toasted)");
        }
        sb.append(String.format(" - $%.2f", getPrice()));//append the desired format to get the price

        if (toppings.isEmpty()) {//check if the toppings are empty and print a message
            sb.append("\n    No toppings");
        } else {
            sb.append("\n    Toppings: ");
            for (int i = 0; i < toppings.size(); i++) {//iterate through the list
                sb.append(toppings.get(i));//uses Topping.toString()
                if (i < toppings.size() - 1) {//check if toppings is not the last item so you add commas
                    sb.append(", ");
                }
            }
        }
        return sb.toString();//return the stringbuilder that we have been appending
    }
}