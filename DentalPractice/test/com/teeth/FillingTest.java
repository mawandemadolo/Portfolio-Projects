package com.teeth;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Filling class
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class FillingTest {
    
    /**
     * Tests that Filling constructor initializes correctly
     */
    @Test
    void testConstructor() {
        Filling filling = new Filling();
        assertNotNull(filling);
        assertTrue(filling instanceof Procedure);
    }
    
    /**
     * Tests that quote method executes without error
     */
    @Test
    void testQuote() {
        Filling filling = new Filling();
        assertDoesNotThrow(() -> filling.quote());
    }
    
    /**
     * Tests that schedule method executes without error
     */
    @Test
    void testSchedule() {
        Filling filling = new Filling();
        assertDoesNotThrow(() -> filling.schedule());
    }
    
    /**
     * Tests that bill method executes without error
     */
    @Test
    void testBill() {
        Filling filling = new Filling();
        assertDoesNotThrow(() -> filling.bill());
    }
}