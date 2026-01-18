package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.io.TempDir;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for the complete Rewards Points Calculator system
 * Tests end-to-end workflows simulating user interactions
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
class RewardsPointsCalculatorIntegrationTest {

    private Path testInputFile;
    private Path testOutputFile;

    @BeforeEach
    void setUp(@TempDir Path tempDir) throws IOException {
        testInputFile = tempDir.resolve("input.csv");
        testOutputFile = tempDir.resolve("report.txt");
        
        // Create test CSV data
        String csvData = "70,Barrett,70,4559\n96,Bradshaw,96,9788\n73,Charlton,62,9480";
        Files.writeString(testInputFile, csvData);
    }

    @Test
    void testCompleteWorkflowWithTransactions() throws IOException {
        // Load customers from CSV
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        assertEquals(3, customers.size());

        // Create customer lookup map
        java.util.Map<Integer, Customer> customerMap = new java.util.HashMap<>();
        for (Customer customer : customers) {
            customerMap.put(customer.getFleetNumber(), customer);
        }

        // Simulate transactions
        Customer customer1 = customerMap.get(70);
        assertNotNull(customer1);
        
        // Process first transaction
        Transaction transaction1 = new Transaction(10.5);
        int points1 = RewardsCalculator.calculatePoints(transaction1.getGallons());
        customer1.addRewardsPoints(points1);
        customer1.incrementTransactionCount();
        
        assertEquals(77, points1); // 11 gallons * 7 points (rounded)
        assertEquals(4636, customer1.getRewardsPoints()); // 4559 + 77
        assertEquals(1, customer1.getTransactionCount());

        // Process second transaction
        Customer customer2 = customerMap.get(96);
        Transaction transaction2 = new Transaction(15.2);
        int points2 = RewardsCalculator.calculatePoints(transaction2.getGallons());
        customer2.addRewardsPoints(points2);
        customer2.incrementTransactionCount();
        
        assertEquals(105, points2); // 15 gallons * 7 points (rounded)
        assertEquals(9893, customer2.getRewardsPoints()); // 9788 + 105

        // Generate report
        FileManager.writeReport(customers, testOutputFile.toString());
        
        // Verify report content
        String reportContent = Files.readString(testOutputFile);
        assertTrue(reportContent.contains("70,4636,1"));
        assertTrue(reportContent.contains("96,9893,1"));
        assertTrue(reportContent.contains("62,9480,0"));
    }

    @Test
    void testEndToEndWorkflowWithMultipleTransactions() throws IOException {
        // Load and setup
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        java.util.Map<Integer, Customer> customerMap = new java.util.HashMap<>();
        for (Customer customer : customers) {
            customerMap.put(customer.getFleetNumber(), customer);
        }

        // Simulate multiple transactions for same customer
        Customer customer = customerMap.get(70);
        
        // Transaction 1: 5.3 gallons
        Transaction tx1 = new Transaction(5.3);
        int points1 = RewardsCalculator.calculatePoints(tx1.getGallons());
        customer.addRewardsPoints(points1);
        customer.incrementTransactionCount();
        
        // Transaction 2: 12.7 gallons
        Transaction tx2 = new Transaction(12.7);
        int points2 = RewardsCalculator.calculatePoints(tx2.getGallons());
        customer.addRewardsPoints(points2);
        customer.incrementTransactionCount();
        
        // Verify accumulated results
        assertEquals(35 + 91, points1 + points2); // 5*7 + 13*7
        assertEquals(4559 + 126, customer.getRewardsPoints());
        assertEquals(2, customer.getTransactionCount());

        // Generate and verify report
        FileManager.writeReport(customers, testOutputFile.toString());
        String reportContent = Files.readString(testOutputFile);
        assertTrue(reportContent.contains("70,4685,2"));
    }

    @Test
    void testWorkflowWithInvalidFleetNumber() throws IOException {
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        java.util.Map<Integer, Customer> customerMap = new java.util.HashMap<>();
        for (Customer customer : customers) {
            customerMap.put(customer.getFleetNumber(), customer);
        }

        // Try to find non-existent customer
        Customer invalidCustomer = customerMap.get(999);
        assertNull(invalidCustomer);
        
        // Verify original customers unchanged
        assertEquals(3, customers.size());
        assertEquals(4559, customerMap.get(70).getRewardsPoints());
    }

    @Test
    void testWorkflowWithZeroGallons() throws IOException {
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        java.util.Map<Integer, Customer> customerMap = new java.util.HashMap<>();
        for (Customer customer : customers) {
            customerMap.put(customer.getFleetNumber(), customer);
        }

        Customer customer = customerMap.get(70);
        Transaction zeroTransaction = new Transaction(0.0);
        int points = RewardsCalculator.calculatePoints(zeroTransaction.getGallons());
        
        assertEquals(0, points);
        
        customer.addRewardsPoints(points);
        customer.incrementTransactionCount();
        
        assertEquals(4559, customer.getRewardsPoints()); // No change
        assertEquals(1, customer.getTransactionCount()); // Count still increments
    }

    @Test
    void testCompleteSystemWithRoundingEdgeCases() throws IOException {
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        java.util.Map<Integer, Customer> customerMap = new java.util.HashMap<>();
        for (Customer customer : customers) {
            customerMap.put(customer.getFleetNumber(), customer);
        }

        Customer customer = customerMap.get(96);
        
        // Test rounding edge cases
        Transaction tx1 = new Transaction(10.4); // Should round to 10
        Transaction tx2 = new Transaction(10.5); // Should round to 11
        Transaction tx3 = new Transaction(10.6); // Should round to 11
        
        int points1 = RewardsCalculator.calculatePoints(tx1.getGallons());
        int points2 = RewardsCalculator.calculatePoints(tx2.getGallons());
        int points3 = RewardsCalculator.calculatePoints(tx3.getGallons());
        
        assertEquals(70, points1); // 10 * 7
        assertEquals(77, points2); // 11 * 7
        assertEquals(77, points3); // 11 * 7
        
        customer.addRewardsPoints(points1 + points2 + points3);
        customer.incrementTransactionCount();
        customer.incrementTransactionCount();
        customer.incrementTransactionCount();
        
        assertEquals(9788 + 224, customer.getRewardsPoints());
        assertEquals(3, customer.getTransactionCount());
    }

    @Test
    void testFileIntegrationWithEmptyInput(@TempDir Path tempDir) throws IOException {
        Path emptyFile = tempDir.resolve("empty.csv");
        Files.writeString(emptyFile, "");
        
        List<Customer> customers = FileManager.readCustomersFromCSV(emptyFile.toString());
        assertEquals(0, customers.size());
        
        Path reportFile = tempDir.resolve("empty_report.txt");
        FileManager.writeReport(customers, reportFile.toString());
        
        String reportContent = Files.readString(reportFile);
        assertEquals("", reportContent);
    }

    @Test
    void testSystemIntegrationWithInvalidCSVData(@TempDir Path tempDir) throws IOException {
        Path invalidFile = tempDir.resolve("invalid.csv");
        String invalidData = "70,Barrett,70\n96,Bradshaw,96,9788,extra\n73,Charlton,62,9480";
        Files.writeString(invalidFile, invalidData);
        
        List<Customer> customers = FileManager.readCustomersFromCSV(invalidFile.toString());
        assertEquals(1, customers.size()); // Only valid record loaded
        assertEquals(62, customers.get(0).getFleetNumber());
    }
}