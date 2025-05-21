package seng201.team092.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team092.models.Car;
import seng201.team092.models.Player;
import seng201.team092.services.GarageService;
import seng201.team092.services.ShopService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the ShopService class.
 * @author Harsh Kathiriya
 */
public class ShopServiceTest {
    
    private ShopService shopService;
    private GarageService garageService;
    private Player player;
    
    @BeforeEach
    public void setUp() {
        // Create a new shop service for each test
        shopService = new ShopService();
        
        // Create a garage service
        garageService = new GarageService();
        
        // Create a player with some money
        player = new Player("Test Player", 10, false);
        
        // Initialize the shop with normal difficulty
        shopService.initializeShop(false);

    }
    
    @Test
    public void testInitializeShopWithEasyDifficulty() {
        // Test that the shop is initialized correctly with easy difficulty
        shopService.initializeShop(false);
        List<Car> availableCars = shopService.getAvailableCars();

        // Check specific cars with normal prices
        for (Car car : availableCars) {
            if (car.getName().equals("EcoDrive Pro")) {
                assertEquals(5000, car.getCost());
            } else if (car.getName().equals("Falcon GT")) {
                assertEquals(6500, car.getCost());
            }
        }
    }
    
    @Test
    public void testInitializeShopWithHardDifficulty() {
        // Test that the shop is initialized correctly with hard difficulty
        shopService.initializeShop(true);
        List<Car> availableCars = shopService.getAvailableCars();
        
        // Check specific cars with increased prices
        for (Car car : availableCars) {
            if (car.getName().equals("EcoDrive Pro")) {
                assertEquals(5000 * 1.2, car.getCost());
            } else if (car.getName().equals("Falcon GT")) {
                assertEquals(6500 * 1.2, car.getCost());
            }
        }
    }

    
    @Test
    public void testBuyCar() {
        // Get a car from the shop
        Car carToBuy = shopService.getAvailableCars().getFirst();
        double carCost = carToBuy.getCost(); //5000
        double initialMoney = player.getMoney(); //20000
        
        // Buy the car
        boolean purchaseResult = shopService.buyCar(player, carToBuy, garageService);
        
        // Check that the purchase was successful
        assertTrue(purchaseResult);
        
        // Check that the player's money was reduced
        assertEquals(initialMoney - carCost, player.getMoney());

        
        // Check that the car was added to the garage
        List<Car> garageCars = garageService.getCars();
        assertTrue(garageCars.contains(carToBuy));
        assertEquals(1, garageCars.size());

        // Test when player doesn't have sufficient funds
        player.setMoney(0);
        assertEquals(0, player.getMoney());

        Car car = shopService.getAvailableCars().getFirst();
        double money = player.getMoney();

        // Buy the car
        boolean result = shopService.buyCar(player, car, garageService);

        // Check that the purchase was unsuccessful
        assertFalse(result);

        // Check that the player's money didn't change
        assertEquals(money, player.getMoney());

        // Check that the car wasn't added to the garage
        assertEquals(1, garageService.getCars().size());

        // Test when garage is capacity full
        // Fill up garage with 4 more cars
        for (int i = 0; i < 4; i++) {
            Car tempCar = new Car("Car " + i, 200, 80, 80, 40, 1000);
            garageService.addCar(tempCar);
        }
        // check that garage size is 5
        assertEquals(5, garageService.getCars().size());

        // Attempt to buy a car when garage is full
        player.setMoney(10000);
        Car tempCar = shopService.getAvailableCars().getFirst();
        double carPrice = car.getCost();
        double playersMoney = player.getMoney();

        // Try to buy the car
        boolean tempResult = shopService.buyCar(player, tempCar, garageService);

        // Check that the purchase was unsuccessful
        assertFalse(tempResult);

        // Check that the player's money didn't change
        assertEquals(playersMoney, player.getMoney());

        // Check that the car wasn't added to the garage
        assertEquals(5, garageService.getCars().size());
    }
    
    @Test
    public void testSellCar() {

        // Fill up garage with 2 cars
        for (int i = 0; i < 2; i++) {
            Car tempCar = new Car("Car " + i, 200, 80, 80, 40, 1000);
            garageService.addCar(tempCar);
        }
        // Get the car from the garage
        Car carToSell = garageService.getCars().getFirst();
        double carValue = carToSell.getCost() * 0.7; // 70% of original cost - 700
        double initialMoney = player.getMoney(); // 20000
        
        // Sell the car
        boolean saleResult = shopService.sellCar(player, carToSell, garageService);
        
        // Check that the sale was successful
        assertTrue(saleResult);
        
        // Check that the player's money was increased
        assertEquals(20700, player.getMoney()); // 20000 + 700

        // Check that the car was removed from the garage
        assertFalse(garageService.getCars().contains(carToSell));
        assertEquals(1, garageService.getCars().size());

        // Test when garage has only one car
        Car tempCar = garageService.getCars().getFirst();
        double playersMoney = player.getMoney();

        // Try to sell the last car
        boolean result = shopService.sellCar(player, tempCar, garageService);

        // Check that the sale failed
        assertFalse(result);

        // Check that the player's money was not increased
        assertEquals(playersMoney, player.getMoney());

        // Check that the car was not removed from the garage
        assertTrue(garageService.getCars().contains(tempCar));
        assertEquals(1, garageService.getCars().size());
    }
}