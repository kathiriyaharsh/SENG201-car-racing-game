package seng201.team092.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import seng201.team092.GameEnvironment;
import seng201.team092.models.Car;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller for the Car Purchase screen.
 * Allows the player to select and purchase maximum 3 cars at the start of the game.
 * @author Harsh Kathiriya
 */
public class CarPurchaseController {

    /**
     * Creates a new instance of CarPurchaseController.
     */
    public CarPurchaseController() {
        //Present only to provide Javadoc and avoid warnings
    }

    @FXML private Label playerNameLabel;
    @FXML private Label moneyLabel;
    @FXML private Label seasonInfoLabel;
    @FXML private Label carNameLabel;
    @FXML private Label carDetailsLabel;
    @FXML private Label selectedCarsLabel;
    @FXML private VBox purchasedCarsContainer;
    @FXML private Label errorLabel;

    @FXML private Button car1Button;
    @FXML private Button car2Button;
    @FXML private Button car3Button;
    @FXML private Button car4Button;
    @FXML private Button car5Button;
    @FXML private Button car6Button;
    @FXML private Button backButton;
    @FXML private Button startGameButton;
    @FXML private Button purchaseButton;

    private GameEnvironment gameEnvironment;
    private String selectedCarName;
    private double selectedCarCost;
    private int selectedCarSpeed;
    private int selectedCarHandling;
    private int selectedCarReliability;
    private int selectedCarFuelEconomy;
    private final List<Car> selectedCars = new ArrayList<>();
    private static final int MAX_CARS = 3;

    /**
     * Initializes the controller with the game environment.
     * @param gameEnvironment The central game environment
     */
    public void init(GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;

        // Update UI with player information
        updatePlayerInfo();
        // Initialize UI elements
        updateSelectedCarsLabel();
        // Clear any error messages
        errorLabel.setText("");
    }

    /**
     * Updates the player information displayed in the UI.
     */
    private void updatePlayerInfo() {
        playerNameLabel.setText("Player: " + gameEnvironment.getPlayer().getName());
        moneyLabel.setText("Money: $" + String.format("%.2f", gameEnvironment.getPlayer().getMoney()));
        seasonInfoLabel.setText("Season: " + gameEnvironment.getPlayer().getSeasonLength() + " races");
    }

    /**
     * Updates the selected cars label with the current car count.
     */
    private void updateSelectedCarsLabel() {
        selectedCarsLabel.setText("Selected Cars: " + selectedCars.size() + "/" + MAX_CARS);

        // Disable purchase button if max cars reached
        purchaseButton.setDisable(selectedCars.size() >= MAX_CARS);
    }

    /**
     * Resets all car button styles to their default.
     */
    private void resetCarButtonStyles() {
        car1Button.setStyle("-fx-background-color: #f0f8ff; -fx-border-color: #4682b4; -fx-border-width: 2; -fx-border-radius: 5;");
        car2Button.setStyle("-fx-background-color: #f0fff0; -fx-border-color: #228b22; -fx-border-width: 2; -fx-border-radius: 5;");
        car3Button.setStyle("-fx-background-color: #ffe4c4; -fx-border-color: #d2691e; -fx-border-width: 2; -fx-border-radius: 5;");
        car4Button.setStyle("-fx-background-color: #e6e6fa; -fx-border-color: #483d8b; -fx-border-width: 2; -fx-border-radius: 5;");
        car5Button.setStyle("-fx-background-color: #fff0f5; -fx-border-color: #db7093; -fx-border-width: 2; -fx-border-radius: 5;");
        car6Button.setStyle("-fx-background-color: #fffacd; -fx-border-color: #daa520; -fx-border-width: 2; -fx-border-radius: 5;");
    }

    /**
     * Handles car selection button clicks.
     * Displays the selected car's information and stores the car's attributes.
     * @param event The action event triggered by the UI
     */
    @FXML
    public void handleCarSelection(javafx.event.ActionEvent event) {
        Button clickedButton = (Button) event.getSource();

        // Reset all button styles first
        resetCarButtonStyles();

        // Add a thicker border to the selected button
        String baseStyle = clickedButton.getStyle();
        String enhancedStyle = baseStyle.replace("-fx-border-width: 2;", "-fx-border-width: 4;");
        clickedButton.setStyle(enhancedStyle);

        // Determine which car was selected based on the button
        if (clickedButton == car1Button) {
            selectedCarName = "EcoDrive Pro";
            selectedCarSpeed = 170;
            selectedCarHandling = 75;
            selectedCarReliability = 98;
            selectedCarFuelEconomy = 420;
            selectedCarCost = 5000.0;
            carNameLabel.setText("Name: EcoDrive Pro");
            carDetailsLabel.setText("Speed: 170 km/h | Handling: 75 | Reliability: 98% | Fuel Economy: 420 km\nCost: $5,000");
        } else if (clickedButton == car2Button) {
            selectedCarName = "Ironclad MK4";
            selectedCarSpeed = 160;
            selectedCarHandling = 85;
            selectedCarReliability = 95;
            selectedCarFuelEconomy = 360;
            selectedCarCost = 5000.0;
            carNameLabel.setText("Name: Ironclad MK4");
            carDetailsLabel.setText("Speed: 160 km/h | Handling: 85 | Reliability: 95% | Fuel Economy: 360 km\nCost: $5,000");
        } else if (clickedButton == car3Button) {
            selectedCarName = "Dust Runner";
            selectedCarSpeed = 200;
            selectedCarHandling = 90;
            selectedCarReliability = 90;
            selectedCarFuelEconomy = 290;
            selectedCarCost = 5500.0;
            carNameLabel.setText("Name: Dust Runner");
            carDetailsLabel.setText("Speed: 200 km/h | Handling: 90 | Reliability: 90% | Fuel Economy: 290 km\nCost: $5,500");
        } else if (clickedButton == car4Button) {
            selectedCarName = "Storm Cruiser";
            selectedCarSpeed = 190;
            selectedCarHandling = 95;
            selectedCarReliability = 88;
            selectedCarFuelEconomy = 310;
            selectedCarCost = 6100.0;
            carNameLabel.setText("Name: Storm Cruiser");
            carDetailsLabel.setText("Speed: 190 km/h | Handling: 95 | Reliability: 88% | Fuel Economy: 310 km\nCost: $6,100");
        } else if (clickedButton == car5Button) {
            selectedCarName = "Falcon GT";
            selectedCarSpeed = 440;
            selectedCarHandling = 85;
            selectedCarReliability = 75;
            selectedCarFuelEconomy = 280;
            selectedCarCost = 6500.0;
            carNameLabel.setText("Name: Falcon GT");
            carDetailsLabel.setText("Speed: 440 km/h | Handling: 85 | Reliability: 75% | Fuel Economy: 280 km\nCost: $6,500");
        } else if (clickedButton == car6Button) {
            selectedCarName = "Turbo Lynx";
            selectedCarSpeed = 250;
            selectedCarHandling = 65;
            selectedCarReliability = 72;
            selectedCarFuelEconomy = 260;
            selectedCarCost = 6400.0;
            carNameLabel.setText("Name: Turbo Lynx");
            carDetailsLabel.setText("Speed: 250 km/h | Handling: 65 | Reliability: 72% | Fuel Economy: 260 km\nCost: $6,400");
        }
        // Clear any error messages
        errorLabel.setText("");
    }

    /**
     * Handles the purchase car button click.
     * Adds the selected car to the player's collection and updates the UI.
     */
    @FXML
    public void handlePurchaseCar() {
        if (selectedCarName == null) {
            errorLabel.setText("Please select a car first!");
            return;
        }

        // Reset all button styles after purchase
        resetCarButtonStyles();

        if (selectedCars.size() >= MAX_CARS) {
            errorLabel.setText("You already have the maximum number of cars!");
            return;
        }

        // Check if player has enough money
        if (gameEnvironment.getPlayer().getMoney() < selectedCarCost) {
            errorLabel.setText("Not enough money to purchase this car!");
            return;
        }

        // Create a new Car object
        Car car = new Car(selectedCarName, selectedCarSpeed, selectedCarHandling, 
                          selectedCarReliability, selectedCarFuelEconomy, selectedCarCost);

        // Add the car to the selected cars list
        selectedCars.add(car);

        // Add the car to the garage
        gameEnvironment.getGarageService().addCar(car);

        // Deduct the cost from the player's money
        double updatedMoney = gameEnvironment.getPlayer().getMoney() - selectedCarCost;
        gameEnvironment.getPlayer().setMoney(updatedMoney);

        // Add the car to the display
        addPurchasedCarToDisplay(selectedCarName);

        // Update the UI
        updateSelectedCarsLabel();
        updatePlayerInfo();

        // Clear any error messages
        errorLabel.setText("");
    }

    /**
     * Adds a purchased car to the display.
     * @param carName The name of car to add
     */
    private void addPurchasedCarToDisplay(String carName) {
        HBox carDisplay = new HBox();
        carDisplay.setSpacing(10);
        carDisplay.setPrefHeight(30);
        carDisplay.setPrefWidth(160);

        // Style the car display based on car name
        switch (carName) {
            case "EcoDrive Pro":
                carDisplay.setStyle("-fx-background-color: #f0f8ff; -fx-border-color: #4682b4; -fx-border-width: 2; -fx-border-radius: 5; -fx-padding: 5;");
                break;
            case "Ironclad MK4":
                carDisplay.setStyle("-fx-background-color: #f0fff0; -fx-border-color: #228b22; -fx-border-width: 2; -fx-border-radius: 5; -fx-padding: 5;");
                break;
            case "Dust Runner":
                carDisplay.setStyle("-fx-background-color: #ffe4c4; -fx-border-color: #d2691e; -fx-border-width: 2; -fx-border-radius: 5; -fx-padding: 5;");
                break;
            case "Storm Cruiser":
                carDisplay.setStyle("-fx-background-color: #e6e6fa; -fx-border-color: #483d8b; -fx-border-width: 2; -fx-border-radius: 5; -fx-padding: 5;");
                break;
            case "Falcon GT":
                carDisplay.setStyle("-fx-background-color: #fff0f5; -fx-border-color: #db7093; -fx-border-width: 2; -fx-border-radius: 5; -fx-padding: 5;");
                break;
            case "Turbo Lynx":
                carDisplay.setStyle("-fx-background-color: #fffacd; -fx-border-color: #daa520; -fx-border-width: 2; -fx-border-radius: 5; -fx-padding: 5;");
                break;
            default:
                carDisplay.setStyle("-fx-background-color: #f5f5f5; -fx-border-color: #a9a9a9; -fx-border-width: 2; -fx-border-radius: 5; -fx-padding: 5;");
                break;
        }

        // Add a label with the car name
        Label carLabel = new Label(carName);
        carLabel.setStyle("-fx-font-weight: bold;");
        carDisplay.getChildren().add(carLabel);

        // Add the car display to the container
        purchasedCarsContainer.getChildren().add(carDisplay);
    }

    /**
     * Handles the back button click.
     * Returns to the setup screen.
     */
    @FXML
    public void handleBack() {
        // Reset all button styles first before going back
        resetCarButtonStyles();

        try {
            gameEnvironment.loadSetupScreen();
        } catch (Exception e) {
            errorLabel.setText("Error returning to setup screen: " + e.getMessage());
        }
    }

    /**
     * Handles the start game button click.
     * Proceeds to the main game screen if at least one car is purchased.
     * @throws IOException if the FXML file fails to load.
     */
    @FXML
    public void handleStartGame() throws IOException {
        if (selectedCars.isEmpty()) {
            errorLabel.setText("Please purchase at least one car before starting the game!");
            return;
        }
        // Reset all button styles first before starting the game
        resetCarButtonStyles();

        // Proceed to main game
        gameEnvironment.loadMainGameScreen();
    }
}
