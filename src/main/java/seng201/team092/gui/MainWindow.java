package seng201.team092.gui;

import javafx.application.Application;
import javafx.stage.Stage;
import seng201.team092.GameEnvironment;
import java.io.IOException;

/**
 * Class starts the javaFX application window
 * @author Harsh Kathiriya
 */
public class MainWindow extends Application {

    /**
     * Creates a new instance of MainWindow.
     */
    public MainWindow() {
        //Present only to provide Javadoc and avoid warnings
    }
    /**
     * Opens the gui with the fxml content specified in resources/fxml/Startup.fxml
     * @param primaryStage The current fxml stage, handled by javaFX Application class
     * @throws IOException if there is an issue loading fxml file
     */
    @Override
    public void start(Stage primaryStage) throws IOException {
        GameEnvironment gameEnvironment = new GameEnvironment(primaryStage);
        gameEnvironment.loadStartupScreen();
    }
    /**
     * Launches the FXML application
     * @param args command line arguments
     */
    public static void launchWrapper(String [] args) {
        launch(args);
    }
}
