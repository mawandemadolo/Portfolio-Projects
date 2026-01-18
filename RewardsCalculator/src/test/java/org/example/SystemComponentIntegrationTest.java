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
import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests focusing on component interactions
 * Tests how FileManager, Customer, Transaction, and RewardsCalculator work together
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
class SystemComponentIntegrationTest {

    private Path testInputFile;
    private Path testOutputFile;

    @BeforeEach
    void setUp(@TempDir Path tempDir) throws IOException {
        testInputFile = tempDir.resolve("input.csv");
        testOutputFile = tempDir.resolve("report.txt");
        
        String csvData = "70,Barrett,70,4559\n96,Bradshaw,96,9788";
        Files.writeString(testInputFile, csvData);
    }

    @Test
    void testFileManagerToCustomerIntegration() throws IOException {
        // Test FileManager creates Customer objects correctly
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        
        assertEquals(2, customers.size());
        
        Customer customer1 = customers.get(0);
        assertEquals(70, customer1.getFleetNumber());
        assertEquals(4559, customer1.getRewardsPoints());
        assertEquals(0, customer1.getTransactionCount());
        
        Customer customer2 = customers.get(1);
        assertEquals(96, customer2.getFleetNumber());
        assertEquals(9788, customer2.getRewardsPoints());
        assertEquals(0, customer2.getTransactionCount());
    }

    @Test
    void testTransactionToRewardsCalculatorIntegration() {
        // Test Transaction and RewardsCalculator work together
        Transaction transaction1 = new Transaction(10.5);
        int points1 = RewardsCalculator.calculatePoints(transaction1.getGallons());
        assertEquals(77, points1); // 11 gallons * 7 points
        
        Transaction transaction2 = new Transaction(15.2);
        int points2 = RewardsCalculator.calculatePoints(transaction2.getGallons());
        assertEquals(105, points2); // 15 gallons * 7 points
        
        Transaction transaction3 = new Transaction(0.4);
        int points3 = RewardsCalculator.calculatePoints(transaction3.getGallons());
        assertEquals(0, points3); // 0 gallons * 7 points
    }

    @Test
    void testCustomerToFileManagerIntegration() throws IOException {
        // Load customers, modify them, then save
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        
        // Modify customer data
        Customer customer1 = customers.get(0);
        customer1.addRewardsPoints(100);
        customer1.incrementTransactionCount();
        
        Customer customer2 = customers.get(1);
        customer2.addRewardsPoints(200);
        customer2.incrementTransactionCount();
        customer2.incrementTransactionCount();
        
        // Save modified data
        FileManager.writeReport(customers, testOutputFile.toString());
        
        // Verify saved data
        String reportContent = Files.readString(testOutputFile);
        assertTrue(reportContent.contains("70,4659,1")); // 4559 + 100, 1 transaction
        assertTrue(reportContent.contains("96,9988,2")); // 9788 + 200, 2 transactions
    }

    @Test
    void testFullComponentChainIntegration() throws IOException {
        // Test complete chain: FileManager -> Customer -> Transaction -> RewardsCalculator -> FileManager
        
        // 1. Load data via FileManager
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        Map<Integer, Customer> customerMap = new HashMap<>();
        for (Customer customer : customers) {
            customerMap.put(customer.getFleetNumber(), customer);
        }
        
        // 2. Create Transaction objects
        Transaction tx1 = new Transaction(12.3);
        Transaction tx2 = new Transaction(8.7);
        Transaction tx3 = new Transaction(15.1);
        
        // 3. Calculate points via RewardsCalculator
        int points1 = RewardsCalculator.calculatePoints(tx1.getGallons());
        int points2 = RewardsCalculator.calculatePoints(tx2.getGallons());
        int points3 = RewardsCalculator.calculatePoints(tx3.getGallons());
        
        assertEquals(84, points1);  // 12 * 7
        assertEquals(63, points2);  // 9 * 7
        assertEquals(105, points3); // 15 * 7
        
        // 4. Update Customer objects
        Customer customer70 = customerMap.get(70);
        customer70.addRewardsPoints(points1);
        customer70.incrementTransactionCount();
        customer70.addRewardsPoints(points3);
        customer70.incrementTransactionCount();
        
        Customer customer96 = customerMap.get(96);
        customer96.addRewardsPoints(points2);
        customer96.incrementTransactionCount();
        
        // 5. Save via FileManager
        FileManager.writeReport(customers, testOutputFile.toString());
        
        // 6. Verify complete integration
        String reportContent = Files.readString(testOutputFile);
        assertTrue(reportContent.contains("70,4748,2")); // 4559 + 84 + 105, 2 transactions
        assertTrue(reportContent.contains("96,9851,1")); // 9788 + 63, 1 transaction
    }

    @Test
    void testErrorHandlingIntegration() throws IOException {
        // Test how components handle edge cases together
        
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        Customer customer = customers.get(0);
        
        // Test zero gallons transaction
        Transaction zeroTx = new Transaction(0.0);
        int zeroPoints = RewardsCalculator.calculatePoints(zeroTx.getGallons());
        assertEquals(0, zeroPoints);
        
        customer.addRewardsPoints(zeroPoints);
        customer.incrementTransactionCount();
        
        // Test negative points (business scenario)
        customer.addRewardsPoints(-50);
        
        assertEquals(4509, customer.getRewardsPoints()); // 4559 + 0 - 50
        assertEquals(1, customer.getTransactionCount());
        
        // Verify persistence
        FileManager.writeReport(customers, testOutputFile.toString());
        String reportContent = Files.readString(testOutputFile);
        assertTrue(reportContent.contains("70,4509,1"));
    }

    @Test
    void testConcurrentTransactionProcessing() throws IOException {
        // Test processing multiple transactions in sequence
        List<Customer> customers = FileManager.readCustomersFromCSV(testInputFile.toString());
        Map<Integer, Customer> customerMap = new HashMap<>();
        for (Customer customer : customers) {
            customerMap.put(customer.getFleetNumber(), customer);
        }
        
        // Simulate rapid transaction processing
        double[] gallonAmounts = {5.5, 10.2, 7.8, 12.1, 3.9};
        Customer customer = customerMap.get(70);
        int totalExpectedPoints = 0;
        
        for (double gallons : gallonAmounts) {
            Transaction tx = new Transaction(gallons);
            int points = RewardsCalculator.calculatePoints(tx.getGallons());
            customer.addRewardsPoints(points);
            customer.incrementTransactionCount();
            totalExpectedPoints += points;
        }
        
        // Expected: 6*7 + 10*7 + 8*7 + 12*7 + 4*7 = 42 + 70 + 56 + 84 + 28 = 280
        assertEquals(280, totalExpectedPoints);
        assertEquals(4839, customer.getRewardsPoints()); // 4559 + 280
        assertEquals(5, customer.getTransactionCount());
        
        // Verify final state
        FileManager.writeReport(customers, testOutputFile.toString());
        String reportContent = Files.readString(testOutputFile);
        assertTrue(reportContent.contains("70,4839,5"));
    }

    @Test
    void testDataConsistencyAcrossComponents() throws IOException {
        // Test that data remains consistent as it flows through components
        
        List<Customer> originalCustomers = FileManager.readCustomersFromCSV(testInputFile.toString());
        
        // Process transactions
        Customer customer = originalCustomers.get(0);
        int originalPoints = customer.getRewardsPoints();
        int originalCount = customer.getTransactionCount();
        
        Transaction tx = new Transaction(14.6);
        int calculatedPoints = RewardsCalculator.calculatePoints(tx.getGallons());
        
        customer.addRewardsPoints(calculatedPoints);
        customer.incrementTransactionCount();
        
        // Verify consistency
        assertEquals(originalPoints + calculatedPoints, customer.getRewardsPoints());
        assertEquals(originalCount + 1, customer.getTransactionCount());
        assertEquals(105, calculatedPoints); // 15 * 7
        
        // Save and reload to test persistence consistency
        FileManager.writeReport(originalCustomers, testOutputFile.toString());
        
        String reportContent = Files.readString(testOutputFile);
        assertTrue(reportContent.contains("70," + (originalPoints + calculatedPoints) + ",1"));
        
        // Verify the exact values
        assertTrue(reportContent.contains("70,4664,1")); // 4559 + 105
    }
}