package com.pluralsight.tacoboutit.data;

import com.pluralsight.tacoboutit.model.MenuItem;
import com.pluralsight.tacoboutit.model.Order;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public static void saveReceipt(Order order) {

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String fileName = now.format(formatter) + ".txt";
        String filePath = "receipts/" + fileName;

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));
            writer.write("Taco-bout-it Receipt");
            writer.newLine();
            writer.write("Date: " + now.format(formatter));
            writer.newLine();

            for (MenuItem item : order.getItems()) {
                writer.write(item.getReceipt() + " - $" + String.format("%.2f", item.getPrice()));
                writer.newLine();
            }
            writer.write("Total: $" + String.format("%.2f", order.getTotal()));
            writer.newLine();

            writer.close();
        } catch (IOException e) {
            System.out.println("Could not save receipt: " + e.getMessage());
        }
    }
}
