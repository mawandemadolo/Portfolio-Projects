package com.teeth;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Cleaning class
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class CleaningTest {
    
    /**
     * Tests that Cleaning constructor initializes correctly
     */
    @Test
    void testConstructor() {
        Cleaning cleaning = new Cleaning();
        assertNotNull(cleaning);
        assertTrue(cleaning instanceof Procedure);
    }
    
    /**
     * Tests that quote method executes without error
     */
    @Test
    void testQuote() {
        Cleaning cleaning = new Cleaning();
        assertDoesNotThrow(() -> cleaning.quote());
    }
    
    /**
     * Tests that schedule method executes without error
     */
    @Test
    void testSchedule() {
        Cleaning cleaning = new Cleaning();
        assertDoesNotThrow(() -> cleaning.schedule());
    }
    
    /**
     * Tests that bill method executes without error
     */
    @Test
    void testBill() {
        Cleaning cleaning = new Cleaning();
        assertDoesNotThrow(() -> cleaning.bill());
    }
}
