package com.teeth;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Unit tests for the RootCanal class
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class RootCanalTest {
    
    private ByteArrayOutputStream output;
    private PrintStream originalOut;
    
    @BeforeEach
    void setUp() {
        output = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(output));
    }
    
    /**
     * Tests that quote displays correct cost
     */
    @Test
    void testQuote() {
        RootCanal rootCanal = new RootCanal();
        rootCanal.quote();
        assertEquals("A Root Canal will be $450.99", output.toString().trim());
    }
    
    /**
     * Tests that schedule displays correct message
     */
    @Test
    void testSchedule() {
        RootCanal rootCanal = new RootCanal();
        rootCanal.schedule();
        assertTrue(output.toString().contains("The next available date is"));
    }
    
    /**
     * Tests that schedulePeriodontist displays correct message
     */
    @Test
    void testSchedulePeriodontist() {
        RootCanal rootCanal = new RootCanal();
        rootCanal.schedulePeriodontist();
        assertEquals("The Periodonist is scheduled.", output.toString().trim());
    }
    
    /**
     * Tests that bill displays correct deductible
     */
    @Test
    void testBill() {
        RootCanal rootCanal = new RootCanal();
        rootCanal.bill();
        assertEquals("Your insurance has been charged and your deductible is $450.99", output.toString().trim());
    }
    
    void tearDown() {
        System.setOut(originalOut);
    }
}