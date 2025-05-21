package seng201.team092.gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.application.Platform;
import seng201.team092.GameEnvironment;
import java.io.IOException;

/**
 * Controller for the Game Setup Screen.
 * @author Harsh Kathiriya
 */
public class SetupScreenController {

    /**
     * Creates a new instance of SetupScreenController.
     */
    public SetupScreenController() {
        //Present only to provide Javadoc and avoid warnings
    }

    @FXML private TextField playerNameField;
    @FXML private Slider seasonLengthSlider;
    @FXML private Label seasonLabel;
    @FXML private RadioButton easyRadioButton;
    @FXML private RadioButton hardRadioButton;
    @FXML private Button nextButton;
    @FXML private Button exitButton;
    @FXML private Label errorLabel;

    private GameEnvironment gameEnvironment;
    private ToggleGroup difficultyGroup;

    /**
     * Initializes the Setup Screen Controller with the game environment.
     * @param gameEnvironment The central game environment
     */
    public void init(GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;

        difficultyGroup = new ToggleGroup();
        easyRadioButton.setToggleGroup(difficultyGroup);
        hardRadioButton.setToggleGroup(difficultyGroup);

        easyRadioButton.setSelected(true);

        // Initialize the season length label with the default value
        updateSeasonLabel();

        // Add listener for player name validation
        playerNameField.textProperty().addListener((observable, oldValue, newValue) -> {
            String playerName = playerNameField.getText().trim();
            boolean isValid = gameEnvironment.getSetupScreenService().validatePlayerName(playerName);
            nextButton.setDisable(!isValid);

            // Error message if name is invalid
            if (!isValid) {
                if (playerName.length() < 3 || playerName.length() > 15) {
                    errorLabel.setText("Name must be between 3 and 15 characters");
                } else {
                    errorLabel.setText("Name must not contain special characters");
                }
            } else {
                errorLabel.setText("");
            }
        });

        // Add listener for season length slider changes
        seasonLengthSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            updateSeasonLabel();
        });

        // Disable the next button initially until a valid name is entered
        nextButton.setDisable(true);
    }

    /**
     * Updates the season label with the current slider value.
     */
    private void updateSeasonLabel() {
        int seasonLength = (int) seasonLengthSlider.getValue();
        seasonLabel.setText(String.valueOf(seasonLength));
    }

    /**
     * Handles the next button click.
     * Creates a player with the entered information and move to the car purchase screen.
     * @throws IOException if the FXML file fails to load.
     */
    @FXML
    public void moveNextStage() throws IOException {
        String playerName = playerNameField.getText().trim();
        int seasonLength = (int) seasonLengthSlider.getValue();
        boolean isHardDifficulty = hardRadioButton.isSelected();

        // Create the player
        gameEnvironment.createPlayer(playerName, seasonLength, isHardDifficulty);

        // Load the car purchase screen
        gameEnvironment.loadCarPurchaseScreen();
    }

    /**
     * Handles the exit button click.
     * Closes the application.
     */
    @FXML
    public void closeApp() {
        Platform.exit();
    }
}
