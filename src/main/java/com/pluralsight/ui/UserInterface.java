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
            System.out.println("\n===== Welcome to Simba sandwich shop ======");//print UI message
            System.out.println("\n===========   Where you rule  =============");
            System.out.println("1) New Order");
            System.out.println("0) Exit");//message to prompt user

            //call input herlper method to help validate user choice and store it in a variable
            int choice = InputHelper.readInt("Choice: ", 0, 1);
            if (choice == 1) {//if user chooses one create an order
                currentOrder = new Order();
                displayOrderScreen();
            } else {//else print a message to let the user know
                System.out.println("Thanks for visiting DELI-cious. Goodbye!");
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
                    // processAddDrink();   (Part 2)
                    break;
                case 3:
                    // processAddChips();   (Part 2)
                    break;
                case 4:
                    // checkout             (Part 3)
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

    //method to add the sandwich
    private void processAddSandwich() {
        Sandwich sandwich = addSandwichScreen.buildSandwich();
        currentOrder.addItem(sandwich);
    }
}