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

}