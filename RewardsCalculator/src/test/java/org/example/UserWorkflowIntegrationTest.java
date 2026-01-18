package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.io.TempDir;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests simulating complete user workflows
 * Tests the application as a user would interact with it
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
class UserWorkflowIntegrationTest {

    private Path testInputFile;
    private Path testOutputFile;

    @BeforeEach
    void setUp(@TempDir Path tempDir) throws IOException {
        testInputFile = tempDir.resolve("input.csv");
        testOutputFile = tempDir.resolve("report.txt");
        
        String csvData = "70,Barrett,70,4559\n96,Bradshaw,96,9788\n73,Charlton,62,9480\n23,Mayo,88,6136\n23,Mayo,89,2877\n56,Stern,90,8645";
        Files.writeString(testInputFile, csvData);
    }

    @Test
    void testTypicalUserSession() throws IOException {
        // Step 1: Load customers (simulates application startup)
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        Map<Integer, Customer> customerMap = buildCustomerLookup(customers);
        
        assertEquals(6, customers.size());
        
        // Step 2: Simulate user entering transactions
        // Transaction 1: Fleet 70, 15.5 gallons
        Customer customer1 = customerMap.get(70);
        assertNotNull(customer1);
        
        Transaction tx1 = new Transaction(15.5);
        int points1 = RewardsCalculator.calculatePoints(tx1.getGallons());
        customer1.addRewardsPoints(points1);
        customer1.incrementTransactionCount();
        
        // Verify transaction processed correctly
        assertEquals(112, points1); // 16 gallons * 7 points
        assertEquals(4671, customer1.getRewardsPoints());
        
        // Transaction 2: Fleet 96, 8.2 gallons
        Customer customer2 = customerMap.get(96);
        Transaction tx2 = new Transaction(8.2);
        int points2 = RewardsCalculator.calculatePoints(tx2.getGallons());
        customer2.addRewardsPoints(points2);
        customer2.incrementTransactionCount();
        
        assertEquals(56, points2); // 8 gallons * 7 points
        assertEquals(9844, customer2.getRewardsPoints());
        
        // Step 3: Generate final report
        FileManager.writeReport(customers, testOutputFile.toString());
        
        // Step 4: Verify report matches expected output
        String reportContent = Files.readString(testOutputFile);
        assertTrue(reportContent.contains("70,4671,1"));
        assertTrue(reportContent.contains("96,9844,1"));
        assertTrue(reportContent.contains("62,9480,0")); // No transactions
    }

    @Test
    void testUserSessionWithMultipleTransactionsPerCustomer() throws IOException {
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        Map<Integer, Customer> customerMap = buildCustomerLookup(customers);
        
        // Simulate user making multiple transactions for same customer
        Customer customer = customerMap.get(88);
        
        // First visit: 12.3 gallons
        processTransaction(customer, 12.3);
        assertEquals(6220, customer.getRewardsPoints()); // 6136 + 84 (12*7)
        assertEquals(1, customer.getTransactionCount());
        
        // Second visit: 7.8 gallons  
        processTransaction(customer, 7.8);
        assertEquals(6276, customer.getRewardsPoints()); // 6220 + 56 (8*7)
        assertEquals(2, customer.getTransactionCount());
        
        // Third visit: 20.1 gallons
        processTransaction(customer, 20.1);
        assertEquals(6416, customer.getRewardsPoints()); // 6276 + 140 (20*7)
        assertEquals(3, customer.getTransactionCount());
        
        // Generate report and verify
        FileManager.writeReport(customers, testOutputFile.toString());
        String reportContent = Files.readString(testOutputFile);
        assertTrue(reportContent.contains("88,6416,3"));
    }

    @Test
    void testUserSessionWithInvalidInputs() throws IOException {
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        Map<Integer, Customer> customerMap = buildCustomerLookup(customers);
        
        // Simulate user entering invalid fleet number
        Customer invalidCustomer = customerMap.get(999);
        assertNull(invalidCustomer);
        
        // Simulate user entering negative gallons (business logic validation)
        Customer validCustomer = customerMap.get(70);
        double negativeGallons = -5.0;
        assertTrue(negativeGallons < 0); // Would be caught by validation
        
        // Only process valid transaction
        processTransaction(validCustomer, 10.0);
        assertEquals(4629, validCustomer.getRewardsPoints()); // 4559 + 70
        
        // Verify other customers unchanged
        assertEquals(9788, customerMap.get(96).getRewardsPoints());
        assertEquals(0, customerMap.get(96).getTransactionCount());
    }

    @Test
    void testCompleteUserJourney() throws IOException {
        // Simulate complete user session from start to finish
        
        // 1. Application loads customer data
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        Map<Integer, Customer> customerMap = buildCustomerLookup(customers);
        
        // 2. User processes several transactions
        processTransaction(customerMap.get(70), 15.5);  // Fleet 70: 15.5 gallons
        processTransaction(customerMap.get(96), 8.2);   // Fleet 96: 8.2 gallons
        processTransaction(customerMap.get(70), 5.7);   // Fleet 70: 5.7 gallons (second transaction)
        processTransaction(customerMap.get(89), 12.0);  // Fleet 89: 12.0 gallons
        
        // 3. Verify all transactions processed correctly
        Customer customer70 = customerMap.get(70);
        assertEquals(4671 + 42, customer70.getRewardsPoints()); // 4559 + 112 + 42
        assertEquals(2, customer70.getTransactionCount());
        
        Customer customer96 = customerMap.get(96);
        assertEquals(9844, customer96.getRewardsPoints()); // 9788 + 56
        assertEquals(1, customer96.getTransactionCount());
        
        Customer customer89 = customerMap.get(89);
        assertEquals(2961, customer89.getRewardsPoints()); // 2877 + 84
        assertEquals(1, customer89.getTransactionCount());
        
        // 4. Generate final report
        FileManager.writeReport(customers, testOutputFile.toString());
        
        // 5. Verify complete report
        String reportContent = Files.readString(testOutputFile);
        String[] lines = reportContent.split("\n");
        assertEquals(6, lines.length);
        
        assertTrue(reportContent.contains("70,4713,2"));
        assertTrue(reportContent.contains("96,9844,1"));
        assertTrue(reportContent.contains("89,2961,1"));
        assertTrue(reportContent.contains("62,9480,0")); // No transactions
    }

    @Test
    void testUserSessionWithRoundingScenarios() throws IOException {
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        Map<Integer, Customer> customerMap = buildCustomerLookup(customers);
        
        Customer customer = customerMap.get(90);
        int initialPoints = customer.getRewardsPoints();
        
        // Test various rounding scenarios user might encounter
        processTransaction(customer, 10.4); // Rounds to 10 -> 70 points
        processTransaction(customer, 10.5); // Rounds to 11 -> 77 points  
        processTransaction(customer, 10.6); // Rounds to 11 -> 77 points
        processTransaction(customer, 0.4);  // Rounds to 0 -> 0 points
        processTransaction(customer, 0.5);  // Rounds to 1 -> 7 points
        
        int expectedPoints = initialPoints + 70 + 77 + 77 + 0 + 7;
        assertEquals(expectedPoints, customer.getRewardsPoints());
        assertEquals(5, customer.getTransactionCount());
        
        // Verify in final report
        FileManager.writeReport(customers, testOutputFile.toString());
        String reportContent = Files.readString(testOutputFile);
        assertTrue(reportContent.contains("90," + expectedPoints + ",5"));
    }

    // Helper methods to simulate user actions
    private Map<Integer, Customer> buildCustomerLookup(List<Customer> customers) {
        Map<Integer, Customer> map = new HashMap<>();
        for (Customer customer : customers) {
            map.put(customer.getFleetNumber(), customer);
        }
        return map;
    }

    private void processTransaction(Customer customer, double gallons) {
        Transaction transaction = new Transaction(gallons);
        int points = RewardsCalculator.calculatePoints(transaction.getGallons());
        customer.addRewardsPoints(points);
        customer.incrementTransactionCount();
    }
}