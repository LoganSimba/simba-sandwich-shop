package com.pluralsight.ui;

import com.pluralsight.models.*;
import com.pluralsight.util.InputHelper;


public class AddSandwichScreen {

    //method to choose the bread of the sandwich
    private String chooseBread() {
        System.out.println("\nSelect your bread:");//prompt to select the bread
        for (int i = 0; i < Menu.BREADS.length; i++) {//iterate throught the list of BREADS
            System.out.println((i + 1) + ") " + Menu.BREADS[i]);//index+1 for UI, and diplay Breads in the list
        }
        //call the input helper to validate the choice
        int choice = InputHelper.readInt("Choice: ", 1, Menu.BREADS.length);
        return Menu.BREADS[choice - 1];//return the choice and account for index in the array by - 1
    }

    //method to choose the size of the sandwich
    private int chooseSize() {
        System.out.println("\nSandwich size:");//prompt user for the sandwich size they want
        for (int i = 0; i < Menu.SIZES.length; i++) {//iterate in the list
            System.out.println((i + 1) + ") " + Menu.SIZES[i] + "\"");//display a message of whats in the array in the list
        }
        //call the input helper method for validation
        int choice = InputHelper.readInt("Choice: ", 1, Menu.SIZES.length);
        return Menu.SIZES[choice - 1];//return their choice and account for the index by -1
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
            return new Sauce(name, extra);
        } else if (category.equals("Side")) {
            return new Side(name, extra);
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

        addToppings(sandwich, "Meat", Menu.MEATS);//ask user what type of meat
        addToppings(sandwich, "Cheese", Menu.CHEESES);//ask user what type of cheese
        addToppings(sandwich, "Topping", Menu.REGULAR_TOPPINGS);//ask user for toppings they want
        addToppings(sandwich, "Sauce", Menu.SAUCES);//ask user for what sauce they want
        addToppings(sandwich, "Side", Menu.SIDES);//ask user for what sides they want

        //call input helper to validate the user answer if they want their sandwich tasted or not
        sandwich.setToasted(InputHelper.readYesNo("Would you like it toasted? (y/n): "));
        //print the a message to let the user know their sandwich description
        System.out.println("\nAdded: " + sandwich.getDescription());
        return sandwich;//return the sandwich
    }


    //method to show the sandwich's toppings and remove the one the user picks
    private void removeTopping(Sandwich sandwich) {
        if (sandwich.getToppings().isEmpty()) {//nothing to remove
            System.out.println("No toppings to remove.");
            return;
        }

        System.out.println("\nRemove which topping? (0 to cancel)");
        //display the current toppings as a numbered list
        for (int i = 0; i < sandwich.getToppings().size(); i++) {
            System.out.println((i + 1) + ") " + sandwich.getToppings().get(i));
        }
        //call input helper to validate the choice
        int choice = InputHelper.readInt("Choice: ", 0, sandwich.getToppings().size());
        if (choice == 0) {//user changed their mind
            return;
        }

        //get the name of the chosen topping and remove it from the sandwich
        String name = sandwich.getToppings().get(choice - 1).getName();
        sandwich.removeTopping(name);
        System.out.println(name + " removed.");
    }


    //method to pick a category, then reuse the same topping menus as a custom sandwich
    private void addToppingsByCategory(Sandwich sandwich) {
        //print a message to ask user which topping they want
        System.out.println("\n1) Meat  2) Cheese  3) Toppings  4) Sauce  5) Side");
        //call input helper to validate the category
        int category = InputHelper.readInt("Category: ", 1, 5);

        if (category == 1) {//if user choice is one, call addTopping and pass it meat as a category
            addToppings(sandwich, "Meat", Menu.MEATS);
        } else if (category == 2) {//if user choice is one, call addTopping and pass i cheese as a category
            addToppings(sandwich, "Cheese", Menu.CHEESES);
        } else if (category == 3) {
            addToppings(sandwich, "Topping", Menu.REGULAR_TOPPINGS);
        } else if (category == 4) {
            addToppings(sandwich, "Sauce", Menu.SAUCES);
        } else {
            addToppings(sandwich, "Side", Menu.SIDES);
        }
    }


    //method to add or remove toppings on an existing sandwich
    private void customize(Sandwich sandwich) {
        while (true) {//keep showing the menu until the user is done
            System.out.println("\nCurrent: " + sandwich.getDescription());//show the sandwich and its price
            System.out.println("1) Add toppings");
            System.out.println("2) Remove a topping");
            System.out.println("3) Change toasted");
            System.out.println("0) Done");
            //call input helper to validate the choice
            int choice = InputHelper.readInt("Choice: ", 0, 3);

            if (choice == 0) {//if user choise is 0, return
                return;
            } else if (choice == 1) {
                addToppingsByCategory(sandwich);//add new toppings
            } else if (choice == 2) {
                removeTopping(sandwich);//remove a topping
            } else {
                sandwich.setToasted(InputHelper.readYesNo("Toasted? (y/n): "));//change toasted
            }
        }
    }


    //method to choose a signature sandwich and optionally customize it
    public Sandwich chooseSignatureSandwich() {
        System.out.println("\nSignature sandwiches:");//display the signature options
        System.out.println("1) BLT");
        System.out.println("2) Philly Cheese Steak");
        //call input helper to validate the choice
        int choice = InputHelper.readInt("Choice: ", 1, 2);

        Sandwich sandwich;//a BLT or Philly is still a Sandwich
        if (choice == 1) {
            sandwich = new BLT();//create a BLT with its default toppings
        } else {
            sandwich = new PhillyCheeseSteak();//create a Philly with its default toppings
        }

        System.out.println("\n" + sandwich.getDescription());//show what comes on it
        //ask if the user wants to change anything
        if (InputHelper.readYesNo("Would you like to customize it? (y/n): ")) {
            customize(sandwich);
        }

        System.out.println("\nAdded: " + sandwich.getDescription());//show the final sandwich
        return sandwich;//return the sandwich
    }


}
