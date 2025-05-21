package seng201.team092.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team092.models.Car;
import seng201.team092.models.Player;
import seng201.team092.models.Race;
import seng201.team092.models.RaceResult;
import seng201.team092.models.RaceRoute;
import seng201.team092.services.RaceService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the RaceService class.
 * Note: Some methods in RaceService involve JavaFX UI components
 * @author Harsh Kathiriya
 */
public class RaceServiceTest {

    private RaceService raceService;
    private Car testCar1;
    private Car testCar2;

    @BeforeEach
    public void setUp() {
        // Create a new race service for each test
        raceService = new RaceService();

        // Create test cars
        testCar1 = new Car("Test Car 1", 250, 90, 70, 30, 5000);
        testCar2 = new Car("Test Car 2", 180, 60, 85, 50, 6000);

        // Initialize races with normal difficulty
        raceService.initializeRaces(false);
    }

    @Test
    public void testInitializeRacesWithEasyDifficulty() {
        // Test that races are initialized correctly with easy difficulty
        raceService.initializeRaces(false);
        List<Race> races = raceService.getAvailableRaces();

        // Check specific races with normal prize money
        for (Race race : races) {
            if (race.getName().equals("Desert Rally")) {
                assertEquals(5000, race.getPrizeMoney());
            } else if (race.getName().equals("City Circuit")) {
                assertEquals(3500, race.getPrizeMoney());
            }
        }
    }

    @Test
    public void testInitializeRacesWithHardDifficulty() {
        // Test that races are initialized correctly with hard difficulty
        raceService.initializeRaces(true);
        List<Race> races = raceService.getAvailableRaces();

        // Check specific races with reduced prize money
        for (Race race : races) {
            if (race.getName().equals("Desert Rally")) {
                assertEquals(5000 * 0.8, race.getPrizeMoney());
            } else if (race.getName().equals("City Circuit")) {
                assertEquals(3500 * 0.8, race.getPrizeMoney());
            }
        }
    }

    @Test
    public void testSimulateRace() {

        Race race = new Race("Test Race", 5, 10, 1000);
        RaceRoute route = new RaceRoute("Test Route", "Test Description", 100, 1,
                2, 1, 1, 1,1);
        RaceResult result = raceService.simulateRace(race, route, testCar1);

        // Verify race was not completed due to fuel
        assertFalse(result.isCompleted());
        assertEquals("Ran out of fuel", result.getReason());
        assertEquals(0, result.getPosition());
        assertEquals(0.0, result.getPrizeMoney());

        // Verify car condition was still reduced
        assertTrue(testCar1.getCondition() < 100.0);
    }

    @Test
    public void testGetAveragePosition() {
        // Test average position calculation

        // Initially, there are no race results
        assertEquals(0, raceService.getAveragePosition());

        // Create a mock race result with position 1
        Race race = raceService.getAvailableRaces().getFirst();
        RaceRoute route = race.getRoutes().getFirst();
        RaceResult result1 = new RaceResult(race, route, testCar1, 1, 5.0);
        raceService.getRaceResults().add(result1);

        // Now the average position should be 1
        assertEquals(1.0, raceService.getAveragePosition());

        // Add another result with position 3
        RaceResult result2 = new RaceResult(race, route, testCar2, 3, 6.0);
        raceService.getRaceResults().add(result2);

       // Now the average position should be (1 + 3) / 2 = 2
        assertEquals(2.0, raceService.getAveragePosition());

        // Add a DNF result (should not affect average position)
        RaceResult result3 = new RaceResult(race, route, testCar1, "Did not finish");
        raceService.getRaceResults().add(result3);

        // Average position should still be 2
        assertEquals(2.0, raceService.getAveragePosition());
    }

    @Test
    public void testGetTotalPrizeMoney() {
        // Test total prize money calculation

        // Initially, there are no race results
        assertEquals(0, raceService.getTotalPrizeMoney());

        // Create a mock race result with prize money
        Race race = raceService.getAvailableRaces().getFirst();
        RaceRoute route = race.getRoutes().getFirst();
        RaceResult result1 = new RaceResult(race, route, testCar1, 1, 5.0); //prize money 5000 for 1st
        raceService.getRaceResults().add(result1);

        // Now the total prize money should be the prize money for first place
        assertEquals(race.getPrizeMoney(), raceService.getTotalPrizeMoney());

        // Add another result with a different position
        RaceResult result2 = new RaceResult(race, route, testCar2, 2, 6.0); //prize money 2500 for 2nd
        raceService.getRaceResults().add(result2);

        // Now the total prize money should include both results
        // 5000 + 2500 = 7500
        assertEquals(race.calculatePrizeMoney(1) +
                race.calculatePrizeMoney(2), raceService.getTotalPrizeMoney());
    }

    @Test
    public void testIncrementRacesCompleted() {
        // Test incrementing races completed

        // Initially, no races are completed
        assertEquals(0, raceService.getRacesCompleted());

        // Increment races completed
        raceService.incrementRacesCompleted();

        // Now one race should be completed
        assertEquals(1, raceService.getRacesCompleted());

        // Increment again
        raceService.incrementRacesCompleted();

        // Now two races should be completed
        assertEquals(2, raceService.getRacesCompleted());
    }

    @Test
    public void testReduceCarCondition() {
        // Initially, Car condition is 100%
        assertEquals(100, testCar1.getCondition());

        Race race = raceService.getAvailableRaces().getFirst();
        RaceRoute route = race.getRoutes().getFirst();
        raceService.simulateRace(race, route, testCar1);

        // Car condition should go down
        assertTrue(testCar1.getCondition() < 100);

        Car testCar1WithSameStats = new Car("Test Car 1", 250, 90, 70, 30, 5000);

        // Wear should be more for difficult routes
        RaceRoute hardRoute = new RaceRoute("Hard Route", "Very Steep", 400, 2,
                10, 0.5, 0.5, 0.5,0.5);
        raceService.simulateRace(race, hardRoute, testCar1WithSameStats);

        // Hard route should cause more wear
        assertTrue(testCar1WithSameStats.getCondition() < testCar1.getCondition());
    }

}
