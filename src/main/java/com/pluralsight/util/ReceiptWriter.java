package com.pluralsight.util;

import com.pluralsight.models.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    //receipt as a final so it can not be changed
    private static final String RECEIPTS_FOLDER = "receipts";

    //method to save receipt
    public boolean saveReceipt(Order order) {
        // make sure the receipts folder exists
        File folder = new File(RECEIPTS_FOLDER);//initialize the folder
        if (!folder.exists()) {//check if the folder does not exist, if it doesnt exist create one
            folder.mkdirs();
        }
        //store the file name by calling the method that will generate the file name as a date in a variable
        String fileName = buildFileName(order);
        File file = new File(folder, fileName);//create the new File with the desired Filename

        //try catch block to write to the file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(order.getReceiptText());//write to the file  what the method getReceiptTexts returns
            return true;
        } catch (IOException e) {//catch an error that might happen
            System.out.println("Error saving receipt: " + e.getMessage());
            return false;
        }
    }

    //method that builds a file name
    private String buildFileName(Order order) {
        //formatter to format the file name
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        return order.getOrderTime().format(fmt) + ".txt";//return the name of the file in a date like format
    }
}