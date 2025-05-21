package seng201.team092.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a race in the game.
 * A race has a name, duration, number of entries, prize money, and routes.
 * @author Harsh Kathiriya
 */
public class Race {
    private String name;
    private final int hours;
    private final int entries;
    private final double prizeMoney;
    private final List<RaceRoute> routes;

    /**
     * Creates a new race with the specified attributes.
     * @param name The name of the race
     * @param hours The duration of the race in hours
     * @param entries The number of cars in the race
     * @param prizeMoney The prize money for first place
     */
    public Race(String name, int hours, int entries, double prizeMoney) {
        this.name = name;
        this.hours = hours;
        this.entries = entries;
        this.prizeMoney = prizeMoney;
        this.routes = new ArrayList<>();
    }

    // Only Getter and Setter for those which are being used in this game
    /**
     * Returns the name of the race.
     * @return the name of the race
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the race.
     * @param name the race name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the duration of the race in number of hours
     * @return the number of hours
     */
    public int getHours() {
        return hours;
    }

    /**
     * Returns the number of cars in the race
     * @return the number of cars in the race
     */
    public int getEntries() {
        return entries;
    }

    /**
     * Returns the prize money.
     * @return the prize money
     */
    public double getPrizeMoney() {
        return prizeMoney;
    }

    /**
     * Returns the list of race routes.
     * @return the list of race routes
     */
    public List<RaceRoute> getRoutes() {
        return routes;
    }

    /**
     * Adds a route to the race.
     * @param route The route to add
     */
    public void addRoute(RaceRoute route) {
        routes.add(route);
    }

    /**
     * Calculates the prize money for a given position.
     * First place gets the full prize money, and it decreases for lower positions.
     * @param position The finishing position (1 for first place, 2 for second, etc.)
     * @return The prize money for the position
     */
    public double calculatePrizeMoney(int position) {
        if (position <= 0) {
            return 0;
        }

        // First place gets full prize money
        if (position == 1) {
            return prizeMoney;
        }

        // Prize money decreases for lower positions
        double factor = 1.0 / position;
        return prizeMoney * factor;
    }

    /**
     *@return A string with the race's name and attributes
     */
    @Override
    public String toString() {
        return name + " - " + hours + " hours, " + entries + " entries, $" + 
               String.format("%.2f", prizeMoney) + " prize money, " + routes.size() + " routes";
    }
}
