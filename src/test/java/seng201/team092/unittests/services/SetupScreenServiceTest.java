package seng201.team092.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team092.models.Player;
import seng201.team092.services.SetupScreenService;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the SetupScreenService class.
 * @author Harsh Kathiriya
 */
public class SetupScreenServiceTest {
    
    private SetupScreenService setupScreenService;
    
    @BeforeEach
    public void setUp() {
        // Create a new setup screen service for each test
        setupScreenService = new SetupScreenService();
    }
    
    @Test
    public void testValidatePlayerName() {
        // Test valid player names
        assertTrue(setupScreenService.validatePlayerName("Harsh"));
        assertTrue(setupScreenService.validatePlayerName("Kathiriya"));
        assertTrue(setupScreenService.validatePlayerName("Seng201"));
        assertTrue(setupScreenService.validatePlayerName("   Harsh      ")); // Trimmed to "John"
        
        // Test names with minimum and maximum length
        assertTrue(setupScreenService.validatePlayerName("HJK")); // 3 characters
        assertTrue(setupScreenService.validatePlayerName("HarshKathiriya1")); // 15 characters
        
        // Test invalid player names
        assertFalse(setupScreenService.validatePlayerName(null)); // Null name
        assertFalse(setupScreenService.validatePlayerName("")); // Empty name
        assertFalse(setupScreenService.validatePlayerName("  ")); // Whitespace only
        assertFalse(setupScreenService.validatePlayerName("HK")); // Too short (2 characters)
        assertFalse(setupScreenService.validatePlayerName("HarshKathiriya12345")); // Too long (20 characters)
        
        // Test names with special characters
        assertFalse(setupScreenService.validatePlayerName("Harsh@gmail.com"));
        assertFalse(setupScreenService.validatePlayerName("Seng_201"));
        assertFalse(setupScreenService.validatePlayerName("Harsh_Kathiriya"));
        assertFalse(setupScreenService.validatePlayerName("Harsh*Kathiriya"));
    }
    
    @Test
    public void testCreatePlayer() {
        // Test creating a player with normal difficulty
        Player normalPlayer = setupScreenService.createPlayer("Harsh", 10, false);
        assertEquals("Harsh", normalPlayer.getName());
        assertEquals(10, normalPlayer.getSeasonLength());
        assertFalse(normalPlayer.isHardDifficulty());
        assertEquals(20000.0, normalPlayer.getMoney()); // Normal difficulty initial money
        
        // Test creating a player with hard difficulty
        Player hardPlayer = setupScreenService.createPlayer("Kathiriya", 15, true);
        assertEquals("Kathiriya", hardPlayer.getName());
        assertEquals(15, hardPlayer.getSeasonLength());
        assertTrue(hardPlayer.isHardDifficulty());
        assertEquals(12000.0, hardPlayer.getMoney()); // Hard difficulty initial money
    }
}