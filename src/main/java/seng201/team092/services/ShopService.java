package seng201.team092.services;

import seng201.team092.models.Car;
import seng201.team092.models.Player;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class for the shop functionality.
 * Provides methods for buying and selling cars.
 * @author Harsh Kathiriya
 */
public class ShopService {

    /**
     * Creates a new instance of ShopService.
     */
    public ShopService() {
        //Present only to provide Javadoc and avoid warnings
    }
    private List<Car> availableCars = new ArrayList<>();

    /**
     * Initializes the shop with a set of cars.
     * @param isHardDifficulty Whether the game is in hard difficulty mode
     */
    public void initializeShop(boolean isHardDifficulty) {
        // Clear existing items
        availableCars.clear();
        // Add cars
        generateCars(isHardDifficulty);
    }

    /**
     * Generates a set of cars for the shop.
     * @param isHardDifficulty Whether the game is in hard difficulty mode
     */
    private void generateCars(boolean isHardDifficulty) {
        // Apply difficulty modifier to prices
        double priceModifier = isHardDifficulty ? 1.2 : 1.0;

        // Add the 9 predefined cars
        availableCars.add(new Car("EcoDrive Pro", 170, 75, 98, 420, 5000 * priceModifier));
        availableCars.add(new Car("Ironclad MK4", 160, 85, 95, 360, 5000 * priceModifier));
        availableCars.add(new Car("Dust Runner", 200, 90, 90, 290, 5500 * priceModifier));
        availableCars.add(new Car("Trailblazer X", 180, 90, 80, 270, 5200 * priceModifier));
        availableCars.add(new Car("Storm Cruiser", 190, 95, 88, 310, 6100 * priceModifier));
        availableCars.add(new Car("Falcon GT", 440, 85, 75, 280, 6500 * priceModifier));
        availableCars.add(new Car("Speedster V12", 240, 70, 85, 300, 6300 * priceModifier));
        availableCars.add(new Car("Nitro Phantom", 260, 60, 75, 250, 6700 * priceModifier));
        availableCars.add(new Car("Turbo Lynx", 250, 65, 72, 260, 6400 * priceModifier));
    }

    /**
     * Refreshes the shop with a new set of cars.
     * @param isHardDifficulty Whether the game is in hard difficulty mode
     */
    public void refreshShop(boolean isHardDifficulty) {
        initializeShop(isHardDifficulty);
    }

    /**
     * Gets the list of available cars in the shop.
     * @return The list of available cars
     */
    public List<Car> getAvailableCars() {
        return availableCars;
    }

    /**
     * Buys a car from the shop.
     * @param player The player buying the car
     * @param car The car to buy
     * @param garageService The garage service to add the car to
     * @return true if the purchase was successful, false otherwise
     */
    public boolean buyCar(Player player, Car car, GarageService garageService) {
        if (player.getMoney() < car.getCost()) {
            return false;
        }
        if (garageService.getCars().size() >= 5) {
            return false;
        }
        // Deduct the cost from the player's money
        player.setMoney(player.getMoney() - car.getCost());
        // Add the car to the garage
        garageService.addCar(car);
        return true;
    }

    /**
     * Sells a car to the shop.
     * @param player The player selling the car
     * @param car The car to sell
     * @param garageService The garage service to remove the car from
     * @return true if the sale was successful, false otherwise
     */
    public boolean sellCar(Player player, Car car, GarageService garageService) {
        if (garageService.getCars().size() <= 1) {
            return false;
        }
        // Add 70% of the car's value to the player's money
        player.setMoney(player.getMoney() + car.getCost() * 0.7);
        // Remove the car from the garage
        garageService.removeCar(car);
        return true;
    }
}
