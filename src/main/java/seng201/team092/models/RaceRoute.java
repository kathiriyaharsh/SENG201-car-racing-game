package seng201.team092.models;

/**
 * Represents a route in a race.
 * A route has a name, description, distance, number of fuel stops and difficulty.
 * @author Harsh Kathiriya
 */
public class RaceRoute {
    private String name;
    private final String description;
    private final int distance;
    private final int fuelStops;
    private int difficulty;

    // Multipliers for car stats based on route properties
    private final double speedMultiplier;
    private final double handlingMultiplier;
    private final double reliabilityMultiplier;
    private final double fuelEconomyMultiplier;

    /**
     * Creates a new race route with the specified attributes.
     * @param name The name of the route
     * @param description The description of the route
     * @param distance The distance of the route in kilometers
     * @param fuelStops The number of fuel stops along the route
     * @param difficulty The difficulty rating of the route (1-10)
     * @param speedMultiplier The multiplier for car speed on this route
     * @param handlingMultiplier The multiplier for car handling on this route
     * @param reliabilityMultiplier The multiplier for car reliability on this route
     * @param fuelEconomyMultiplier The multiplier for car fuel economy on this route
     */
    public RaceRoute(String name, String description, int distance, int fuelStops, int difficulty,
                    double speedMultiplier, double handlingMultiplier, 
                    double reliabilityMultiplier, double fuelEconomyMultiplier) {
        this.name = name;
        this.description = description;
        this.distance = distance;
        this.fuelStops = fuelStops;
        this.difficulty = difficulty;
        this.speedMultiplier = speedMultiplier;
        this.handlingMultiplier = handlingMultiplier;
        this.reliabilityMultiplier = reliabilityMultiplier;
        this.fuelEconomyMultiplier = fuelEconomyMultiplier;
    }

    // Only Getter and Setter for those which are being used in this game
    /**
     * Returns the route name.
     * @return the route name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the route name.
     * @param name the route name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the route description.
     * @return the route description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the route distance.
     * @return the route distance
     */
    public int getDistance() {
        return distance;
    }

    /**
     * Returns the number of fuel stops.
     * @return the number of fuel stops
     */
    public int getFuelStops() {
        return fuelStops;
    }

    /**
     * Returns the difficulty level of the route
     * @return the difficulty level of the route
     */
    public int getDifficulty() {
        return difficulty;
    }

    /**
     * Sets the difficulty level of the route.
     * @param difficulty the difficulty level to set
     */
    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    /**
     * Returns the speed multiplier.
     * @return the speed multiplier
     */
    public double getSpeedMultiplier() {
        return speedMultiplier;
    }

    /**
     * Returns the handling multiplier.
     * @return the handling multiplier
     */
    public double getHandlingMultiplier() {
        return handlingMultiplier;
    }

    /**
     * Calculates the effective speed of a car on this route.
     * @param car The car to calculate the effective speed for
     * @return The effective speed in km/h
     */
    public int calculateEffectiveSpeed(Car car) {
        return (int) (car.getSpeed() * speedMultiplier);
    }

    /**
     * Calculates the effective handling of a car on this route.
     * @param car The car to calculate the effective handling for
     * @return The effective handling
     */
    public int calculateEffectiveHandling(Car car) {
        return (int) (car.getHandling() * handlingMultiplier);
    }

    /**
     * Calculates the effective reliability of a car on this route.
     * @param car The car to calculate the effective reliability for
     * @return The effective reliability as a percentage
     */
    public int calculateEffectiveReliability(Car car) {
        return (int) (car.getReliability() * reliabilityMultiplier);
    }

    /**
     * Calculates the effective fuel economy of a car on this route.
     * @param car The car to calculate the effective fuel economy for
     * @return The effective fuel economy in km per unit of fuel
     */
    public int calculateEffectiveFuelEconomy(Car car) {
        return (int) (car.getFuelEconomy() * fuelEconomyMultiplier);
    }

    /**
     * Calculates the estimated time to complete the route with a given car.
     * @param car The car to calculate the estimated time for
     * @return The estimated time in hours
     */
    public double calculateEstimatedTime(Car car) {
        int effectiveSpeed = calculateEffectiveSpeed(car);
        if (effectiveSpeed <= 0) {
            return Double.POSITIVE_INFINITY;
        }
        return (double) distance / effectiveSpeed;
    }

    /**
     *@return A string with the route's name and attributes
     */
    @Override
    public String toString() {
        return name + " - " + distance + " km, " + fuelStops + " fuel stops, Difficulty: " + difficulty + "/10";
    }
}
