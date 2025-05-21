package seng201.team092;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import seng201.team092.gui.*;
import seng201.team092.models.Player;
import seng201.team092.services.GarageService;
import seng201.team092.services.RaceService;
import seng201.team092.services.SetupScreenService;
import seng201.team092.services.ShopService;
import java.io.IOException;

/**
 * Central class that manages the game state and controls the flow of the application.
 * Acts as a mediator between controllers and holds all game state.
 * @author Harsh Kathiriya
 */
public class GameEnvironment {
    // Game state
    private Player player;
    private Stage primaryStage;
    private String gameOverReason;

    // Services
    private SetupScreenService setupScreenService;
    private GarageService garageService;
    private RaceService raceService;
    private ShopService shopService;

    /**
     * Creates a new GameEnvironment with the given primary stage.
     * @param primaryStage The primary stage for the application
     */
    public GameEnvironment(Stage primaryStage) {
        this.primaryStage = primaryStage;

        // Initialize services
        this.setupScreenService = new SetupScreenService();
        this.garageService = new GarageService();
        this.raceService = new RaceService();
        this.shopService = new ShopService();
    }

    // Only Getter and Setter for those which are being used in this game
    /**
     * Sets the player.
     * @param player the player to set
     */
    public void setPlayer(Player player) {
        this.player = player;
    }

    /**
     * Returns the player.
     * @return the player
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Returns the setup screen service.
     * @return the setup screen service
     */
    public SetupScreenService getSetupScreenService() {
        return setupScreenService;
    }

    /**
     * Returns the garage service.
     * @return the garage service
     */
    public GarageService getGarageService() {
        return garageService;
    }

    /**
     * Returns the race service.
     * @return the race service
     */
    public RaceService getRaceService() {
        return raceService;
    }

    /**
     * Returns the shop service.
     * @return the shop service
     */
    public ShopService getShopService() {
        return shopService;
    }

    /**
     * Sets the reason the game ended.
     * @param reason the reason for game over
     */
    public void setGameOverReason(String reason) {
        this.gameOverReason = reason;
    }

    /**
     * Returns the reason the game ended.
     * @return the game over reason
     */
    public String getGameOverReason() {
        return gameOverReason;
    }

    /**
     * Loads the startup screen.
     * @throws IOException if the FXML file fails to load.
     */
    public void loadStartupScreen() throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Startup.fxml"));
        Parent root = loader.load();

        StartupController controller = loader.getController();
        controller.init(this);

        Scene scene = new Scene(root);
        root.setStyle("-fx-background-color: #FEF3E2");
        primaryStage.setTitle("Cross Country Race");
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Loads the setup screen.
     * @throws IOException if the FXML file fails to load.
     */
    public void loadSetupScreen() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/SetupScreen.fxml"));
        Parent root = loader.load();

        SetupScreenController controller = loader.getController();
        controller.init(this);

        Scene scene = new Scene(root);
        root.setStyle("-fx-background-color: #FEF3E2");
        primaryStage.setTitle("Cross Country Race");
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Creates and assigns a player with the given parameters.
     * @param name The player's name
     * @param seasonLength The length of the season
     * @param isHardDifficulty Whether the game is in hard difficulty mode
     */
    public void createPlayer(String name, int seasonLength, boolean isHardDifficulty) {
        this.player = setupScreenService.createPlayer(name, seasonLength, isHardDifficulty);

    }

    /**
     * Loads the car purchase screen.
     * @throws IOException if the FXML file fails to load.
     */
    public void loadCarPurchaseScreen() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/CarPurchase.fxml"));
        Parent root = loader.load();

        CarPurchaseController controller = loader.getController();
        controller.init(this);

        Scene scene = new Scene(root);
        root.setStyle("-fx-background-color: #F0F8FF");
        primaryStage.setTitle("Cross Country Race - " + player.getName());
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    /**
     * Loads the main game screen.
     * @throws IOException if the FXML file fails to load.
     */
    public void loadMainGameScreen() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/MainGame.fxml"));
        Parent root = loader.load();

        MainGameController controller = loader.getController();
        controller.init(this);

        Scene scene = new Scene(root);
        root.setStyle("-fx-background-color: #F0F8FF");
        primaryStage.setTitle("Cross Country Race - " + player.getName());
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Loads the game summary screen.
     * @throws IOException if the FXML file fails to load.
     */
    public void loadGameSummaryScreen() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/GameSummary.fxml"));
        Parent root = loader.load();

        GameSummaryController controller = loader.getController();
        controller.init(this);

        Scene scene = new Scene(root);
        root.setStyle("-fx-background-color: #F0F8FF");
        primaryStage.setTitle("Cross Country Race - Game Summary");
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Resets the game environment for a new game.
     * Clears all game state including player data, garage, and race results.
     */
    public void resetGameState() {
        // Reset player and game over reason
        this.player = null;
        this.gameOverReason = null;

        // Reset garage, race and shop services
        this.garageService = new GarageService();
        this.raceService = new RaceService();
        this.shopService = new ShopService();
    }
}
