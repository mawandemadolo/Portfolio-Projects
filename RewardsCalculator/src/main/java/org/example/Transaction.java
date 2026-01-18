package org.example;

/**
 * Represents a gas purchase transaction
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class Transaction {
    private final double gallons;

    /**
     * Creates a new Transaction instance
     * 
     * @param gallons The number of gallons purchased
     */
    public Transaction(double gallons) {
        this.gallons = gallons;
    }

    /**
     * Gets the number of gallons purchased
     * 
     * @returns The gallons purchased
     */
    public double getGallons() {
        return gallons;
    }
}