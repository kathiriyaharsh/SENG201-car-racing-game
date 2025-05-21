package seng201.team092.gui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import seng201.team092.GameEnvironment;
import seng201.team092.models.Car;
import java.io.IOException;

/**
 * Controller for the Game Summary screen.
 * Displays the final game statistics when the game is over.
 * @author Harsh Kathiriya
 */
public class GameSummaryController {

    /**
     * Creates a new instance of GameSummaryController.
     */
    public GameSummaryController() {
        //Present only to provide Javadoc and avoid warnings
    }

    @FXML private Label gameOverReasonLabel;
    @FXML private TextArea summaryTextArea;

    private GameEnvironment gameEnvironment;

    /**
     * Initializes the controller with the game environment.
     * @param gameEnvironment The central game environment
     */
    public void init(GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;

        // Set the game over reason
        String reason = gameEnvironment.getGameOverReason();
        gameOverReasonLabel.setText(reason);

        // Generate and display the game summary
        displayGameSummary();
    }

    /**
     * Generates and displays the game summary.
     */
    private void displayGameSummary() {
        StringBuilder summary = new StringBuilder();

        // Player info
        summary.append("Player: ").append(gameEnvironment.getPlayer().getName()).append("\n\n");

        // Season info
        int racesCompleted = gameEnvironment.getRaceService().getRacesCompleted();
        int seasonLength = gameEnvironment.getPlayer().getSeasonLength();
        int totalRacesParticipated = gameEnvironment.getRaceService().getRaceResults().size();
        summary.append("Season Length: ").append(seasonLength).append(" races\n");
        summary.append("Races Participated: ").append(totalRacesParticipated).append("\n");
        summary.append("Races Completed: ").append(racesCompleted).append("\n\n");

        // Average position info
        double averagePosition = gameEnvironment.getRaceService().getAveragePosition();
        summary.append("Average Position: ").append(String.format("%.2f", averagePosition)).append("\n");

        // Prize info
        double totalPrizeMoney = gameEnvironment.getRaceService().getTotalPrizeMoney();
        summary.append("Total Prize Money: $").append(String.format("%.2f", totalPrizeMoney)).append("\n");
        summary.append("Final Balance: $").append(String.format("%.2f", gameEnvironment.getPlayer().getMoney())).append("\n\n");

        // Car condition info if game ended due to no usable cars
        String gameOverReason = gameEnvironment.getGameOverReason();
        if (gameOverReason != null && gameOverReason.equals("No Usable Cars")) {
            summary.append("Game ended because all cars were below 20% condition\n");
            summary.append("and you didn't have enough money to repair or buy a new car.\n\n");

            // List all cars and their conditions
            summary.append("Your cars:\n");
            for (Car car : gameEnvironment.getGarageService().getCars()) {
                summary.append("- ").append(car.getName()).append(": ")
                       .append(String.format("%.1f", car.getCondition())).append("% condition\n");
            }
            summary.append("\n");
        }

        // Difficulty
        summary.append("Difficulty: ").append(gameEnvironment.getPlayer().isHardDifficulty() ? "Hard" : "Easy").append("\n\n");

        // Final message
        summary.append("Thank you for playing Cross Country Race!");

        // Set the summary text
        summaryTextArea.setText(summary.toString());
    }

    /**
     * Handles the new game button click.
     * Resets the game state and starts a new game by loading the setup screen.
     * @throws IOException if the FXML file fails to load.
     */
    @FXML
    public void handleNewGame() throws IOException {
        // Reset the game state before starting a new game
        gameEnvironment.resetGameState();

        // Load the setup screen
        gameEnvironment.loadSetupScreen();
    }

    /**
     * Handles the exit button click.
     * Exits the application.
     */
    @FXML
    public void handleExit() {
        Platform.exit();
    }
}
