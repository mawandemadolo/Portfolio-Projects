package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for FileManager class
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
class FileManagerTest {

    @Test
    void testReadCustomersFromCSV(@TempDir Path tempDir) throws IOException {
        Path csvFile = tempDir.resolve("test.csv");
        Files.writeString(csvFile, "70,Barrett,70,4559\n96,Bradshaw,96,9788");
        
        List<Customer> customers = FileManager.readCustomersFromCSV(csvFile.toString());
        
        assertEquals(2, customers.size());
        assertEquals(70, customers.get(0).getFleetNumber());
        assertEquals(4559, customers.get(0).getRewardsPoints());
    }

    @Test
    void testReadCustomersFromCSVInvalidRecord(@TempDir Path tempDir) throws IOException {
        Path csvFile = tempDir.resolve("test.csv");
        Files.writeString(csvFile, "70,Barrett,70\n96,Bradshaw,96,9788");
        
        List<Customer> customers = FileManager.readCustomersFromCSV(csvFile.toString());
        
        assertEquals(1, customers.size());
        assertEquals(96, customers.get(0).getFleetNumber());
    }

    @Test
    void testReadCustomersFromCSVEmpty(@TempDir Path tempDir) throws IOException {
        Path csvFile = tempDir.resolve("empty.csv");
        Files.writeString(csvFile, "");
        
        List<Customer> customers = FileManager.readCustomersFromCSV(csvFile.toString());
        
        assertEquals(0, customers.size());
    }

    @Test
    void testWriteReport(@TempDir Path tempDir) throws IOException {
        List<Customer> customers = List.of(new Customer(70, 4559));
        Path reportFile = tempDir.resolve("report.txt");
        
        FileManager.writeReport(customers, reportFile.toString());
        
        String content = Files.readString(reportFile);
        assertEquals("70,4559,0\n", content);
    }

    @Test
    void testWriteReportMultipleCustomers(@TempDir Path tempDir) throws IOException {
        Customer customer1 = new Customer(70, 4559);
        customer1.addRewardsPoints(100);
        customer1.incrementTransactionCount();
        
        Customer customer2 = new Customer(96, 9788);
        
        List<Customer> customers = List.of(customer1, customer2);
        Path reportFile = tempDir.resolve("report.txt");
        
        FileManager.writeReport(customers, reportFile.toString());
        
        String content = Files.readString(reportFile);
        assertEquals("70,4659,1\n96,9788,0\n", content);
    }

    @Test
    void testValidateFilePathNull() {
        assertThrows(IOException.class, () -> {
            FileManager.readCustomersFromCSV(null);
        });
    }

    @Test
    void testValidateFilePathTraversal(@TempDir Path tempDir) {
        assertThrows(IOException.class, () -> {
            FileManager.readCustomersFromCSV("../test.csv");
        });
    }
}