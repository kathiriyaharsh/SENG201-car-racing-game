package seng201.team092.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import seng201.team092.GameEnvironment;
import seng201.team092.models.Car;
import seng201.team092.models.Race;
import seng201.team092.models.RaceRoute;
import seng201.team092.models.RaceResult;
import java.util.List;

/**
 * Controller for the main game screen.
 * Manages the game's main screen including shop, garage, and races.
 * @author Harsh Kathiriya
 */
public class MainGameController {

    /**
     * Creates a new instance of MainGameController.
     */
    public MainGameController() {
        //Present only to provide Javadoc and avoid warnings
    }

    @FXML private Label playerNameLabel;
    @FXML private Label moneyLabel;
    @FXML private Label seasonInfoLabel;
    @FXML private TabPane mainTabPane;
    @FXML private TextArea gameLogTextArea;

    // Shop tab components
    @FXML private GridPane shopCarsGrid;
    @FXML private Label shopItemDetailsLabel;
    @FXML private Button buyButton;
    @FXML private Button sellButton;

    // Garage tab components
    @FXML private GridPane garageCarsGrid;
    @FXML private Label garageItemDetailsLabel;
    @FXML private Button selectCarButton;
    @FXML private Button repairButton;

    // Races tab components
    @FXML private ListView<Race> racesListView;
    @FXML private ListView<RaceRoute> routesListView;
    @FXML private Label raceDetailsLabel;
    @FXML private Label routeDetailsLabel;
    @FXML private Button startRaceButton;

    private GameEnvironment gameEnvironment;

    // Selected items
    private Car selectedShopCar;
    private Car selectedGarageCar;

    /**
     * Initializes the controller with the game environment.
     * @param gameEnvironment The central game environment
     */
    public void init(GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;

        // Initialize services
        gameEnvironment.getShopService().initializeShop(gameEnvironment.getPlayer().isHardDifficulty());
        gameEnvironment.getRaceService().initializeRaces(gameEnvironment.getPlayer().isHardDifficulty());

        // Update UI with player information
        updatePlayerInfo();

        // Initialize game components
        initializeShop();
        initializeGarage();
        initializeRaces();

        // Add initial log message
        addToGameLog("Welcome to the Cross Country Race, " + gameEnvironment.getPlayer().getName() + "!");
        addToGameLog("You have $" + String.format("%.2f", gameEnvironment.getPlayer().getMoney()) + " to start with.");
        addToGameLog("Difficulty: " + (gameEnvironment.getPlayer().isHardDifficulty() ? "Hard" : "Easy"));
        addToGameLog("Season length: " + gameEnvironment.getPlayer().getSeasonLength() + " races");
        addToGameLog("Races participated: " + gameEnvironment.getRaceService().getRacesParticipated() + "/" + gameEnvironment.getPlayer().getSeasonLength());
    }

    /**
     * Updates the player information displayed in the UI.
     */
    private void updatePlayerInfo() {
        playerNameLabel.setText("Player: " + gameEnvironment.getPlayer().getName());
        moneyLabel.setText("Money: $" + String.format("%.2f", gameEnvironment.getPlayer().getMoney()));

        int racesParticipated = gameEnvironment.getRaceService().getRacesParticipated();
        int seasonLength = gameEnvironment.getPlayer().getSeasonLength();
        seasonInfoLabel.setText("Season: " + racesParticipated + "/" + seasonLength + " races participated");

        // Check if the season is over
        if (racesParticipated >= seasonLength) {
            try {
                gameEnvironment.setGameOverReason("Season Complete");
                gameEnvironment.loadGameSummaryScreen();
            } catch (Exception e) {
                addToGameLog("Error loading game summary: " + e.getMessage());
            }
        }

        // Check if game is over due to no usable cars
        if (isGameOverDueToNoCars()) {
            try {
                String reason = "No Usable Cars";
                gameEnvironment.setGameOverReason(reason);
                addToGameLog("Game over: No usable cars and not enough money to repair or buy a new one.");
                gameEnvironment.loadGameSummaryScreen();
            } catch (Exception e) {
                addToGameLog("Error loading game summary: " + e.getMessage());
            }
        }
    }

    /**
     * Checks if the game is over due to no usable cars.
     * Game is over if all cars are below 20% condition and
     * the player doesn't have enough money to either:
     * repair any car below 20% or buy a new car
     * @return true if game is over due to no usable cars, false otherwise
     */
    private boolean isGameOverDueToNoCars() {
        // Check if any car has condition > 20%
        if (gameEnvironment.getGarageService().hasUsableCar()) {
            return false;
        }

        // If no usable cars, check if player can repair any car
        double repairCost = gameEnvironment.getGarageService().getMinimumRepairCost();
        if (gameEnvironment.getPlayer().getMoney() >= repairCost) {
            return false;
        }

        // Check if player can buy a new car
        double cheapestCarCost = Double.MAX_VALUE;
        for (Car car : gameEnvironment.getShopService().getAvailableCars()) {
            cheapestCarCost = Math.min(cheapestCarCost, car.getCost());
        }

        // If player can afford the cheapest car, game is not over
        return gameEnvironment.getPlayer().getMoney() < cheapestCarCost;
    }

    /**
     * Returns the appropriate style string for a car button based on the car name.
     * @param carName The name of the car
     * @return The style string for the car button
     */
    private String getCarButtonStyle(String carName) {
        return switch (carName) {
            case "EcoDrive Pro" ->
                    "-fx-background-color: #f0f8ff; -fx-border-color: #4682b4; -fx-border-width: 2; -fx-border-radius: 5;";
            case "Ironclad MK4" ->
                    "-fx-background-color: #f0fff0; -fx-border-color: #228b22; -fx-border-width: 2; -fx-border-radius: 5;";
            case "Dust Runner" ->
                    "-fx-background-color: #ffe4c4; -fx-border-color: #d2691e; -fx-border-width: 2; -fx-border-radius: 5;";
            case "Storm Cruiser" ->
                    "-fx-background-color: #e6e6fa; -fx-border-color: #483d8b; -fx-border-width: 2; -fx-border-radius: 5;";
            case "Falcon GT" ->
                    "-fx-background-color: #fff0f5; -fx-border-color: #db7093; -fx-border-width: 2; -fx-border-radius: 5;";
            case "Turbo Lynx" ->
                    "-fx-background-color: #fffacd; -fx-border-color: #daa520; -fx-border-width: 2; -fx-border-radius: 5;";
            case "Trailblazer X" ->
                    "-fx-background-color: #e0ffff; -fx-border-color: #5f9ea0; -fx-border-width: 2; -fx-border-radius: 5;";
            case "Speedster V12" ->
                    "-fx-background-color: #ffdead; -fx-border-color: #cd853f; -fx-border-width: 2; -fx-border-radius: 5;";
            case "Nitro Phantom" ->
                    "-fx-background-color: #f5f5dc; -fx-border-color: #bdb76b; -fx-border-width: 2; -fx-border-radius: 5;";
            default ->
                    "-fx-background-color: #f5f5f5; -fx-border-color: #a9a9a9; -fx-border-width: 2; -fx-border-radius: 5;";
        };
    }

    /**
     * Initializes the shop tab.
     */
    private void initializeShop() {
        // Clear the car grid
        shopCarsGrid.getChildren().clear();

        // Get available cars from the shop service
        List<Car> availableCars = gameEnvironment.getShopService().getAvailableCars();

        // Fill up the grid with car buttons
        int row = 0;
        int col = 0;
        for (Car car : availableCars) {
            // Create a button for the car
            Button carButton = new Button(car.getName());
            carButton.setPrefWidth(110);
            carButton.setPrefHeight(70);
            carButton.setWrapText(true);

            // Style the button based on car name
            carButton.setStyle(getCarButtonStyle(car.getName()));

            // Add event handler to display car details when clicked
            final Car selectedCar = car;
            carButton.setOnAction(event -> {
                shopItemDetailsLabel.setText("Name: " + selectedCar.getName() + "\n" +
                        "Speed: " + selectedCar.getSpeed() + " km/h\n" +
                        "Handling: " + selectedCar.getHandling() + "\n" +
                        "Reliability: " + selectedCar.getReliability() + "%\n" +
                        "Fuel Economy: " + selectedCar.getFuelEconomy() + " km\n" +
                        "Cost: $" + String.format("%.2f", selectedCar.getCost()));

                // Enable the buy button
                buyButton.setDisable(false);

                // Store the selected car for buying
                selectedShopCar = selectedCar;
                selectedGarageCar = null;
            });

            // Add the button to the grid
            shopCarsGrid.add(carButton, col, row);

            // Update row and column for next car
            col++;
            if (col >= 3) {
                col = 0;
                row++;
            }
        }
        // Disable buy button initially
        buyButton.setDisable(true);
    }

    /**
     * Initializes the garage tab.
     */
    private void initializeGarage() {
        // Clear the garage grid
        garageCarsGrid.getChildren().clear();

        // Get cars from the garage service
        List<Car> garageCars = gameEnvironment.getGarageService().getCars();
        Car selectedCar = gameEnvironment.getGarageService().getSelectedCar();

        // Fill up the grid with car buttons
        int row = 0;
        int col = 0;
        for (Car car : garageCars) {
            // Create a button for the car
            Button carButton = new Button(car.getName());
            carButton.setPrefWidth(100);
            carButton.setPrefHeight(70);
            carButton.setWrapText(true);

            // Style the button based on car name
            String baseStyle = getCarButtonStyle(car.getName());

            // Highlight the selected car
            if (car == selectedCar) {
                carButton.setStyle(baseStyle + "-fx-border-width: 4;");
            } else {
                carButton.setStyle(baseStyle);
            }

            // Add event handler to display car details when clicked
            final Car clickedCar = car;
            carButton.setOnAction(event -> {
                garageItemDetailsLabel.setText("Name: " + clickedCar.getName() + "\n" +
                        "Speed: " + clickedCar.getSpeed() + " km/h\n" +
                        "Handling: " + clickedCar.getHandling() + "\n" +
                        "Reliability: " + clickedCar.getReliability() + "%\n" +
                        "Fuel Economy: " + clickedCar.getFuelEconomy() + " km\n" +
                        "Condition: " + String.format("%.1f", clickedCar.getCondition()) + "%\n" +
                        "Cost: $" + String.format("%.2f", clickedCar.getCost()));

                // Enable the select car button, sell button, and repair button
                selectCarButton.setDisable(false);
                sellButton.setDisable(false);
                repairButton.setDisable(false);

                // Store the selected car for selling or selecting
                selectedGarageCar = clickedCar;
                selectedShopCar = null;
            });

            // Add the button to the grid
            garageCarsGrid.add(carButton, col, row);

            // Update row and column for next car
            col++;
            if (col >= 3) {
                col = 0;
                row++;
            }
        }
        // Disable select car, sell, and repair buttons initially
        selectCarButton.setDisable(true);
        sellButton.setDisable(true);
        repairButton.setDisable(true);
    }

    /**
     * Initializes the races tab.
     */
    private void initializeRaces() {
        // Clear the list views
        racesListView.getItems().clear();
        routesListView.getItems().clear();

        // Get available races from the race service
        List<Race> availableRaces = gameEnvironment.getRaceService().getAvailableRaces();

        // Fill up the races list view
        for (Race race : availableRaces) {
            racesListView.getItems().add(race);
        }

        // Add listener to display race details when a race is selected
        racesListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                Race selectedRace = newValue;

                // Display race details
                raceDetailsLabel.setText("Name: " + selectedRace.getName() + "\n" +
                        "Duration: " + selectedRace.getHours() + " hours\n" +
                        "Entries: " + selectedRace.getEntries() + " cars\n" +
                        "Prize Money: $" + String.format("%.2f", selectedRace.getPrizeMoney()));

                // Clear routes list view
                routesListView.getItems().clear();

                // Populate routes list view with routes for the selected race
                for (RaceRoute route : selectedRace.getRoutes()) {
                    routesListView.getItems().add(route);
                }
            }
        });

        // Set cell factory for routes list view to show tooltips with route descriptions
        routesListView.setCellFactory(param -> new ListCell<RaceRoute>() {
            private Tooltip tooltip = new Tooltip();

            @Override
            protected void updateItem(RaceRoute route, boolean empty) {
                super.updateItem(route, empty);

                if (empty || route == null) {
                    setText(null);
                    setTooltip(null);
                } else {
                    setText(route.toString());
                    tooltip.setText(route.getDescription());
                    setTooltip(tooltip);
                }
            }
        });

        // Add listener to display route details when a route is selected
        routesListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                RaceRoute selectedRoute = newValue;

                // Display route details
                routeDetailsLabel.setText("Name: " + selectedRoute.getName() + "\n" +
                        "Distance: " + selectedRoute.getDistance() + " km\n" +
                        "Fuel Stops: " + selectedRoute.getFuelStops() + "\n" +
                        "Difficulty: " + selectedRoute.getDifficulty() + "/10");

                // Enable the start race button
                startRaceButton.setDisable(false);
            }
        });
        // Disable the start race button initially
        startRaceButton.setDisable(true);
    }

    /**
     * Adds a message to the game log.
     * @param message The message to add
     */
    private void addToGameLog(String message) {
        gameLogTextArea.appendText(message + "\n");
    }

    /**
     * Handles the buy button click.
     */
    @FXML
    public void handleBuy() {
        if (selectedShopCar != null) {
            // Buy the selected car
            boolean success = gameEnvironment.getShopService().buyCar(
                gameEnvironment.getPlayer(),
                selectedShopCar,
                gameEnvironment.getGarageService()
            );

            if (success) {
                addToGameLog("Purchased " + selectedShopCar.getName() + " for $" + 
                    String.format("%.2f", selectedShopCar.getCost()));

                // Update UI
                updatePlayerInfo();
                initializeShop();
                initializeGarage();

                // Clear selection
                selectedShopCar = null;
                shopItemDetailsLabel.setText("");
                buyButton.setDisable(true);
            } else {
                addToGameLog("Failed to purchase car. Check your money and garage space.");
            }
        } else {
            addToGameLog("No item selected to buy.");
        }
    }

    /**
     * Handles the sell button click.
     */
    @FXML
    public void handleSell() {
        if (selectedGarageCar != null) {
            // Sell the selected car
            boolean success = gameEnvironment.getShopService().sellCar(
                gameEnvironment.getPlayer(),
                selectedGarageCar,
                gameEnvironment.getGarageService()
            );

            if (success) {
                double sellPrice = selectedGarageCar.getCost() * 0.7; // 70% of original cost
                addToGameLog("Sold " + selectedGarageCar.getName() + " for $" + 
                    String.format("%.2f", sellPrice));

                // Update UI
                updatePlayerInfo();
                initializeShop();
                initializeGarage();

                // Clear selection
                selectedGarageCar = null;
                garageItemDetailsLabel.setText("");
                sellButton.setDisable(true);
            } else {
                addToGameLog("Failed to sell car. You must keep at least one car.");
            }
        } else {
            addToGameLog("No item selected to sell.");
        }
    }

    /**
     * Handles the select car button click.
     */
    @FXML
    public void handleSelectCar() {
        if (selectedGarageCar != null) {
            // Check if car condition is above 20%
            if (selectedGarageCar.getCondition() <= 20) {
                addToGameLog("Cannot select " + selectedGarageCar.getName() + " for racing. Condition is too low (≤ 20%).");
                return;
            }

            // Select the car for racing
            boolean success = gameEnvironment.getGarageService().selectCar(selectedGarageCar);

            if (success) {
                addToGameLog("Selected " + selectedGarageCar.getName() + " for racing.");

                // Update UI to show the selected car
                initializeGarage();

                // Clear selection
                selectedGarageCar = null;
                garageItemDetailsLabel.setText("");
                selectCarButton.setDisable(true);
                sellButton.setDisable(true);
                repairButton.setDisable(true);
            } else {
                addToGameLog("Failed to select car.");
            }
        } else {
            addToGameLog("No car selected.");
        }
    }

    /**
     * Handles the repair button click.
     */
    @FXML
    public void handleRepair() {
        if (selectedGarageCar != null) {
            // Calculate repair cost
            double repairCost = gameEnvironment.getGarageService().repairCar(
                selectedGarageCar, 
                gameEnvironment.getPlayer().getMoney()
            );

            if (repairCost > 0) {
                // Deduct repair cost from player's money
                gameEnvironment.getPlayer().setMoney(
                    gameEnvironment.getPlayer().getMoney() - repairCost
                );

                addToGameLog("Repaired " + selectedGarageCar.getName() + " for $" + 
                    String.format("%.2f", repairCost) + ".");

                // Update UI
                updatePlayerInfo();
                initializeGarage();

                // Update the details label with the repaired car's info
                garageItemDetailsLabel.setText(
                    "Name: " + selectedGarageCar.getName() + "\n" +
                    "Speed: " + selectedGarageCar.getSpeed() + " km/h\n" +
                    "Handling: " + selectedGarageCar.getHandling() + "\n" +
                    "Reliability: " + selectedGarageCar.getReliability() + "%\n" +
                    "Fuel Economy: " + selectedGarageCar.getFuelEconomy() + " km\n" +
                    "Condition: " + String.format("%.1f", selectedGarageCar.getCondition()) + "%\n" +
                    "Cost: $" + String.format("%.2f", selectedGarageCar.getCost())
                );
            } else if (repairCost == 0) {
                addToGameLog(selectedGarageCar.getName() + " is already in perfect condition.");
            } else {
                addToGameLog("Cannot afford to repair " + selectedGarageCar.getName() + ".");
            }
        } else {
            addToGameLog("No car selected for repair.");
        }
    }

    /**
     * Handles the start race button click.
     */
    @FXML
    public void handleStartRace() {
        // Get the selected race, route and car
        Race selectedRace = racesListView.getSelectionModel().getSelectedItem();
        RaceRoute selectedRoute = routesListView.getSelectionModel().getSelectedItem();
        Car selectedCar = gameEnvironment.getGarageService().getSelectedCar();

        // Check if race, route, and car are all selected
        if (selectedRace == null || selectedRoute == null || selectedCar == null) {
            StringBuilder message = new StringBuilder("Please select ");
            if (selectedCar == null) {
                message.append("a car for racing in the Garage tab");
                if (selectedRace == null || selectedRoute == null) {
                    message.append(" and ");
                }
            }
            if (selectedRace == null || selectedRoute == null) {
                message.append("a race and route");
            }
            message.append(".");
            addToGameLog(message.toString());
            return;
        }

        // Check if the selected car's condition is still above 20%
        if (selectedCar.getCondition() <= 20) {
            addToGameLog("Cannot race with " + selectedCar.getName() + ". Condition is too low (≤ 20%).");
            addToGameLog("Please select a different car or repair this one.");
            return;
        }

        // Simulate the race
        RaceResult result = gameEnvironment.getRaceService().simulateRace(selectedRace, selectedRoute, selectedCar);

        // Process the race result
        if (result.isCompleted()) {
            // Race completed successfully
            addToGameLog("Race completed! Position: " + result.getPosition() + 
                ", Time: " + String.format("%.2f", result.getTime()) + " hours, " +
                "Prize: $" + String.format("%.2f", result.getPrizeMoney()));

            // Add prize money to player
            gameEnvironment.getPlayer().setMoney(
                gameEnvironment.getPlayer().getMoney() + result.getPrizeMoney()
            );
        } else {
            // Race not completed
            String reason = result.getReason();
            addToGameLog("Race not completed: " + reason);

            // Failure reasons
            if (reason.equals("Ran out of fuel")) {
                addToGameLog("Your car ran out of fuel before reaching the finish line.");
                addToGameLog("Make sure to refuel at fuel stops or choose a car with better fuel economy.");
            } else if (reason.equals("Did not finish within time limit")) {
                addToGameLog("Your car did not finish the race within the time limit.");
                addToGameLog("Consider using a car with better speed or handling for this route.");
            }
        }

        // Update UI
        updatePlayerInfo();

        // Refresh shop and races after a race
        gameEnvironment.getShopService().refreshShop(gameEnvironment.getPlayer().isHardDifficulty());
        gameEnvironment.getRaceService().refreshRaces(gameEnvironment.getPlayer().isHardDifficulty());

        // Reinitialize all tabs
        initializeShop();
        initializeGarage();
        initializeRaces();
    }
}
