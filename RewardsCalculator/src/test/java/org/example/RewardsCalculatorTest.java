package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for RewardsCalculator class
 * 
 * @author Mawande Madolo
 * @version 1.0
 */
class RewardsCalculatorTest {

    @Test
    void testCalculatePoints() {
        assertEquals(70, RewardsCalculator.calculatePoints(10.0));
        assertEquals(91, RewardsCalculator.calculatePoints(13.0));
        assertEquals(0, RewardsCalculator.calculatePoints(0.0));
    }

    @Test
    void testCalculatePointsWithRounding() {
        assertEquals(70, RewardsCalculator.calculatePoints(10.4));
        assertEquals(77, RewardsCalculator.calculatePoints(10.5));
        assertEquals(77, RewardsCalculator.calculatePoints(10.6));
    }

    @Test
    void testCalculatePointsZero() {
        assertEquals(0, RewardsCalculator.calculatePoints(0.0));
    }

    @Test
    void testCalculatePointsNegative() {
        assertEquals(-35, RewardsCalculator.calculatePoints(-5.0));
    }

    @Test
    void testCalculatePointsDecimal() {
        assertEquals(7, RewardsCalculator.calculatePoints(1.2));
        assertEquals(14, RewardsCalculator.calculatePoints(1.8));
    }

    @Test
    void testCalculatePointsLargeValue() {
        assertEquals(700, RewardsCalculator.calculatePoints(100.0));
    }
}