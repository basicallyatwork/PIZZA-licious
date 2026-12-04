package com.pluralsight;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public void saveReceipt(Order order) {
        LocalDateTime now = LocalDateTime.now();

        // File name like 20230329-121523.txt
        DateTimeFormatter fileFormat = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String fileName = "receipts/" + now.format(fileFormat) + ".txt";

        // Make the receipts folder if it isn't there yet
        File folder = new File("receipts");
        if (!folder.exists()) {
            folder.mkdir();
        }

        DateTimeFormatter displayFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
            writer.write("PIZZA-licious\n");
            writer.write("Order placed: " + now.format(displayFormat) + "\n");
            writer.write("----------------------------------------\n");
            writer.write(order.getOrderDetails());
            writer.close();
            System.out.println("Receipt saved to " + fileName);
        } catch (IOException e) {
            System.out.println("Could not save the receipt: " + e.getMessage());
        }
    }
}