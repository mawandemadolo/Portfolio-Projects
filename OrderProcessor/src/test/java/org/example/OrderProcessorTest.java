package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.io.*;
import java.nio.file.*;
import java.util.*;

class OrderProcessorTest {
    
    private OrderProcessor processor;
    
    @BeforeEach
    void setUp() {
        processor = new OrderProcessor();
    }
    
    @Test
    void testReadOrders() throws IOException {
        Files.write(Paths.get("orders.txt"), "ORD001,John,100.0\nORD002,Jane,200.0".getBytes());
        List<String> orders = processor.readOrders();
        assertEquals(2, orders.size());
        assertEquals("ORD001,John,100.0", orders.get(0));
    }
    
    @Test
    void testWriteProcessedOrders() throws IOException {
        processor.writeProcessedOrders(Arrays.asList("Order1", "Order2"));
        assertTrue(Files.exists(Paths.get("processed_orders.txt")));
    }
    
    @Test
    void testReplaceSummaryFile() throws IOException {
        processor.replaceSummaryFile(5, 500.0);
        String content = Files.readString(Paths.get("order_summary.txt"));
        assertTrue(content.contains("Total Orders: 5"));
        assertTrue(content.contains("Total Revenue: 500.0"));
    }
    
    @Test
    void testAppendToLog() throws IOException {
        processor.appendToLog("Test message");
        String content = Files.readString(Paths.get("order_log.txt"));
        assertTrue(content.contains("Test message"));
    }
}