package seng201.team092.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team092.models.Race;
import seng201.team092.models.RaceRoute;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Race class.
 * @author Harsh Kathiriya
 */
public class RaceTest {
    
    private Race desertRally;
    private Race cityCircuit;
    private RaceRoute sandDunes;
    private RaceRoute rockyPath;
    
    @BeforeEach
    public void setUp() {
        // Create test races with different attributes
        desertRally = new Race("Desert Rally", 8, 10, 5000);
        cityCircuit = new Race("City Circuit", 5, 15, 3500);
        
        // Create test routes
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
    }
    
    @Test
    public void testAddRoute() {
        // Test adding routes to a race
        desertRally.addRoute(sandDunes);
        desertRally.addRoute(rockyPath);
        
        List<RaceRoute> routes = desertRally.getRoutes();
        assertEquals(2, routes.size());
        assertEquals(sandDunes, routes.get(0));
        assertEquals(rockyPath, routes.get(1));
    }
    
    @Test
    public void testCalculatePrizeMoney() {
        // Test prize money calculation for different positions
        
        // First place gets full prize money
        assertEquals(5000, desertRally.calculatePrizeMoney(1));
        
        // Second place gets half
        assertEquals(2500, desertRally.calculatePrizeMoney(2));
        
        // Third place gets one third
        assertEquals(5000 / 3.0, desertRally.calculatePrizeMoney(3), 0.001);
        
        // Fourth place gets one fourth
        assertEquals(5000 / 4.0, desertRally.calculatePrizeMoney(4), 0.001);
        
        // Invalid positions should return 0
        assertEquals(0, desertRally.calculatePrizeMoney(0));
        assertEquals(0, desertRally.calculatePrizeMoney(-1));
    }
    
    @Test
    public void testToString() {
        // Test toString without routes
        String expectedWithoutRoutes = "Desert Rally - 8 hours, 10 entries, $5000.00 prize money, 0 routes";
        assertEquals(expectedWithoutRoutes, desertRally.toString());
        
        // Test toString with routes
        desertRally.addRoute(sandDunes);
        desertRally.addRoute(rockyPath);
        String expectedWithRoutes = "Desert Rally - 8 hours, 10 entries, $5000.00 prize money, 2 routes";
        assertEquals(expectedWithRoutes, desertRally.toString());
    }
}