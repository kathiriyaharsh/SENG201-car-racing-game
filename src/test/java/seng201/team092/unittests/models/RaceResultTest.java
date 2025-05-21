package seng201.team092.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team092.models.Car;
import seng201.team092.models.Race;
import seng201.team092.models.RaceResult;
import seng201.team092.models.RaceRoute;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the RaceResult class.
 * @author Harsh Kathiriya
 */
public class RaceResultTest {
    private Race race;
    private RaceRoute route;
    private Car car;

    @BeforeEach
    void setUp() {
        // Create test race
        race = new Race("Test Race", 10,10,1000.0);

        // Create test route
        route = new RaceRoute("Test Route", "A test route", 100,2,5,
                1.0,1.0, 1.0, 1.0);

        // Create test car
        car = new Car("Test Car",200,80,90,300,5000);
    }

    @Test
    void testCompletedRaceResult() {
        RaceResult result = new RaceResult(race, route, car, 1, 2.5);

        // Test getters for completed race
        assertEquals(race, result.getRace());
        assertEquals(route, result.getRoute());
        assertEquals(car, result.getCar());
        assertEquals(1, result.getPosition());
        assertEquals(2.5, result.getTime());
        assertEquals(1000.0, result.getPrizeMoney());
        assertTrue(result.isCompleted());
        assertNull(result.getReason());

        // Test toString for completed race
        String description = "Test Race - Position: 1, Time: 2.50 hours, Prize: $1000.00";
        assertEquals(description, result.toString());
    }

    @Test
    void testIncompleteRaceResult() {
        String reason = "Ran out of fuel";
        RaceResult result = new RaceResult(race, route, car, reason);

        // Test getters for incomplete race
        assertEquals(race, result.getRace());
        assertEquals(route, result.getRoute());
        assertEquals(car, result.getCar());
        assertEquals(0, result.getPosition());
        assertEquals(0.0, result.getTime());
        assertEquals(0.0, result.getPrizeMoney());
        assertFalse(result.isCompleted());
        assertEquals(reason, result.getReason());

        // Test toString for incomplete race
        String expected = "Test Race - Did not finish: " + reason;
        assertEquals(expected, result.toString());
    }

    @Test
    void testDifferentPositions() {
        // Test second place
        RaceResult secondPlace = new RaceResult(race, route, car, 2, 3.0);
        assertEquals(500.0, secondPlace.getPrizeMoney());

        // Test third place
        RaceResult thirdPlace = new RaceResult(race, route, car, 3, 3.5);
        assertEquals(333.33, thirdPlace.getPrizeMoney(), 0.01);
    }
}
