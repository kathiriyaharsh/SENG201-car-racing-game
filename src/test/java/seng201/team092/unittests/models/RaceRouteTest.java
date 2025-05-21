package seng201.team092.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team092.models.Car;
import seng201.team092.models.RaceRoute;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the RaceRoute class.
 * @author Harsh Kathiriya
 */
public class RaceRouteTest {

    private RaceRoute sandDunes;
    private RaceRoute rockyPath;
    private Car sportsCar;
    private Car suv;

    @BeforeEach
    public void setUp() {
        // Create test routes with different attributes
        sandDunes = new RaceRoute(
            "Sand Dunes", 
            "A challenging route through massive sand dunes.",
            400, 3, 8, 0.9, 0.7, 0.8, 0.6
        );

        rockyPath = new RaceRoute(
            "Rocky Path", 
            "A more stable but winding path through rocky terrain.",
            350, 2, 7, 0.8, 0.9, 0.9, 0.8
        );

        // Create test cars
        sportsCar = new Car("Sports Car", 250, 90, 70, 30, 50000);
        suv = new Car("SUV", 180, 60, 85, 50, 35000);
    }

    @Test
    public void testCalculateEffectiveSpeed() {
        // Test effective speed calculation
        // Formula: car.getSpeed() * speedMultiplier

        // For sportsCar on sandDunes: 250 * 0.9 = 225
        assertEquals(225, sandDunes.calculateEffectiveSpeed(sportsCar));

        // For suv on sandDunes: 180 * 0.9 = 162
        assertEquals(162, sandDunes.calculateEffectiveSpeed(suv));

        // For sportsCar on rockyPath: 250 * 0.8 = 200
        assertEquals(200, rockyPath.calculateEffectiveSpeed(sportsCar));

        // For suv on rockyPath: 180 * 0.8 = 144
        assertEquals(144, rockyPath.calculateEffectiveSpeed(suv));
    }

    @Test
    public void testCalculateEffectiveHandling() {
        // Test effective handling calculation
        // Formula: car.getHandling() * handlingMultiplier

        // For sportsCar on sandDunes: 90 * 0.7 = 63
        assertEquals(62, sandDunes.calculateEffectiveHandling(sportsCar));

        // For suv on sandDunes: 60 * 0.7 = 42
        assertEquals(42, sandDunes.calculateEffectiveHandling(suv));

        // For sportsCar on rockyPath: 90 * 0.9 = 81
        assertEquals(81, rockyPath.calculateEffectiveHandling(sportsCar));

        // For suv on rockyPath: 60 * 0.9 = 54
        assertEquals(54, rockyPath.calculateEffectiveHandling(suv));
    }

    @Test
    public void testCalculateEffectiveReliability() {
        // Test effective reliability calculation
        // Formula: car.getReliability() * reliabilityMultiplier

        // For sportsCar on sandDunes: 70 * 0.8 = 56
        assertEquals(56, sandDunes.calculateEffectiveReliability(sportsCar));

        // For suv on sandDunes: 85 * 0.8 = 68
        assertEquals(68, sandDunes.calculateEffectiveReliability(suv));

        // For sportsCar on rockyPath: 70 * 0.9 = 63
        assertEquals(63, rockyPath.calculateEffectiveReliability(sportsCar));

        // For suv on rockyPath: 85 * 0.9 = 76.5 ≈ 76
        assertEquals(76, rockyPath.calculateEffectiveReliability(suv));
    }

    @Test
    public void testCalculateEffectiveFuelEconomy() {
        // Test effective fuel economy calculation
        // Formula: car.getFuelEconomy() * fuelEconomyMultiplier

        // For sportsCar on sandDunes: 30 * 0.6 = 18
        assertEquals(18, sandDunes.calculateEffectiveFuelEconomy(sportsCar));

        // For suv on sandDunes: 50 * 0.6 = 30
        assertEquals(30, sandDunes.calculateEffectiveFuelEconomy(suv));

        // For sportsCar on rockyPath: 30 * 0.8 = 24
        assertEquals(24, rockyPath.calculateEffectiveFuelEconomy(sportsCar));

        // For suv on rockyPath: 50 * 0.8 = 40
        assertEquals(40, rockyPath.calculateEffectiveFuelEconomy(suv));
    }

    @Test
    public void testCalculateEstimatedTime() {
        // Test estimated time calculation
        // Formula: distance / effectiveSpeed

        // For sportsCar on sandDunes: 400 / 225 = 1.778 hours
        assertEquals(400.0 / 225.0, sandDunes.calculateEstimatedTime(sportsCar), 0.001);

        // For suv on sandDunes: 400 / 162 = 2.469 hours
        assertEquals(400.0 / 162.0, sandDunes.calculateEstimatedTime(suv), 0.001);

        // For sportsCar on rockyPath: 350 / 200 = 1.75 hours
        assertEquals(350.0 / 200.0, rockyPath.calculateEstimatedTime(sportsCar), 0.001);

        // For suv on rockyPath: 350 / 144 = 2.431 hours
        assertEquals(350.0 / 144.0, rockyPath.calculateEstimatedTime(suv), 0.001);

        // Test edge case: zero effective speed
        Car slowCar = new Car("Slow Car", 0, 50, 50, 20, 10000);
        assertEquals(Double.POSITIVE_INFINITY, sandDunes.calculateEstimatedTime(slowCar));
    }

    @Test
    public void testToString() {
        // Test the toString method returns the expected format
        String expected = "Sand Dunes - 400 km, 3 fuel stops, Difficulty: 8/10";
        assertEquals(expected, sandDunes.toString());
    }
}
