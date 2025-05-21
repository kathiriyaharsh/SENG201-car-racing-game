package seng201.team092.services;

import seng201.team092.models.Player;

/**
 * Service class for the Setup Screen.
 * Provides methods for validating player input and creating player objects.
 * @author Harsh Kathiriya
 */
public class SetupScreenService {

    /**
     * Creates a new instance of SetupScreenService.
     */
    public SetupScreenService() {
        //Present only to provide Javadoc and avoid warnings
    }
    /**
     * Validates the player name.
     * The name must be between 3 and 15 characters long and must not contain special characters.
     * @param name The player name to validate
     * @return true if the name is valid, false otherwise
     */
    public boolean validatePlayerName(String name) {
        if (name == null) {
            return false;
        }
        String trimmedName = name.trim();
        // Check length
        if (trimmedName.length() < 3 || trimmedName.length() > 15) {
            return false;
        }
        // Check for special characters
        return trimmedName.matches("[a-zA-Z0-9 ]+");
    }

    /**
     * Creates a new Player object with the given parameters.
     * @param name The player's name
     * @param seasonLength The length of the season
     * @param isHardDifficulty Whether the game is in hard difficulty mode
     * @return A new Player object
     */
    public Player createPlayer(String name, int seasonLength, boolean isHardDifficulty) {
        return new Player(name, seasonLength, isHardDifficulty);
    }
}
