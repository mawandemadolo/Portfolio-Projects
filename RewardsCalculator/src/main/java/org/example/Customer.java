package org.example;

/**
 * Represents a fleet customer with company information and rewards data
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class Customer {
    private final int fleetNumber;
    private int rewardsPoints;
    private int transactionCount;

    /**
     * Creates a new Customer instance
     * 
     * @param fleetNumber The fleet number (unique identifier)
     * @param rewardsPoints Initial rewards points balance
     */
    public Customer(int fleetNumber, int rewardsPoints) {
        this.fleetNumber = fleetNumber;
        this.rewardsPoints = rewardsPoints;
        this.transactionCount = 0;
    }

    /**
     * Gets the fleet number for this customer
     * 
     * @returns The fleet number
     */
    public int getFleetNumber() { return fleetNumber;}

    /**
     * Gets the current rewards points balance
     * 
     * @returns The current rewards points
     */
    public int getRewardsPoints() {
        return rewardsPoints;
    }

    /**
     * Gets the number of transactions for this customer
     * 
     * @returns The transaction count
     */
    public int getTransactionCount() {
        return transactionCount;
    }

    /**
     * Adds rewards points to the customer's balance
     * 
     * @param points Points to add
     */
    public void addRewardsPoints(int points) {
        this.rewardsPoints += points;
    }

    /**
     * Increments the transaction count by one
     */
    public void incrementTransactionCount() {
        this.transactionCount++;
    }
}