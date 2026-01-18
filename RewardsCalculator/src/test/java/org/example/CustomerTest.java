package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Customer class
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
class CustomerTest {

    @Test
    void testCustomerCreation() {
        Customer customer = new Customer(70, 4559);
        assertEquals(70, customer.getFleetNumber());
        assertEquals(4559, customer.getRewardsPoints());
        assertEquals(0, customer.getTransactionCount());
    }

    @Test
    void testGetFleetNumber() {
        Customer customer = new Customer(123, 1000);
        assertEquals(123, customer.getFleetNumber());
    }

    @Test
    void testGetRewardsPoints() {
        Customer customer = new Customer(96, 9788);
        assertEquals(9788, customer.getRewardsPoints());
    }

    @Test
    void testGetTransactionCount() {
        Customer customer = new Customer(88, 6136);
        assertEquals(0, customer.getTransactionCount());
    }

    @Test
    void testAddRewardsPoints() {
        Customer customer = new Customer(96, 9788);
        customer.addRewardsPoints(70);
        assertEquals(9858, customer.getRewardsPoints());
    }

    @Test
    void testAddNegativeRewardsPoints() {
        Customer customer = new Customer(96, 1000);
        customer.addRewardsPoints(-100);
        assertEquals(900, customer.getRewardsPoints());
    }

    @Test
    void testIncrementTransactionCount() {
        Customer customer = new Customer(88, 6136);
        customer.incrementTransactionCount();
        customer.incrementTransactionCount();
        assertEquals(2, customer.getTransactionCount());
    }

    @Test
    void testMultipleOperations() {
        Customer customer = new Customer(50, 500);
        customer.addRewardsPoints(100);
        customer.incrementTransactionCount();
        customer.addRewardsPoints(50);
        customer.incrementTransactionCount();
        
        assertEquals(50, customer.getFleetNumber());
        assertEquals(650, customer.getRewardsPoints());
        assertEquals(2, customer.getTransactionCount());
    }
}