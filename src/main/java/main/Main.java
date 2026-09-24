package main;

import gui.controlPane.ControlPane;
import gui.controlPane.shop.ShopPane;
import gui.mainGamePane.FruitSquarePane;
import gui.TitleScreen;
import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;
import logic.GameLogic;
import logic.DifficultyMode;
import logic.SoundLogic;

/**
 * The entry point for the Fruit Square Game application.
 * <p>
 * This class extends the JavaFX {@link Application} class and manages the primary
 * stages of the game, including the title screen and the main gameplay interface.
 * </p>
 */
public class Main extends Application {

    /**
     * Initializes the primary stage and displays the title screen.
     * <p>
     * It configures the window to fit the user's screen bounds, sets the application
     * to a maximized state, and starts the title screen background music.
     * </p>
     * @param primaryStage The main stage for this application.
     */
    @Override
    public void start(Stage primaryStage) {
        TitleScreen titleScreen = new TitleScreen(primaryStage);
        primaryStage.setTitle("Fruit Square Game");
        primaryStage.setScene(titleScreen.getScene());

        // Adjust window to fit screen dimensions
        Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
        primaryStage.setX(bounds.getMinX());
        primaryStage.setY(bounds.getMinY());
        primaryStage.setWidth(bounds.getWidth());
        primaryStage.setHeight(bounds.getHeight());
        primaryStage.setMaximized(true);
        primaryStage.setResizable(true);

        // Start Title Screen Audio
        SoundLogic.getInstance().playBGM("TitleScreen.mp3");
        primaryStage.show();
    }

    /**
     * Transitions the application from the title screen to the main gameplay screen.
     * <p>
     * This method performs several critical setup tasks:
     * 1. Initializes the core game UI components: {@link FruitSquarePane}, {@link ControlPane}, and {@link ShopPane}.
     * 2. Links the UI to the {@link GameLogic} engine.
     * 3. Creates the responsive gameplay layout and applies its stylesheet.
     * 4. Keeps the board and supporting panels accessible as the window resizes.
     * 5. Switches the background music to the gameplay BGM.
     * </p>
     * @param primaryStage The primary stage where the game scene will be set.
     */
    public static void mainScreen(Stage primaryStage) {
        mainScreen(primaryStage, DifficultyMode.NORMAL);
    }

    /** Starts a new game with the selected difficulty rules. */
    public static void mainScreen(Stage primaryStage, DifficultyMode difficultyMode) {
        GameLogic logic = GameLogic.getInstance();
        logic.setDifficultyMode(difficultyMode);
        FruitSquarePane fruitSquarePane = new FruitSquarePane();
        // Connect the new board before resetting its contents and UI.
        logic.setUiPane(fruitSquarePane);
        logic.newGame();
        ControlPane controlPane = ControlPane.getInstance();
        ShopPane shopPane = ShopPane.getInstance();
        controlPane.reset();

        gui.GamePane root = new gui.GamePane(fruitSquarePane, shopPane, controlPane);
        controlPane.refreshToolSelection();
        Scene scene = new Scene(root);
        scene.getStylesheets().add(Main.class.getResource("/game.css").toExternalForm());
        primaryStage.setMinWidth(640);
        primaryStage.setMinHeight(480);
        primaryStage.setTitle("Fruit Digging Game");
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setResizable(true);

        // Switch to Gameplay Audio
        SoundLogic.getInstance().playBGM("BGM.mp3");
    }

    /**
     * Main method that launches the JavaFX application.
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
