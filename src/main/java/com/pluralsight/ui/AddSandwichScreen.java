package com.pluralsight.ui;

import com.pluralsight.models.*;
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

    //method to add toppings
    private void addToppings(Sandwich sandwich, String category, String[] options) {
        while (true) {//while true, keep asking until the user is done
            System.out.println("\nAdd " + category + " (0 when done):");//display message
            //iterateh throught the list and display message of whats in the list
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ") " + options[i]);
            }
            System.out.println("0) Done");
            //call input helper for validating the user choice
            int choice = InputHelper.readInt("Choice: ", 0, options.length);
            if (choice == 0) {//if the choice is 0 , the user is done choosing, return
                return;
            }
            //account for the index when the user was choosing
            String name = options[choice - 1];
            //call input helper to vaidate if the user wants extra
            boolean extra = InputHelper.readYesNo("Extra " + name + "? (y/n): ");
            sandwich.addTopping(createTopping(category, name, extra));//create the topping by calling the helper method
            System.out.println(name + (extra ? " (extra)" : "") + " added.");//print a message
        }

    }

    // Creates the right kind of Topping object for the category
    private Topping createTopping(String category, String name, boolean extra) {
        //check the category and create that object
        if (category.equals("Meat")) {
            return new Meat(name, extra);
        } else if (category.equals("Cheese")) {
            return new Cheese(name, extra);
        } else if (category.equals("Sauce")) {
            return new Side(name, extra);
        } else if (category.equals("Side")) {
            return new Sauce(name, extra);
        } else {
            return new RegularTopping(name, extra);
        }
    }

    //method to build a sandwich
    public Sandwich buildSandwich() {
        System.out.println("\n===== Build Your Sandwich =====");//print a message to let user know

        String bread = chooseBread();//store the choice of user in the string by calling the method to choose bread
        int size = chooseSize();//call the method to choose size and store it in a variable
        Sandwich sandwich = new Sandwich(size, bread);//create the sandwich

        addToppings(sandwich, "Meat", MEATS);//ask user what type of meat
        addToppings(sandwich, "Cheese", CHEESES);//ask user what type of cheese
        addToppings(sandwich, "Topping", REGULAR_TOPPINGS);//ask user for toppings they want
        addToppings(sandwich, "Sauce", SAUCES);//ask user for what sauce they want
        addToppings(sandwich, "Side", SIDES);//ask user for what sides they want

        //call input helper to validate the user answer if they want their sandwich tasted or not
        sandwich.setToasted(InputHelper.readYesNo("Would you like it toasted? (y/n): "));
        //print the a message to let the user know their sandwich description
        System.out.println("\nAdded: " + sandwich.getDescription());
        return sandwich;//return the sandwich
    }


}
