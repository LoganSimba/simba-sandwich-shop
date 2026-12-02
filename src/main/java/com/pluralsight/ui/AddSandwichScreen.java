package com.pluralsight.ui;

import com.pluralsight.models.Sandwich;
import com.pluralsight.util.InputHelper;

public class AddSandwichScreen {
    //final types of bread
    private static final String[] BREADS = {"White", "Wheat", "Rye", "Wrap"};
    private static final int[] SIZES = {4, 8, 12};//final different sizes of bread

    private static final String[] MEATS = {//different types of meat
            "Steak", "Ham", "Salami", "Roast Beef", "Chicken", "Bacon"};

    private static final String[] CHEESES = {//different types of cheese
            "American", "Provolone", "Cheddar", "Swiss"
    };
    private static final String[] REGULAR_TOPPINGS = {//our regular toppings for sandwich
            "Lettuce", "Peppers", "Onions", "Tomatoes", "Jalapeños",
            "Cucumbers", "Pickles", "Guacamole", "Mushrooms"
    };
    private static final String[] SAUCES = {//our sauces
            "Mayo", "Mustard", "Ketchup", "Ranch",
            "Thousand Island", "Vinaigrette", "Italian"
    };
    private static final String[] SIDES = {"Au Jus", "Sauce"};


    //method to choose the bread of the sandwich
    private String chooseBread() {
        System.out.println("\nSelect your bread:");//prompt to select the bread
        for (int i = 0; i < BREADS.length; i++) {//iterate throught the list of BREADS
            System.out.println((i + 1) + ") " + BREADS[i]);//index+1 for UI, and diplay Breads in the list
        }
        //call the input helper to validate the choice
        int choice = InputHelper.readInt("Choice: ", 1, BREADS.length);
        return BREADS[choice - 1];//return the choice and account for index in the array by - 1
    }

    //method to choose the size of the sandwich
    private int chooseSize() {
        System.out.println("\nSandwich size:");//prompt user for the sandwich size they want
        for (int i = 0; i < SIZES.length; i++) {//iterate in the list
            System.out.println((i + 1) + ") " + SIZES[i] + "\"");//display a message of whats in the array in the list
        }
        //call the input helper method for validation
        int choice = InputHelper.readInt("Choice: ", 1, SIZES.length);
        return SIZES[choice - 1];//return their choice and account for the index by -1
    }
}
