package com.pluralsight.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Order {
    //attributes
    private LocalDateTime orderTime;
    private ArrayList<OrderItem> items;

    //constructor
    public Order() {
        this.orderTime = LocalDateTime.now();
        this.items = new ArrayList<>();
    }

    //add item of type OrderItem to the list
    public void addItem(OrderItem item) {
        items.add(item);
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    //boolean to check is the items are emptty
    public boolean isEmpty() {
        return items.isEmpty();
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    //an order is valid if there is any purchase, if item is empty you cant putchase
    public boolean isValid() {
        return !items.isEmpty();
    }

    //method to get total
    public double getTotal() {
        double total = 0;//initialize the total
        for (OrderItem item : items) {//iterate through the order item
            total += item.getPrice();//increment the price
        }
        return total;//return the tota;
    }

    // Restamps the time when the customer confirms at checkout
    public void placeOrder() {
        this.orderTime = LocalDateTime.now();
    }

    //method to show the receipt
    public String getReceiptText() {
        //format to display in the desired format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
        //initializing stringbuilder
        StringBuilder sb = new StringBuilder();
        sb.append("========== SIMBA-SANDWICH ==========\n");//desirable format/message
        sb.append("Order placed: ").append(orderTime.format(formatter)).append("\n");
        sb.append("--------------------------------\n");

        for (OrderItem item : items) {//iterate through the list and get description of each item
            sb.append(item.getDescription()).append("\n");
        }

        sb.append("--------------------------------\n");
        sb.append(String.format("TOTAL: $%.2f%n", getTotal()));//get the total in the a nice format
        sb.append("================================\n");
        return sb.toString();//return string builder
    }
}