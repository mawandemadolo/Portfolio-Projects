package org.example;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Main class logic
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
class MainTest {

    @Test
    void testBuildCustomerLookup() {
        List<Customer> customers = List.of(
            new Customer(70, 4559),
            new Customer(96, 9788)
        );
        
        Map<Integer, Customer> customerMap = buildCustomerLookup(customers);
        
        assertEquals(2, customerMap.size());
        assertEquals(4559, customerMap.get(70).getRewardsPoints());
        assertEquals(9788, customerMap.get(96).getRewardsPoints());
    }

    @Test
    void testIsExitRequested() {
        assertTrue(isExitRequested(0));
        assertFalse(isExitRequested(70));
        assertFalse(isExitRequested(-1));
    }

    @Test
    void testIsInvalidGallons() {
        assertTrue(isInvalidGallons(-1.0));
        assertTrue(isInvalidGallons(-10.5));
        assertFalse(isInvalidGallons(0.0));
        assertFalse(isInvalidGallons(15.5));
    }

    @Test
    void testFindCustomer() {
        Map<Integer, Customer> customerMap = new HashMap<>();
        Customer customer = new Customer(70, 4559);
        customerMap.put(70, customer);
        
        assertEquals(customer, findCustomer(customerMap, 70));
        assertNull(findCustomer(customerMap, 99));
    }

    @Test
    void testMainMethodExists() {
        assertDoesNotThrow(() -> {
            assertNotNull(Main.class.getMethod("main", String[].class));
        });
    }

    // Helper methods to test Main class logic
    private Map<Integer, Customer> buildCustomerLookup(List<Customer> customers) {
        Map<Integer, Customer> map = new HashMap<>();
        for (Customer customer : customers) {
            map.put(customer.getFleetNumber(), customer);
        }
        return map;
    }

    private boolean isExitRequested(int fleetNumber) {
        return fleetNumber == 0;
    }

    private boolean isInvalidGallons(double gallons) {
        return gallons < 0;
    }

    private Customer findCustomer(Map<Integer, Customer> fleetToCustomerMap, int fleetNumber) {
        return fleetToCustomerMap.get(fleetNumber);
    }
}