package main;

import gui.controlPane.ControlPane;
import gui.controlPane.shop.ShopPane;
import gui.mainGamePane.FruitSquarePane;
import gui.TitleScreen;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Screen;
import javafx.stage.Stage;
import logic.GameLogic;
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
     * 3. Sets a global background image for the entire game root.
     * 4. Arranges the panes horizontally in an {@link HBox}.
     * 5. Switches the background music to the gameplay BGM.
     * </p>
     * @param primaryStage The primary stage where the game scene will be set.
     */
    public static void mainScreen(Stage primaryStage) {
        FruitSquarePane fruitSquarePane = new FruitSquarePane();
        ControlPane controlPane = ControlPane.getInstance();
        ShopPane shopPane = ShopPane.getInstance();

        // Connect logic to UI
        GameLogic.getInstance().setUiPane(fruitSquarePane);

        HBox root = new HBox(0);
        root.setAlignment(Pos.CENTER);

        // Apply global background image to the root container
        Image bgImage = new Image("image/Gameplay_bg.png");
        BackgroundImage backgroundImage = new BackgroundImage(
                bgImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1.0, 1.0, true, true, false, false) // Stretch to fill root
        );
        root.setBackground(new Background(backgroundImage));

        // Assemble UI: Shop (Left) | Board (Center) | Control (Right)
        root.getChildren().addAll(shopPane, fruitSquarePane, controlPane);

        Scene scene = new Scene(root);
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