package seng201.team092.unittests.models;

import org.junit.jupiter.api.Test;
import seng201.team092.models.Player;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Player class.
 * @author Harsh Kathiriya
 */
public class PlayerTest {

    @Test
    void testInitialMoneyBasedOnDifficulty() {
        // Test hard difficulty
        Player hardMode = new Player("HardMode", 10, true);
        assertEquals(12000.0, hardMode.getMoney());

        // Test normal difficulty
        Player easyMode = new Player("EasyMode", 10, false);
        assertEquals(20000.0, easyMode.getMoney());
    }

    @Test
    void testMoneyManagement() {
        Player player = new Player("TestPlayer", 10, false);
        double initialMoney = player.getMoney(); //20000.0

        // Test spending money
        player.setMoney(initialMoney - 5000);
        assertEquals(15000, player.getMoney());

        // Test earning money
        player.setMoney(player.getMoney() + 2000); // 15000 + 2000
        assertEquals(17000, player.getMoney());
        assertEquals(initialMoney - 3000, player.getMoney());
    }
}