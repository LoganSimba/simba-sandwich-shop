package com.pluralsight.util;

import java.util.Scanner;

public class InputHelper {
    //static scanner to be accessed in the whole class
    private static final Scanner scanner = new Scanner(System.in);

    //method that validate the int input and Keeps asking until the user types a whole number between min and max
    public static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);//the prompt text
            String input = scanner.nextLine().trim();//store in a variable
            //try catch block for validation and error handling
            try {
                int number = Integer.parseInt(input);//parse the variable and turn it in an int
                if (number >= min && number <= max) {//check if the number is between min and max
                    return number;//if so return
                }//if not print a message to the user to let them know which range of number they want
                System.out.println("Please enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {//catch the errror if they dont write number
                System.out.println("That's not a number. Try again.");
            }
        }
    }

    //method that validates input
    public static boolean readYesNo(String prompt) {
        //while true, keep asking until the user types y or n
        while (true) {
            System.out.print(prompt);//prompt
            String input = scanner.nextLine().trim();//store input in a variable
            //check if the input is y or yes if so return true
            if (input.equalsIgnoreCase("y") || input.equalsIgnoreCase("yes")) {
                return true;//
            }//check if the input is n or no if so return false
            if (input.equalsIgnoreCase("n") || input.equalsIgnoreCase("no")) {
                return false;
            }
            System.out.println("Please enter y or n.");//prompt the user for a valid input
        }
    }
}