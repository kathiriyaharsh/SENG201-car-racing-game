package seng201.team092.models;

/**
 * Represents a car in the game.
 * Cars have attributes like name, speed, handling, reliability, fuel economy and condition.
 * @author Harsh Kathiriya
 */
public class Car extends Purchasable {
    private final int speed;
    private final int handling;
    private final int reliability;
    private final int fuelEconomy;
    private double condition;

    /**
     * Creates a new car with the specified attributes.
     * @param name The name of car
     * @param speed The maximum speed of the car in km/h
     * @param handling The handling rating of the car (0-100)
     * @param reliability The reliability rating of the car as a percentage (0-100)
     * @param fuelEconomy The fuel economy of the car in km per unit of fuel
     * @param cost The cost of the car in dollars
     */
    public Car(String name, int speed, int handling, int reliability, int fuelEconomy, double cost) {
        super(name, generateDescription(speed, handling, reliability, fuelEconomy), cost);
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.fuelEconomy = fuelEconomy;
        this.condition = 100.0; // New cars start at 100% condition
    }

    // Only Getter and Setter for those which are being used in this game
    /**
     * Returns the speed of the car.
     * @return the speed of the car
     */
    public int getSpeed() {
        return speed;
    }

    /**
     * Returns the handling rating of the car.
     * @return the handling rating of the car
     */
    public int getHandling() {
        return handling;
    }

    /**
     * Returns the reliability rating of the car.
     * @return the reliability rating of the car
     */
    public int getReliability() {
        return reliability;
    }

    /**
     * Returns the fuel economy of the car.
     * @return the fuel economy of the car
     */
    public int getFuelEconomy() {
        return fuelEconomy;
    }

    /**
     * Returns the condition of the car.
     * @return the condition of the car
     */
    public double getCondition() {
        return condition;
    }

    /**
     * Sets the condition of the car, clamping it between 0 and 100.
     * @param condition the condition of the car to set
     */
    public void setCondition(double condition) {
        this.condition = Math.max(0, Math.min(100, condition));
    }

    /**
     * Generates a description for the car based on its attributes.
     * @param speed The car's speed
     * @param handling The car's handling
     * @param reliability The car's reliability
     * @param fuelEconomy The car's fuel economy
     * @return A description string
     */
    private static String generateDescription(int speed, int handling, int reliability, int fuelEconomy) {
        return "Speed: " + speed + " km/h | Handling: " + handling + 
               " | Reliability: " + reliability + "% | Fuel Economy: " + fuelEconomy + " km";
    }

    /**
     * Calculates the overall performance rating of the car.
     * This is a weighted average of speed, handling, reliability and condition.
     * @return The overall performance rating (0-100)
     */
    public int calculatePerformance() {
        // Simple weighted average: 40% speed, 15% handling, 15% reliability, 30% condition
        // Speed is normalized to a 0-100 scale assuming 300 km/h is 100
        int normalizedSpeed = Math.min(100, (speed * 100) / 300);
        return (int) (normalizedSpeed * 0.4 + handling * 0.15 + reliability * 0.15 + condition * 0.3);
    }

    /**
     * @return A string with the car's name and attributes
     */
    @Override
    public String toString() {
        return super.getName() + " (Speed: " + speed + " km/h, Handling: " + handling +
               ", Reliability: " + reliability + "%, Fuel Economy: " + fuelEconomy + " km, Condition: " + 
               String.format("%.1f", condition) + "%)";
    }
}
