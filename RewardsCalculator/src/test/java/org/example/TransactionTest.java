package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Transaction class
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
class TransactionTest {

    @Test
    void testTransactionCreation() {
        Transaction transaction = new Transaction(10.5);
        assertEquals(10.5, transaction.getGallons());
    }

    @Test
    void testGetGallons() {
        Transaction transaction = new Transaction(15.75);
        assertEquals(15.75, transaction.getGallons());
    }

    @Test
    void testZeroGallons() {
        Transaction transaction = new Transaction(0.0);
        assertEquals(0.0, transaction.getGallons());
    }

    @Test
    void testNegativeGallons() {
        Transaction transaction = new Transaction(-5.0);
        assertEquals(-5.0, transaction.getGallons());
    }
}