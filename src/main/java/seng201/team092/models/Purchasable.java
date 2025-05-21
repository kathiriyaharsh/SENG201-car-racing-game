package seng201.team092.models;

/**
 * Abstract class representing an item that can be purchased in the game.
 * This provides a common interface for all purchasable items like cars and parts.
 * @author Harsh kathiriya
 */
public abstract class Purchasable {
    private double cost;
    private String name;
    private String description;

    /**
     * Creates a new purchasable item.
     * @param name The name of the item
     * @param description A description of the item
     * @param cost The cost of the item in dollars
     */
    public Purchasable(String name, String description, double cost) {
        this.name = name;
        this.description = description;
        this.cost = cost;
    }

    // Only Getter and Setter for those which are being used in this game
    /**
     * Returns the cost of an item.
     * @return the cost of an item
     */
    public double getCost() {
        return cost;
    }

    /**
     * Sets the cost of an item.
     * @param cost the cost of an item to set
     */
    public void setCost(double cost) {
        this.cost = cost;
    }

    /**
     * Returns the name of an item.
     * @return the name of an item
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of an item.
     * @param name the name of an item to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return A string with the item's name, description, and cost
     */
    @Override
    public String toString() {
        return name + " - $" + String.format("%.2f", cost) + "\n" + description;
    }
}
