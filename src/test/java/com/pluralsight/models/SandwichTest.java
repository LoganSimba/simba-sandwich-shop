package com.pluralsight.models;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class SandwichTest {


    @Test
    void getBreadPrice_fourInch_returns550() {
        //arrange
        Sandwich sandwich = new Sandwich(4, "White");

        // act
        double price = sandwich.getBreadPrice();

        //assert
        assertEquals(5.50, price);
    }
    @Test
    void getBreadPrice_eightInch_returns700() {
        //arrange
        Sandwich sandwich = new Sandwich(8, "Wheat");
        // act
        double price = sandwich.getBreadPrice();
        //assert
        assertEquals(7.00, price);
    }

    @Test//method to test the 12 inch bread
    void getBreadPrice_twelveInch_returns850() {
        //arrange
        Sandwich sandwich = new Sandwich(12, "Rye");
        //assert
        assertEquals(8.50, sandwich.getBreadPrice());
    }
    @Test//method to get sandwich with regular toppings
    void getPrice_regularToppingsAreFree() {
        //arrange
        Sandwich sandwich = new Sandwich(8, "Wheat");
        //act
        sandwich.addTopping(new RegularTopping("Lettuce", true));
        sandwich.addTopping(new Sauce("Mayo", false));
        sandwich.addTopping(new Side("Au Jus", false));

        // bread only $7, plus 0 for regular toppings cause they are free
        assertEquals(7.00, sandwich.getPrice());
    }

    @Test//method test sandwich price with premium topping with extra meat and cheese
    void getPrice_eightInchWithExtraMeatAndCheese() {
        //arrange
        Sandwich sandwich = new Sandwich(8, "Wheat");
        //act
        sandwich.addTopping(new Meat("Bacon", true));// (1.00 + 0.50) x 2 = 3.00
        sandwich.addTopping(new Cheese("Cheddar", false)); // 0.75 x 2 = 1.50
        sandwich.addTopping(new RegularTopping("Lettuce", false)); // 0

        // 7.00 + 3.00 + 1.50 = 11.50
        assertEquals(11.50, sandwich.getPrice());

    }

    @Test//method to test 12 inch sandwich with extra meat and extra cheese
    void getPrice_twelveInchWithExtraMeatAndExtraCheese() {
        //arrange
        Sandwich sandwich = new Sandwich(12, "Rye");
        //act
        sandwich.addTopping(new Meat("Steak", true));// (1.00 + 0.50) x 3 = 4.50
        sandwich.addTopping(new Cheese("Swiss", true));// (0.75 + 0.30) x 3 = 3.15

        // 8.50 + 4.50 + 3.15 = 16.15
        assertEquals(16.15, sandwich.getPrice(), 0.001);
    }

}