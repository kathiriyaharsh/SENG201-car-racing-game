package seng201.team092.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import seng201.team092.models.Car;
import seng201.team092.models.RaceRoute;

/**
 * Controller for the Fuel Stop dialog box.
 * Allows the player to decide whether to refuel during a race.
 * @author Harsh Kathiriya
 */
public class FuelStopController {

    /**
     * Creates a new instance of FuelStopController.
     */
    public FuelStopController() {
        //Present only to provide Javadoc and avoid warnings
    }

    @FXML private Label fuelStatusLabel;
    @FXML private Label nextStopLabel;
    @FXML private Label timeInfoLabel;
    @FXML private Button refuelButton;
    @FXML private Button continueButton;

    private Car car;
    private RaceRoute route;
    private double currentFuel;
    private double maxFuel;
    private double distanceToNextStop;
    private double refuelTimeCost;
    private boolean refueled;

    /**
     * Initializes the controller with race information.
     * @param car The car being used in the race
     * @param route The route being raced on
     * @param currentFuel The current fuel level in distance units
     * @param distanceToNextStop The distance to the next fuel stop
     * @param refuelTimeCost The time cost for refueling
     */
    public void init(Car car, RaceRoute route, double currentFuel, double distanceToNextStop, double refuelTimeCost) {
        this.car = car;
        this.route = route;
        this.currentFuel = currentFuel;
        this.maxFuel = car.getFuelEconomy();
        this.distanceToNextStop = distanceToNextStop;
        this.refuelTimeCost = refuelTimeCost;
        this.refueled = false;

        // Update UI
        updateFuelStatus();
    }

    /**
     * Updates the fuel status labels in dialog box.
     */
    private void updateFuelStatus() {
        double fuelPercentage = (currentFuel / maxFuel) * 100;
        fuelStatusLabel.setText(String.format("Current Fuel: %.0f km remaining (%.0f%%)", currentFuel, fuelPercentage));
        nextStopLabel.setText(String.format("Distance to Next Fuel Stop: %.0f km", distanceToNextStop));
        timeInfoLabel.setText(String.format("Refueling will cost you %.1f hours of race time", refuelTimeCost));
    }

    /**
     * Handles the refuel button click.
     * Refuels the car and closes the dialog box.
     */
    @FXML
    public void handleRefuel() {
        refueled = true;
        closeDialog();
    }

    /**
     * Handles the continue button click.
     * Continues without refueling and closes the dialog box.
     */
    @FXML
    public void handleContinue() {
        refueled = false;
        closeDialog();
    }

    /**
     * Closes the dialog box.
     */
    private void closeDialog() {
        Stage stage = (Stage) refuelButton.getScene().getWindow();
        stage.close();
    }

    /**
     * Checks if the player choose to refuel.
     * @return true if the player refueled, false otherwise
     */
    public boolean didRefuel() {
        return refueled;
    }
}
