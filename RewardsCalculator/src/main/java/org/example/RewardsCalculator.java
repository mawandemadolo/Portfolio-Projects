package org.example;

/**
 * Handles rewards points calculation logic
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
public class RewardsCalculator {
    // The 7 points for each gallon is constant
    private static final int POINTS_PER_GALLON = 7;

    /**
     * Calculates rewards points based on gallons purchased
     * 
     * @param gallons Number of gallons purchased
     * @returns Calculated rewards points
     */
    public static int calculatePoints(double gallons) {
        // Round gallons to the nearest whole number
        gallons = Math.round(gallons);

        return (int) (gallons * POINTS_PER_GALLON);
    }
}