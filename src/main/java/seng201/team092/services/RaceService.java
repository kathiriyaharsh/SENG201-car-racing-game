package seng201.team092.services;

import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import seng201.team092.gui.FuelStopController;
import seng201.team092.models.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class for managing races.
 * Provides methods for generating races, simulating races and tracking race results.
 * @author Harsh Kathiriya
 */
public class RaceService {

    /**
     * Creates a new instance of RaceService.
     */
    public RaceService() {
        //Present only to provide Javadoc and avoid warnings
    }
    private List<Race> availableRaces = new ArrayList<>();
    private List<RaceResult> raceResults = new ArrayList<>();
    private int racesCompleted = 0;
    private int racesParticipated = 0;

    private static final double LOST_TIME = 0.9; // Hours lost when refueling

    /**
     * Initializes the race service with a set of races.
     * @param isHardDifficulty Whether the game is in hard difficulty mode
     */
    public void initializeRaces(boolean isHardDifficulty) {
        // Clear existing races
        availableRaces.clear();
        // Generate races
        generateRaces(isHardDifficulty);
    }

    /**
     * Generates a set of races.
     * @param isHardDifficulty Whether the game is in hard difficulty mode
     */
    private void generateRaces(boolean isHardDifficulty) {
        // Apply difficulty modifier to prize money
        double prizeModifier = isHardDifficulty ? 0.8 : 1.0;

        // Create races
        Race desertRally = new Race("Desert Rally", 8, 10, 5000 * prizeModifier);
        Race mountainChallenge = new Race("Mountain Challenge", 10, 8, 7000 * prizeModifier);
        Race coastalRun = new Race("Coastal Run", 6, 12, 4000 * prizeModifier);
        Race forestTrail = new Race("Forest Trail", 7, 9, 4500 * prizeModifier);
        Race cityCircuit = new Race("City Circuit", 5, 15, 3500 * prizeModifier);

        // Add routes to races

        // Desert Rally routes
        desertRally.addRoute(new RaceRoute(
            "Sand Dunes", 
            "A challenging route through massive sand dunes. Very hard on fuel economy but relatively straight.",
            400, 3, 8, 0.9, 0.7, 0.8, 0.6
        ));
        desertRally.addRoute(new RaceRoute(
            "Rocky Path", 
            "A more stable but winding path through rocky terrain. Better for fuel but requires good handling.",
            350, 2, 7, 0.8, 0.9, 0.9, 0.8
        ));

        // Mountain Challenge routes
        mountainChallenge.addRoute(new RaceRoute(
            "Steep Climb", 
            "A direct route with steep inclines. Very demanding on the engine and fuel.",
            300, 2, 9, 0.7, 0.8, 0.7, 0.5
        ));
        mountainChallenge.addRoute(new RaceRoute(
            "Winding Pass", 
            "A longer but less steep route with many turns. Requires excellent handling.",
            400, 3, 8, 0.8, 0.6, 0.8, 0.7
        ));
        mountainChallenge.addRoute(new RaceRoute(
            "Scenic Route", 
            "The longest but easiest route. Good for cars with poor handling or reliability.",
            500, 4, 6, 0.9, 0.9, 0.9, 0.8
        ));

        // Coastal Run routes
        coastalRun.addRoute(new RaceRoute(
            "Beach Path", 
            "A route along the beach. Soft sand affects speed and handling.",
            350, 2, 7, 0.8, 0.7, 0.9, 0.7
        ));
        coastalRun.addRoute(new RaceRoute(
            "Cliff Road", 
            "A paved road along the cliffs. Fast but dangerous with sharp turns.",
            300, 1, 8, 1.0, 0.6, 0.7, 0.9
        ));

        // Forest Trail routes
        forestTrail.addRoute(new RaceRoute(
            "Dense Forest", 
            "A narrow path through dense forest. Requires precise handling.",
            320, 2, 8, 0.7, 0.6, 0.8, 0.8
        ));
        forestTrail.addRoute(new RaceRoute(
            "Logging Road", 
            "A wider dirt road used by logging trucks. Rough but more direct.",
            280, 1, 7, 0.8, 0.8, 0.7, 0.7
        ));

        // City Circuit routes
        cityCircuit.addRoute(new RaceRoute(
            "Downtown", 
            "A route through the busy downtown area. Many sharp turns and traffic.",
            250, 1, 6, 0.9, 0.6, 0.9, 0.8
        ));
        cityCircuit.addRoute(new RaceRoute(
            "Highway", 
            "A route using the city's highways. Fast but with limited fuel stops.",
            300, 1, 5, 1.1, 0.9, 0.8, 0.7
        ));

        // Add races to available races
        availableRaces.add(desertRally);
        availableRaces.add(mountainChallenge);
        availableRaces.add(coastalRun);
        availableRaces.add(forestTrail);
        availableRaces.add(cityCircuit);
    }

    /**
     * Refreshes the available races.
     * @param isHardDifficulty Whether the game is in hard difficulty mode
     */
    public void refreshRaces(boolean isHardDifficulty) {
        initializeRaces(isHardDifficulty);
    }

    /**
     * Gets the list of available races.
     * @return The list of available races
     */
    public List<Race> getAvailableRaces() {
        return availableRaces;
    }

    /**
     * Gets the list of race results.
     * @return The list of race results
     */
    public List<RaceResult> getRaceResults() {
        return raceResults;
    }

    /**
     * Gets the number of races completed.
     * @return The number of races completed
     */
    public int getRacesCompleted() {
        return racesCompleted;
    }

    /**
     * Gets the number of races participated in.
     * @return The number of races participated in
     */
    public int getRacesParticipated() {
        return racesParticipated;
    }

    /**
     * Increments the number of races completed.
     */
    public void incrementRacesCompleted() {
        racesCompleted++;
    }

    /**
     * Simulates a race with the given car on the given route.
     * @param race The race to simulate
     * @param route The route to take
     * @param car The car to use
     * @return The race result
     */
    public RaceResult simulateRace(Race race, RaceRoute route, Car car) {

        // Increment races participated
        racesParticipated++;

        // Calculate effective car stats for this route
        int effectiveSpeed = route.calculateEffectiveSpeed(car);
        int effectiveHandling = route.calculateEffectiveHandling(car);
        int effectiveFuelEconomy = route.calculateEffectiveFuelEconomy(car);

        // Initialize race variables
        double distanceTraveled = 0;
        double currentFuel = effectiveFuelEconomy;
        double totalTime = 0;
        double refuelTimeCost = LOST_TIME;
        boolean ranOutOfFuel = false;

        // Calculate fuel stop distances
        int numFuelStops = route.getFuelStops();
        double distanceBetweenStops = (double) route.getDistance() / (numFuelStops + 1);
        double[] fuelStopDistances = new double[numFuelStops];
        for (int i = 0; i < numFuelStops; i++) {
            fuelStopDistances[i] = (i + 1) * distanceBetweenStops;
        }

        // Simulate the race segment by segment
        for (int segment = 0; segment <= numFuelStops; segment++) {
            double segmentEndDistance = segment < numFuelStops ? fuelStopDistances[segment] : route.getDistance();
            double segmentDistance = segmentEndDistance - distanceTraveled;

            // Check if we have enough fuel for this segment
            if (currentFuel < segmentDistance) {
                ranOutOfFuel = true;
                break;
            }

            // Calculate time for this segment
            double segmentTime = (segmentDistance / effectiveSpeed);

            // Adjust time based on handling (better handling = less time lost on turns)
            double handlingFactor = 1.0 - (effectiveHandling / 200.0); // 0.5 to 1.0
            segmentTime *= (1 + handlingFactor);

            totalTime += segmentTime;
            distanceTraveled = segmentEndDistance;
            currentFuel -= segmentDistance;

            // If we reached a fuel stop (and not the finish line), handle refueling
            if (segment < numFuelStops) {
                // Calculate distance to next fuel stop or finish line
                double distanceToNext = segment < numFuelStops - 1 ? 
                    fuelStopDistances[segment + 1] - distanceTraveled : 
                    route.getDistance() - distanceTraveled;

                // Show fuel stop dialog
                boolean shouldRefuel = showFuelStopDialog(car, route, currentFuel, distanceToNext, refuelTimeCost);

                if (shouldRefuel) {
                    currentFuel = effectiveFuelEconomy; // Full tank
                    totalTime += refuelTimeCost; // Add time penalty
                }
            }
        }

        // Handle race outcome
        if (ranOutOfFuel) {
            // Reduce the car condition
            reduceCarCondition(car, route);

            RaceResult result = new RaceResult(race, route, car, "Ran out of fuel");
            raceResults.add(result);
            return result;
        }


        // Determine position (1 to entries+1)
        // Better performance = better position
        int currentPerformance = car.calculatePerformance();
        int position = 1 + (race.getEntries() * (100 - currentPerformance)) / 100;
        position = Math.max(1, Math.min(race.getEntries() + 1, position));


        if (car.getCondition() < 100) {
            // Simulate what the performance would have been at 100% condition
            double currentCondition = car.getCondition();
            car.setCondition(100); // Temporarily fake condition to 100
            int basePerformance = car.calculatePerformance();
            car.setCondition(currentCondition);

            int performanceDrop = Math.max(0, basePerformance - currentPerformance);
            double performancePenalty = 1.0 + (performanceDrop / 100.0);
            totalTime *= performancePenalty;
        }

        // Check if race time exceeds race duration
        if (totalTime > race.getHours()) {
            // Reduce the car condition
            reduceCarCondition(car, route);

            RaceResult result = new RaceResult(race, route, car, "Did not finish within time limit");
            raceResults.add(result);
            return result;
        }

        // Reduce the car condition
        reduceCarCondition(car, route);

        // Create race result
        RaceResult result = new RaceResult(race, route, car, position, totalTime);

        // Add to race results
        raceResults.add(result);

        // Increment races completed
        racesCompleted++;
        return result;
    }

    /**
     * Shows the fuel stop dialog and returns the player's decision.
     * @param car The car being used
     * @param route The route being taken
     * @param currentFuel The current fuel level
     * @param distanceToNext The distance to the next fuel stop
     * @param refuelTimeCost The time cost for refueling
     * @return true if the player chose to refuel, false otherwise
     */
    private boolean showFuelStopDialog(Car car, RaceRoute route, double currentFuel, double distanceToNext, double refuelTimeCost) {
        try {
            // Load the fuel stop dialog
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/FuelStop.fxml"));
            if (loader.getLocation() == null) {
                throw new Exception("FuelStop.fxml resource not found");
            }
            Parent root = loader.load();
            FuelStopController controller = loader.getController();
            controller.init(car, route, currentFuel, distanceToNext, refuelTimeCost);

            // Create and show the dialog
            Stage dialogStage = new Stage();
            dialogStage.setOnCloseRequest(Event::consume); // Disable the "X" button
            dialogStage.initModality(Modality.APPLICATION_MODAL); // Blocks input to all others screen in app
            dialogStage.setTitle("Fuel Stop");
            dialogStage.setResizable(false);
            dialogStage.setScene(new Scene(root));
            dialogStage.showAndWait();

            // Return the player's decision
            return controller.didRefuel();
        } catch (Exception e) {
            // Make a simple decision based on fuel level
            return currentFuel < distanceToNext;
        }
    }


    /**
     * Gets the average position across all completed races.
     * @return The average position, or 0 if no races have been completed
     */
    public double getAveragePosition() {
        if (raceResults.isEmpty()) {
            return 0;
        }
        int sum = 0;
        int count = 0;

        for (RaceResult result : raceResults) {
            if (result.isCompleted()) {
                sum += result.getPosition();
                count++;
            }
        }

        return count > 0 ? (double) sum / count : 0;
    }

    /**
     * Gets the total prize money earned across all races.
     * @return The total prize money
     */
    public double getTotalPrizeMoney() {
        double total = 0;
        for (RaceResult result : raceResults) {
            total += result.getPrizeMoney();
        }
        return total;
    }

    /**
     * Reduces a car's condition based on race factors.
     * @param car The car to reduce condition for
     * @param route The route that was taken
     */
    private void reduceCarCondition(Car car, RaceRoute route) {
        // Base condition reduction
        double conditionReduction = 8.0;

        // Factor 1: Race difficulty (harder race = more wear)
        // Use route difficulty as a proxy for race difficulty
        double difficultyFactor = route.getDifficulty() / 10.0; // Normalize to 0-1
        conditionReduction += difficultyFactor * 7.0; // Add 0-7% based on difficulty

        // Factor 2: Route conditions (rougher route = more wear)
        // Use route multipliers as a proxy for roughness
        // Lower multipliers mean rougher conditions
        double handlingEffect = (1.0 - route.getHandlingMultiplier()) * 3.0; // More impact when handling is reduced
        double speedEffect = (1.0 - route.getSpeedMultiplier()) * 3.0; // More impact when speed is reduced
        double routeConditionFactor = (handlingEffect + speedEffect) / 2.0; // Average the effects
        conditionReduction += routeConditionFactor * 6.0; // Add 0-6% based on route conditions

        // Factor 3: Race length (longer race = more wear)
        // Use route distance as a proxy for length
        double distanceFactor = route.getDistance() / 500.0; // Normalize
        conditionReduction += distanceFactor * 6.0; // Add 0-6% based on distance

        // Cap the reduction between 8% and 40%
        conditionReduction = Math.max(8.0, Math.min(40.0, conditionReduction));

        // Apply the reduction
        double newCondition = car.getCondition() - conditionReduction;
        car.setCondition(newCondition);
    }
}
