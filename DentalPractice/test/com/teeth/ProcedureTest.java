package com.teeth;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Procedure abstract class functionality
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class ProcedureTest {
    
    /**
     * Tests that orderSupplies method works for all procedures
     */
    @Test
    void testOrderSupplies() {
        Cleaning cleaning = new Cleaning();
        Filling filling = new Filling();
        RootCanal rootCanal = new RootCanal();
        
        assertDoesNotThrow(() -> cleaning.orderSupplies());
        assertDoesNotThrow(() -> filling.orderSupplies());
        assertDoesNotThrow(() -> rootCanal.orderSupplies());
    }
    
    /**
     * Tests that all procedures implement required methods
     */
    @Test
    void testPolymorphism() {
        Procedure[] procedures = {
            new Cleaning(),
            new Filling(),
            new RootCanal()
        };
        
        for (Procedure procedure : procedures) {
            assertDoesNotThrow(() -> procedure.quote());
            assertDoesNotThrow(() -> procedure.schedule());
            assertDoesNotThrow(() -> procedure.bill());
            assertDoesNotThrow(() -> procedure.orderSupplies());
        }
    }
    
    /**
     * Tests that all procedures are instances of Procedure
     */
    @Test
    void testInheritance() {
        assertTrue(new Cleaning() instanceof Procedure);
        assertTrue(new Filling() instanceof Procedure);
        assertTrue(new RootCanal() instanceof Procedure);
    }
}