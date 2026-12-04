package com.pluralsight.ui;

import com.pluralsight.models.*;
import com.pluralsight.util.InputHelper;
import com.pluralsight.util.ReceiptWriter;

public class UserInterface {

    private Order currentOrder;
    private AddSandwichScreen addSandwichScreen = new AddSandwichScreen();
    private ReceiptWriter receiptWriter = new ReceiptWriter();

    // method to display Home Screen
    public void displayHomeScreen() {
        while (true) {//keep looping until user chooses 0
            //print UI welcome banner
            System.out.println("""

                ╔══════════════════════════════════════╗
                ║    Welcome to Simba Sandwich Shop    ║
                ║            Where you rule            ║
                ╚══════════════════════════════════════╝""");
            System.out.println("1) New Order");
            System.out.println("0) Exit");//message to prompt user

            //call input herlper method to help validate user choice and store it in a variable
            int choice = InputHelper.readInt("Choice: ", 0, 1);
            if (choice == 1) {//if user chooses one create an order
                currentOrder = new Order();
                displayOrderScreen();
            } else {//else print a message to let the user know
                System.out.println("Thanks for visiting Simba Sandwich Shop. Goodbye!");
                return;
            }
        }
    }

    //metthod to display the order screen
    private void displayOrderScreen() {
        while (true) {
            showCurrentOrder();

            System.out.println("\n===== Order Menu =====");
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");

            int choice = InputHelper.readInt("Choice: ", 0, 4);
            switch (choice) {
                case 1:
                    processAddSandwich();
                    break;
                case 2:
                    processAddDrink();
                    break;
                case 3:
                    processAddChips();
                    break;
                case 4:
                    if (processCheckout()) {
                        return;   // if the order finished, leave the order screen, back to home
                    }
                    break;
                case 0:
                    if (InputHelper.readYesNo("Cancel this order? (y/n): ")) {
                        currentOrder = null;
                        System.out.println("Order cancelled.");
                        return;
                    }
                    break;
            }
        }
    }

    // Shows what's in the order so far (newest item last)
    private void showCurrentOrder() {
        System.out.println("\n----- Current Order -----");
        if (currentOrder.isEmpty()) {//if the current order is empty, print a message and return
            System.out.println("(empty)");
            return;
        }//iterate throguth the list of orderItem and print the description
        for (OrderItem item : currentOrder.getItems()) {
            System.out.println(item.getDescription());
        }//print a user friendly message to let the user know the total so far
        System.out.printf("Total so far: $%.2f%n", currentOrder.getTotal());
    }

    //method to ask which sandwich, then add it to the order
    private void processAddSandwich() {
        System.out.println("\n1) Build your own");
        System.out.printf("2) BLT - $%.2f%n", new BLT().getPrice());
        System.out.printf("3) Philly Cheese Steak - $%.2f%n", new PhillyCheeseSteak().getPrice());
        //call input helper to validate the choice
        int choice = InputHelper.readInt("Choice: ", 1, 3);

        Sandwich sandwich;//any choice is still a Sandwich
        if (choice == 1) {
            sandwich = addSandwichScreen.buildSandwich();//build from scratch
        } else if (choice == 2) {
            sandwich = addSandwichScreen.addSignatureSandwich(new BLT());
        } else {
            sandwich = addSandwichScreen.addSignatureSandwich(new PhillyCheeseSteak());
        }
        currentOrder.addItem(sandwich);//add it to the order
    }
    //method to add drink
    private void processAddDrink() {
        System.out.println("\nSelect drink size:");//prompt user for drink size
        String size = chooseFromMenu(Menu.DRINK_SIZES);

        System.out.println("\nSelect flavor:");//prompt user for the flavor they want
        String flavor = chooseFromMenu(Menu.DRINK_FLAVORS);//store use flavor by calling method to show available flavors

        Drink drink = new Drink(size, flavor);//initialize the drink object
        currentOrder.addItem(drink);//add the drink to the item
        System.out.println("Added: " + drink.getDescription());
    }

    //method to choose from the menu
    private String chooseFromMenu(String[] options) {
        //iterate in the list of menu
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ") " + options[i]);//display in friendly ui format
        }//input helper for validation input
        int choice = InputHelper.readInt("Choice: ", 1, options.length);
        return options[choice - 1];//handle the return with keeping up with index in the array

    }
    //method to add chips
    private void processAddChips() {
        System.out.println("\nSelect chip type:");//prompt user for which driink they want
        String type = chooseFromMenu(Menu.CHIP_TYPES);//call method to display the drink menu

        Chips chips = new Chips(type);//initialize chips
        currentOrder.addItem(chips);//add chips to the item
        System.out.println("Added: " + chips.getDescription());//print a message to let the user know
    }
    //method to checkout
    private boolean processCheckout() {
        if (!currentOrder.isValid()) {//isValid checks if its not empty, which means if its not valid is empty
            System.out.println("\nYour order is empty. Add a sandwich, drink or chips first.");//print a message
            return false;
        }

        System.out.println("\n========== Checkout ==========");//message to let user know
        System.out.println(currentOrder.getReceiptText());//print the receipt
        System.out.println("1) Confirm");//use prompts to have user confirm or cancel order
        System.out.println("0) Cancel");
        //call inputhandler to valdate the use choice and store it in a variable
        int choice = InputHelper.readInt("Choice: ", 0, 1);
        if (choice == 1) {//if use choice is 1, place the order
            currentOrder.placeOrder();
            if (receiptWriter.saveReceipt(currentOrder)) {
                System.out.println("Order confirmed! Receipt saved.");
            }
        } else {//if user choice is 0, print a message to cancel order and make the current order null
            System.out.println("Order cancelled.");
        }
        currentOrder = null;//make the current order null if user choice is 0
        return true;
    }


}