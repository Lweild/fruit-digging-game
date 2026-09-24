package gui;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/**
 * The TitleScreen class represents the main menu of the game.
 * It displays the title background and provides buttons for
 * starting the game, viewing the tutorial, and exiting the application.
 */
public class TitleScreen {

    /** Root layout of the title screen. */
    private AnchorPane root;

    /** Scene object used for displaying the title screen. */
    private Scene scene;

    /** Reference to the main application stage used for switching scenes. */
    private Stage stage; // เก็บ stage ไว้สำหรับเปลี่ยนหน้า

    /**
     * Constructs the TitleScreen and initializes all UI elements
     * including the background and interactive buttons.
     *
     * @param stage the primary stage of the application
     */
    public TitleScreen(Stage stage) {
        this.stage = stage;
        root = new AnchorPane();

        var imageStream = getClass().getResourceAsStream("/image/title_bg.png");

        if (imageStream != null) {
            Image bgImage = new Image(imageStream);

            BackgroundSize bgSize = new BackgroundSize(100, 100, true, true, false, true);
            BackgroundImage bg = new BackgroundImage(bgImage,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER,
                    bgSize);
            root.setBackground(new Background(bg));

        } else {
            System.err.println("Error: Could not find image at /resources/image/title_bg.png");
        }

        Button startBtn = createInvisibleButton(175, 45);
        startBtn.setId("start-game-button");
        startBtn.setAccessibleText("Start game and choose difficulty");
        startBtn.setLayoutX(20);
        startBtn.setLayoutY(20);
        startBtn.setOnAction(e -> {
            System.out.println("Switching to Game Scene...");
            stage.setScene(new DifficultyScreen(stage).getScene());
        });

        Button tutorialBtn = createInvisibleButton(175, 45);
        tutorialBtn.setLayoutX(20);
        tutorialBtn.setLayoutY(90);
        tutorialBtn.setOnAction(e -> {
            System.out.println("Switching to Tutorial Screen...");
            TutorialScreen tutorialScreen = new TutorialScreen(stage);
            stage.setScene(tutorialScreen.getScene());
        });

        Button exitBtn = createInvisibleButton(175, 45);
        exitBtn.setLayoutX(20);
        exitBtn.setLayoutY(160);
        exitBtn.setOnAction(e -> Platform.exit());

        root.getChildren().addAll(startBtn, tutorialBtn, exitBtn);

        // Create a scene without hard-coded dimensions so it will match the stage size when switched
        scene = new Scene(root);
    }

    /**
     * Returns the scene associated with the title screen.
     *
     * @return the Scene object for this title screen
     */
    public Scene getScene() {
        return scene;
    }

    /**
     * Creates an invisible button used to overlay clickable areas
     * on top of graphical buttons in the background image.
     *
     * @param width  the preferred width of the button
     * @param height the preferred height of the button
     * @return an invisible styled Button
     */
    //invisible button ทับปุ่มในภาพ
    private Button createInvisibleButton(double width, double height) {
        Button btn = new Button();
        btn.setPrefSize(width, height);

        btn.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-cursor: hand;"
        );
        return btn;
    }
}
