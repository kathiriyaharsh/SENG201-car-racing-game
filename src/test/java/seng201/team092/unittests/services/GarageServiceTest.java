package seng201.team092.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team092.models.Car;
import seng201.team092.services.GarageService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the GarageService class.
 * @author Harsh Kathiriya
 */
public class GarageServiceTest {

    private GarageService garageService;
    private Car testCar1;
    private Car testCar2;
    private Car testCar3;
    private Car testCar4;
    private Car testCar5;

    @BeforeEach
    public void setUp() {
        // Create a new garage service for each test
        garageService = new GarageService();

        // Create test cars
        testCar1 = new Car("Test Car 1", 250, 90, 70, 30, 5000);
        testCar2 = new Car("Test Car 2", 180, 60, 85, 50, 6000);
        testCar3 = new Car("Test Car 3", 200, 75, 80, 40, 4500);
        testCar4 = new Car("Test Car 4", 160, 50, 90, 25, 5500);
        testCar5 = new Car("Test Car 5", 180, 70, 75, 60, 5800);

        // Add some cars to the garage
        garageService.addCar(testCar1);
        garageService.addCar(testCar2);
    }

    @Test
    public void testAddCar() {
        // Test adding a car to the garage
        assertTrue(garageService.addCar(testCar3));

        // Check that the car was added
        List<Car> cars = garageService.getCars();
        assertEquals(3, cars.size());
        assertTrue(cars.contains(testCar3));

        // Add more cars
        assertTrue(garageService.addCar(testCar4));
        assertTrue(garageService.addCar(testCar5));

        // Check that all cars were added
        cars = garageService.getCars();
        assertEquals(5, cars.size());

        // Try to add a sixth car (should fail)
        Car testCar6 = new Car("Test Car 6", 220, 85, 75, 35, 60000);
        assertFalse(garageService.addCar(testCar6));

        // Check that the car was not added
        cars = garageService.getCars();
        assertEquals(5, cars.size());
        assertFalse(cars.contains(testCar6));
    }

    @Test
    public void testRemoveCar() {
        // Test removing a car from the garage
        assertTrue(garageService.removeCar(testCar1));

        // Check that the car was removed
        List<Car> cars = garageService.getCars();
        assertEquals(1, cars.size());
        assertFalse(cars.contains(testCar1));
        assertTrue(cars.contains(testCar2));

        // Try to remove the last car (should fail)
        assertFalse(garageService.removeCar(testCar2));

        // Check that the car was not removed
        cars = garageService.getCars();
        assertEquals(1, cars.size());
        assertTrue(cars.contains(testCar2));
    }

    @Test
    public void testSelectCar() {

        // Test selecting a car
        assertTrue(garageService.selectCar(testCar1));
        assertEquals(testCar1, garageService.getSelectedCar());

        // Test selecting another car
        assertTrue(garageService.selectCar(testCar2));
        assertEquals(testCar2, garageService.getSelectedCar());

        // Test selecting a car that's not in the garage
        assertFalse(garageService.selectCar(testCar3));
        assertEquals(testCar2, garageService.getSelectedCar()); // Selection should not change

        // Test selecting a car with low condition
        testCar1.setCondition(10); // Set condition below 20%
        assertFalse(garageService.selectCar(testCar1));
        assertEquals(testCar2, garageService.getSelectedCar()); // Selection should not change
    }


    @Test
    public void testRepairCar() {
        // Damage a car
        testCar1.setCondition(50);

        // Test repairing the car with enough money
        double repairCost = garageService.repairCar(testCar1, 20000);
        assertTrue(repairCost > 0);
        assertEquals(100, testCar1.getCondition());

        // Test repairing a car that's already at 100% condition
        double noRepairCost = garageService.repairCar(testCar1, 20000);
        assertEquals(0, noRepairCost);

        // Test repairing a car with not enough money
        testCar2.setCondition(40);
        double failedRepairCost = garageService.repairCar(testCar2, 10);
        assertEquals(-1, failedRepairCost);
        assertEquals(40, testCar2.getCondition()); // Condition should not change

        // Test repairing a car that's not in the garage
        double invalidRepairCost = garageService.repairCar(testCar3, 20000);
        assertEquals(-1, invalidRepairCost);
    }

    @Test
    public void testHasUsableCar() {
        // Initially, both cars are usable
        assertTrue(garageService.hasUsableCar());

        // Make both cars unusable
        testCar1.setCondition(10);
        testCar2.setCondition(5);

        // Check that there are no usable cars
        assertFalse(garageService.hasUsableCar());

        // Make one car usable
        testCar1.setCondition(21);

        // Check that there is a usable car
        assertTrue(garageService.hasUsableCar());
    }

    @Test
    public void testGetMinimumRepairCost() {
        // Initially, both cars are at 100% condition
        assertEquals(Double.MAX_VALUE, garageService.getMinimumRepairCost());

        // Test with only one car below 20%
        testCar1.setCondition(10);
        testCar2.setCondition(25);

        double testCar1Cost = garageService.getMinimumRepairCost(); //55.0
        double expectedtestCar1Cost = (21 - 10) * (testCar1.getCost() * 0.001); //55.0
        assertEquals(expectedtestCar1Cost, testCar1Cost);

        // Test with both cars below 20%, but testCar1 car needs less repair
        testCar1.setCondition(15);
        testCar2.setCondition(10);

        double bothCarsMinCost = garageService.getMinimumRepairCost(); //30.0

        // The minimum cost should be for the car that needs less repair to reach 21%
        // Calculate both costs
        double testCar1RepairCost = (21 - 15) * (testCar1.getCost() * 0.001); //30.0
        double testCar2RepairCost = (21 - 10) * (testCar2.getCost() * 0.001); //66.0
        assertEquals(testCar1RepairCost, bothCarsMinCost);

        // Set both cars to above 20% condition
        testCar1.setCondition(25);
        testCar2.setCondition(30);

        // Verify that there's no minimum repair cost
        assertEquals(Double.MAX_VALUE, garageService.getMinimumRepairCost()); // 1.7976931348623157e+308
    }
}
