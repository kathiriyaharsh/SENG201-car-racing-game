package seng201.team092.services;

import seng201.team092.models.Car;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class for managing the player's garage.
 * Provides methods for managing cars.
 * @author Harsh Kathiriya
 */
public class GarageService {

    /**
     * Creates a new instance of GarageService.
     */
    public GarageService() {
        //Present only to provide Javadoc and avoid warnings
    }
    private List<Car> cars = new ArrayList<>();
    private Car selectedCar;

    /**
     * Adds a car to the garage.
     * @param car The car to add
     * @return true if the car was successfully added, false otherwise
     */
    public boolean addCar(Car car) {
        if (cars.size() >= 5) {
            return false;
        }
        return cars.add(car);
    }

    /**
     * Removes a car from the garage.
     * @param car The car to remove
     * @return true if the car was successfully removed, false otherwise
     */
    public boolean removeCar(Car car) {
        if (cars.size() <= 1) {
            return false;
        }
        boolean removed = cars.remove(car);

        if (removed && car == selectedCar) {
            // If the removed car was the selected car, set selectedCar to null
            selectedCar = null;
        }
        return removed;
    }

    /**
     * Gets the list of cars in the garage.
     * @return The list of cars
     */
    public List<Car> getCars() {
        return cars;
    }

    /**
     * Gets the currently selected car for the race.
     * @return The selected car
     */
    public Car getSelectedCar() {
        return selectedCar;
    }

    /**
     * Sets the currently selected car.
     * Car must have condition above 20% to be selected for race.
     * @param car The car to select
     * @return true if the car was successfully selected, false otherwise
     */
    public boolean selectCar(Car car) {
        if (!cars.contains(car)) {
            return false;
        }
        // Check if car condition is above 20%
        if (car.getCondition() <= 20) {
            return false;
        }
        selectedCar = car;
        return true;
    }

    /**
     * Repairs a car, restoring its condition to 100%.
     * The repair cost is based on how damaged the car is.
     * @param car The car to repair
     * @param playerMoney The player's current money
     * @return The cost of the repair, or -1 if the repair failed
     */
    public double repairCar(Car car, double playerMoney) {
        if (!cars.contains(car)) {
            return -1;
        }
        // Calculate repair cost based on condition
        // More damage = higher cost
        // Base cost is 50% of car's original price when fully damaged
        double repairCost = (100 - car.getCondition()) * (car.getCost() * 0.005);

        // If car is already at 100% condition, no repair needed
        if (car.getCondition() >= 100) {
            return 0;
        }
        // Check if player has enough money
        if (playerMoney < repairCost) {
            return -1;
        }
        // Repair the car
        car.setCondition(100);
        return repairCost;
    }

    /**
     * Checks if any car in the garage is usable (condition > 20%).
     * @return true if at least one car is usable, false otherwise
     */
    public boolean hasUsableCar() {
        for (Car car : cars) {
            if (car.getCondition() > 20) {
                return true;
            }
        }
        return false;
    }

    /**
     * Calculates the minimum cost to repair any car to usable condition (above 20%)
     * @return The minimum repair cost, or Double.MAX_VALUE if no cars can be repaired
     */
    public double getMinimumRepairCost() {
        double minCost = Double.MAX_VALUE;

        for (Car car : cars) {
            if (car.getCondition() <= 20) {
                // Calculate cost to repair to 21% condition
                double repairNeeded = 21 - car.getCondition();
                double cost = repairNeeded * (car.getCost() * 0.001);
                minCost = Math.min(minCost, cost);
            }
        }
        return minCost;
    }
}
