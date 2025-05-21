package seng201.team092.models;

/**
 * Represents a player in the game.
 * Contains player information such as name, money and game settings.
 * @author Harsh Kathiriya
 */
public class Player {

    // Initial amount in easy and hard mode.
    private static final double EASY_DIFFICULTY_MONEY = 20000.0;
    private static final double HARD_DIFFICULTY_MONEY = 12000.0;

    private final String name;
    private double money;
    private final int seasonLength;
    private final boolean isHardDifficulty;

    /**
     * Creates a new player with the given name, season length, and difficulty.
     * @param name The player's name
     * @param seasonLength The length of the season (number of races)
     * @param isHardDifficulty Whether the game is in hard difficulty mode
     */
    public Player(String name, int seasonLength, boolean isHardDifficulty) {
        this.name = name;
        this.seasonLength = seasonLength;
        this.isHardDifficulty = isHardDifficulty;

        // Set initial money based on difficulty
        this.money = isHardDifficulty ? HARD_DIFFICULTY_MONEY : EASY_DIFFICULTY_MONEY;
    }

    // Only Getter and Setter for those which are being used in this game
    /**
     * Returns the player name.
     * @return the player name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the amount of money player has.
     * @return the amount of money player has
     */
    public double getMoney() {
        return money;
    }

    /**
     * Sets the amount of money to player.
     * @param money the amount of money to set to player
     */
    public void setMoney(double money) {
        this.money = money;
    }

    /**
     * Returns the season length.
     * @return the season length
     */
    public int getSeasonLength() {
        return seasonLength;
    }

    /**
     * Returns whether the game is set to hard difficulty.
     * @return true if difficulty is hard, false otherwise
     */
    public boolean isHardDifficulty() {
        return isHardDifficulty;
    }
}
