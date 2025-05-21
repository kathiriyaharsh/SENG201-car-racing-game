package seng201.team092.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import seng201.team092.GameEnvironment;
import java.io.IOException;

/**
 * Controller for the Startup.fxml window
 * @author Harsh Kathiriya
 */
public class StartupController {

    /**
     * Creates a new instance of StartupController.
     */
    public StartupController() {
        //Present only to provide Javadoc and avoid warnings
    }

    @FXML private Button startButton;

    private GameEnvironment gameEnvironment;

    /**
     * Initialize the window
     * @param gameEnvironment The central game environment
     */
    public void init(GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;
    }

    /**
     * Handles the start button click.
     * Opens the setup screen.
     * @throws IOException if the FXML file fails to load.
     */
    @FXML
    public void startGame() throws IOException {
        gameEnvironment.loadSetupScreen();
    }
}
