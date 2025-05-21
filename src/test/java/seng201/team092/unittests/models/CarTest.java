package seng201.team092.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team092.models.Car;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Car class.
 * @author Harsh Kathiriya
 */
public class CarTest {
    
    private Car sportsCar;
    private Car suv;
    
    @BeforeEach
    public void setUp() {
        // Create test cars with different attributes
        sportsCar = new Car("Sports Car", 250, 90, 70, 30, 50000);
        suv = new Car("SUV", 180, 60, 85, 50, 35000);
    }


    @Test
    public void testCalculatePerformance() {
        // Test performance calculation
        // Formula: (normalizedSpeed * 0.4 + handling * 0.15 + reliability * 0.15 + condition * 0.3)
        // normalizedSpeed = min(100, (speed * 100) / 300)
        
        // For Sports car: min(100, (250 * 100) / 300) * 0.4 + 90 * 0.3 + 70 * 0.2
        // = 83.33 * 0.4 + 90 * 0.15 + 70 * 0.15 + 100 * 0.3
        // = 33.33 + 13.5 + 10.5 + 30 = 87.33 = 87
        int sportsCarPerformance = sportsCar.calculatePerformance();
        assertEquals(87, sportsCarPerformance);

        //Test with reduce condition
        // = 83.33 * 0.4 + 90 * 0.15 + 70 * 0.15 + 50 * 0.3
        // = 33.33 + 13.5 + 10.5 + 15 = 87.33 = 72
        sportsCar.setCondition(50);
        int sportsCarPerformanceWithCondition = sportsCar.calculatePerformance();
        assertEquals(72, sportsCarPerformanceWithCondition);
        assertTrue(sportsCarPerformanceWithCondition < sportsCarPerformance);


        // For SUV: min(100, (180 * 100) / 300) * 0.5 + 60 * 0.3 + 85 * 0.2
        // = 60 * 0.4 + 60 * 0.15 + 85 * 0.15 + 100 * 0.3
        // = 24 + 9 + 12.75 + 30 = 75
        int suvPerformance = suv.calculatePerformance();
        assertEquals(75, suvPerformance);

        //Test with reduce condition
        // = 60 * 0.4 + 60 * 0.15 + 85 * 0.15 + 50 * 0.3
        // = 24 + 9 + 12.75 + 15 = 60
        suv.setCondition(50);
        int suvPerformanceWithCondition = suv.calculatePerformance();
        assertEquals(60, suvPerformanceWithCondition);
        assertTrue(suvPerformanceWithCondition < suvPerformance);
    }
    
    @Test
    public void testConditionBoundaries() {
        // Test that condition cannot go below 0 or above 100
        sportsCar.setCondition(-10);
        assertEquals(0, sportsCar.getCondition());
        
        sportsCar.setCondition(110);
        assertEquals(100, sportsCar.getCondition());
        
        sportsCar.setCondition(50);
        assertEquals(50, sportsCar.getCondition());
    }

    @Test
    public void testToString() {
        // Test the toString method returns the expected format
        String expected = "Sports Car (Speed: 250 km/h, Handling: 90, Reliability: 70%, " +
                "Fuel Economy: 30 km, Condition: 100.0%)";
        assertEquals(expected, sportsCar.toString());
    }
}