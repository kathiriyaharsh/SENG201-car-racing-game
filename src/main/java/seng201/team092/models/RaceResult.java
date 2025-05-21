package seng201.team092.models;

/**
 * Represents the result of a race.
 * Contains information about the player's performance in a race.
 * @author Harsh Kathiriya
 */
public class RaceResult {
    private final Race race;
    private final RaceRoute route;
    private final Car car;
    private final int position;
    private final double time;
    private final double prizeMoney;
    private final boolean completed;
    private final String reason;
    /**
     * Creates a new race result for a completed race.
     * @param race The race that was completed
     * @param route The route that was taken
     * @param car The car that was used
     * @param position The position the player finished in
     * @param time The time taken to complete the race in hours
     */
    public RaceResult(Race race, RaceRoute route, Car car, int position, double time) {
        this.race = race;
        this.route = route;
        this.car = car;
        this.position = position;
        this.time = time;
        this.prizeMoney = race.calculatePrizeMoney(position);
        this.completed = true;
        this.reason = null;
    }

    /**
     * Creates a new race result for a race that was not completed.
     * @param race The race that was not completed
     * @param route The route that was taken
     * @param car The car that was used
     * @param reason The reason the race was not completed
     */
    public RaceResult(Race race, RaceRoute route, Car car, String reason) {
        this.race = race;
        this.route = route;
        this.car = car;
        this.position = 0;
        this.time = 0;
        this.prizeMoney = 0;
        this.completed = false;
        this.reason = reason;
    }

    // Only Getter and Setter for those which are being used in this game
    /**
     * Returns the race.
     * @return the race
     */
    public Race getRace() {
        return race;
    }

    /**
     * Returns the race route that was taken
     * @return the race route
     */
    public RaceRoute getRoute() {
        return route;
    }

    /**
     * Returns the car used in the race.
     * @return the car
     */
    public Car getCar() {
        return car;
    }

    /**
     * Returns the position in the race.
     * @return the position
     */
    public int getPosition() {
        return position;
    }

    /**
     * Returns the time taken to finish the race.
     * @return the time in hours
     */
    public double getTime() {
        return time;
    }

    /**
     * Returns the prize money earned.
     * @return the prize money
     */
    public double getPrizeMoney() {
        return prizeMoney;
    }

    /**
     * Returns the reason the race was not completed
     * @return the reason
     */
    public String getReason() {
        return reason;
    }

    /**
     * Checks if the race was completed.
     * @return true if the race was completed, false otherwise
     */
    public boolean isCompleted() {
        return completed;
    }

    /**
     * @return A string with the race result information
     */
    @Override
    public String toString() {
        if (completed) {
            return race.getName() + " - Position: " + position + ", Time: " + 
                   String.format("%.2f", time) + " hours, Prize: $" + 
                   String.format("%.2f", prizeMoney);
        } else {
            return race.getName() + " - Did not finish: " + reason;
        }
    }
}
