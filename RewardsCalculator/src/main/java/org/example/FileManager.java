package org.example;

import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages file operations for reading CSV input and writing text reports
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class FileManager {

    /**
     * Reads customer data from a CSV file
     * 
     * @param filename The CSV file to read
     * @returns List of Customer objects
     * @throws IOException If file reading fails
     */
    public static List<Customer> readCustomersFromCSV(String filename) throws IOException {
        validateFilePath(filename);
        List<Customer> customerList = new ArrayList<>();
        
        try (BufferedReader csvReader = new BufferedReader(new FileReader(filename))) {
            String csvLine;
            while ((csvLine = csvReader.readLine()) != null) {
                Customer customer = parseCustomerFromCsvLine(csvLine);
                if (customer != null) {
                    customerList.add(customer);
                }
            }
        }
        
        return customerList;
    }

    private static Customer parseCustomerFromCsvLine(String csvLine) {
        String[] csvFields = csvLine.split(",");
        if (isValidCustomerRecord(csvFields)) {
            int fleetNumber = extractFleetNumber(csvFields);
            int initialPoints = extractRewardsPoints(csvFields);
            return new Customer(fleetNumber, initialPoints);
        }
        return null;
    }

    private static boolean isValidCustomerRecord(String[] csvFields) {
        return csvFields.length == 4;
    }

    private static int extractFleetNumber(String[] csvFields) {
        return Integer.parseInt(csvFields[2].trim());
    }

    private static int extractRewardsPoints(String[] csvFields) {
        return Integer.parseInt(csvFields[3].trim());
    }

    /**
     * Writes customer report to a text file
     * 
     * @param customerList List of customers to write
     * @param filename Output filename
     * @throws IOException If file writing fails
     */
    public static void writeReport(List<Customer> customerList, String filename) throws IOException {
        validateFilePath(filename);
        try (PrintWriter reportWriter = new PrintWriter(new FileWriter(filename))) {
            for (Customer customer : customerList) {
                writeCustomerReportLine(reportWriter, customer);
            }
        }
    }

    private static void writeCustomerReportLine(PrintWriter reportWriter, Customer customer) {
        reportWriter.printf("%d,%d,%d%n", 
            customer.getFleetNumber(),
            customer.getRewardsPoints(),
            customer.getTransactionCount());
    }

    private static void validateFilePath(String filename) throws IOException {
        if (filename == null || filename.trim().isEmpty()) {
            throw new IOException("Filename cannot be null or empty");
        }
        
        Path path = Paths.get(filename).normalize();
        if (path.toString().contains("..")) {
            throw new IOException("Invalid file path: path traversal not allowed");
        }
    }
}