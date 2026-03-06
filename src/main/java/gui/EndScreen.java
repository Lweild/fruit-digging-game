package gui;

import gui.controlPane.ControlPane;
import javafx.beans.binding.Bindings;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import logic.GameLogic;
import logic.SoundLogic;

/**
 * The EndScreen class is responsible for displaying the game result screen
 * when the game ends. It shows the player's final score and a summary of
 * collected fruits, and provides buttons to restart the game or return
 * to the main menu.
 */
public class EndScreen {

    /**
     * Displays the game result window as a modal popup.
     * This screen shows the player's final score and a summary
     * of collected fruits. It also provides options to restart
     * the game or return to the title screen.
     *
     * @param mainStage the primary stage of the application
     */
    public static void display(Stage mainStage) {

        int score = GameLogic.getInstance().getPoints();

        StringBuilder summaryB = new StringBuilder();
        GameLogic.getInstance().getSummary().forEach((key, val) -> {
            summaryB.append(key).append(" x").append(val).append("\n");
        });

        String summary = summaryB.toString();

        Stage window = new Stage();
        window.initModality(Modality.APPLICATION_MODAL);
        window.setTitle("Game Results");

        StackPane root = new StackPane();

        // ---------- Background ----------
        Image img = new Image(
                EndScreen.class.getResource("/image/gameover_bg.png").toExternalForm()
        );

        ImageView bg = new ImageView(img);
        bg.setPreserveRatio(true);

        bg.scaleXProperty().bind(
                Bindings.createDoubleBinding(() ->
                                Math.max(
                                        root.getWidth() / img.getWidth(),
                                        root.getHeight() / img.getHeight()
                                ),
                        root.widthProperty(),
                        root.heightProperty()
                )
        );

        bg.scaleYProperty().bind(bg.scaleXProperty());
        // --------------------------------


        // ---------- TEXT ----------
        Text scoreText = new Text("Score: " + score);
        scoreText.setFont(new Font(23));

        Text sumText = new Text(summary);
        sumText.setFont(new Font(15));

        VBox textBox = new VBox(5); // spacing between score and summary
        textBox.setAlignment(Pos.CENTER);
        textBox.getChildren().addAll(scoreText, sumText);
        // --------------------------


        // ---------- BUTTON ----------
        Button restart = new Button();
        restart.setPrefSize(150, 40);
        restart.setStyle("-fx-background-color: transparent;");

        restart.setOnAction(e -> {
            window.close();
            GameLogic.getInstance().newGame();
            ControlPane.getInstance().updatePowerUpPane();
            ControlPane.getInstance().reset();
        });


        Button menu = new Button();
        menu.setPrefSize(150, 40);
        menu.setStyle("-fx-background-color: transparent;");

        menu.setOnAction(e -> {
            window.close();

            TitleScreen titleScreen = new TitleScreen(mainStage);
            mainStage.setScene(titleScreen.getScene());

            GameLogic.getInstance().newGame();
            ControlPane.getInstance().reset();
            SoundLogic.getInstance().playBGM("TitleScreen.mp3");
        });

        // Arrange buttons horizontally
        HBox buttonBox = new HBox(30);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.getChildren().addAll(restart, menu);
        // ----------------------------


        VBox layout = new VBox(0);
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(
                textBox,
                buttonBox
        );

        // Adjust position to align with the background design
        layout.setTranslateY(7);
        layout.setTranslateX(-30);

        root.getChildren().addAll(bg, layout);

        Scene scene = new Scene(root, 900, 650);
        window.setScene(scene);

        window.showAndWait();
    }
}