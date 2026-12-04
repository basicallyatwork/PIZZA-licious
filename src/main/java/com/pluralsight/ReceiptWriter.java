package com.pluralsight;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// saves the receipt as a text file when they confirm the order
public class ReceiptWriter {

    public void saveReceipt(Order order) {
        LocalDateTime now = LocalDateTime.now();

        // file gets named by the date and time, like 20261204-085412.txt
        DateTimeFormatter fileFormat = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String fileName = "receipts/" + now.format(fileFormat) + ".txt";

        // makes the receipts folder if its not there yet
        File folder = new File("receipts");
        if (!folder.exists()) {
            folder.mkdir();
        }

        // easier to read time for the top of the receipt
        DateTimeFormatter displayFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
            writer.write("PIZZA-licious\n");
            writer.write("Order placed: " + now.format(displayFormat) + "\n");
            writer.write("----------------------------------------\n");
            writer.write(order.getOrderDetails());   // same text they saw at checkout
            writer.close();
            System.out.println("Receipt saved to " + fileName);
        } catch (IOException e) {
            // if something goes wrong saving, dont crash, just tell them
            System.out.println("Could not save the receipt: " + e.getMessage());
        }
    }
}