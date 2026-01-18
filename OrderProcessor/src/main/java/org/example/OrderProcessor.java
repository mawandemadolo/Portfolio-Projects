package org.example;

import java.io.*;
import java.util.*;

/**
 * Customer Order Processing System
 * 
 * This exercise practices file input/output operations in a real-world scenario.
 * You are building a system that manages customer orders for an e-commerce company.
 * 
 * Learning Objectives:
 * - Read data from an existing file
 * - Create and write to a new file
 * - Replace file contents completely
 * - Append new data to an existing file
 */
public class OrderProcessor {
    
    private static final String ORDERS_FILE = "orders.txt";
    private static final String PROCESSED_ORDERS_FILE = "processed_orders.txt";
    private static final String SUMMARY_FILE = "order_summary.txt";
    private static final String LOG_FILE = "order_log.txt";
    
    /**
     * Method 1: Read customer orders from a file
     * 
     * TODO: Write code to read from the ORDERS_FILE
     * - Store each line from the file as one string and add that string to the ArrayList,
     * - identically as how it appears in the file. Do not break apart each line here.
     * - Handle exceptions appropriately
     */
    public List<String> readOrders() {
        List<String> orders = new ArrayList<>();
        
        // YOUR CODE HERE
        try (BufferedReader reader = new BufferedReader(new FileReader(ORDERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                orders.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return orders;
    }
    
    /**
     * Method 2: Create a new file and write processed orders
     * 
     * TODO: Write code to create the PROCESSED_ORDERS_FILE for output
     * - Write each processed order number on a new line.
     * - Add a timestamp header at the beginning of each line
     * - Handle exceptions appropriately
     */
    public void writeProcessedOrders(List<String> processedOrders) {
        // YOUR CODE HERE
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PROCESSED_ORDERS_FILE))) {
            for (String order : processedOrders) {
                writer.write(new Date().toString() + " " + order);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Method 3: Replace the summary file with new contents
     * 
     * TODO: Write code to replace the SUMMARY_FILE with new contents, if it exists
     * - Write the summary statistics to the file
     * - Include: Timestamp, total orders, total revenue, and average order value
     * - Handle exceptions appropriately
     */
    public void replaceSummaryFile(int totalOrders, double totalRevenue) {
        // YOUR CODE HERE
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SUMMARY_FILE))) {
            writer.write("Timestamp: " + new Date().toString());
            writer.newLine();
            writer.write("Total Orders: " + totalOrders);
            writer.newLine();
            writer.write("Total Revenue: " + totalRevenue);
            writer.newLine();
            writer.write("Average Order Value: " + (totalOrders > 0 ? totalRevenue / totalOrders : 0));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Method 4: Append log entries to the existing log file
     * 
     * TODO: Write code to append to the LOG_FILE, do not overwrite previous entries.
     * - Add a timestamp with each log entry followed by
     * - the log message that was passed in to the method.
     * - each entry should be shown in its own line within the file.
     * - Handle exceptions appropriately
     */
    public void appendToLog(String logMessage) {
        // YOUR CODE HERE
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
            writer.write(new Date().toString() + " " + logMessage);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Helper method to process a raw order string
     */
    private String processOrder(String rawOrder) {
        return "PROCESSED: " + rawOrder + " [Status: Confirmed]";
    }
    
    /**
     * Main method to demonstrate the order processing workflow
     * ---------MAKE NO CHANGES BELOW THIS LINE----------
     */
    public static void main(String[] args) {
        OrderProcessor processor = new OrderProcessor();
        
        // Step 1: Read orders from file
        System.out.println("\n\nReading orders from file...");
        List<String> orders = processor.readOrders();
        System.out.println("Read " + orders.size() + " orders.");
        
        // Step 2: Process orders and write to new file
        System.out.println("\n\nProcessing orders...");
        List<String> processedOrders = new ArrayList<>();
        double totalRevenue = 0.0;
        for (String order : orders) {
            processedOrders.add(processor.processOrder(order));
            // Extract revenue (simplified - assumes format "OrderID,CustomerName,Amount")
            String[] parts = order.split(",");
            if (parts.length >= 3) {
                try {
                    totalRevenue += Double.parseDouble(parts[2].trim());
                } catch (NumberFormatException e) {
                    System.err.println("Invalid amount in order: " + order);
                }
            }
        }
        processor.writeProcessedOrders(processedOrders);
        System.out.println("Processed orders written to file.");
        
        // Step 3: Replace summary file with new statistics
        System.out.println("Generating order summary...");
        processor.replaceSummaryFile(orders.size(), totalRevenue);
        System.out.println("Summary file updated.");
        
        // Step 4: Append to log file
        System.out.println("Logging activity...");
        processor.appendToLog("Order processing completed successfully.");
        processor.appendToLog("Total orders processed: " + orders.size());
        System.out.println("Log entries added.");
        
        System.out.println("\n\nOrder processing workflow complete!");
    }
}

