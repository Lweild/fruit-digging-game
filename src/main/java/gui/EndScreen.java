package gui;


import gui.controlPane.ControlPane;
import gui.controlPane.PowerUpPane;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import logic.GameLogic;
import logic.SoundLogic;

public class EndScreen {
    public static void display(Stage mainStage){
        int score = GameLogic.getInstance().getPoints();
        String summary = "WIP";
        Stage window = new Stage();

        window.initModality(Modality.APPLICATION_MODAL);
        window.setTitle("Game Results");
        window.setMinWidth(300);
        window.setMinHeight(400);

        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);

        Text titleText = new Text("Game Over!");
        Text scoreText = new Text("Score: " + score);
        Text sumText = new Text(summary);
        Button restart = new Button("New Game");
        restart.setOnMouseClicked(e -> {
            window.close();
            GameLogic.getInstance().newGame();
            ControlPane.getInstance().updatePowerUpPane();
            ControlPane.getInstance().reset();
        });

        Button menu = new Button("Main Menu");
        menu.setOnMouseClicked(e -> {
            window.close();

            TitleScreen titleScreen = new TitleScreen(mainStage);
            mainStage.setScene(titleScreen.getScene());

            GameLogic.getInstance().newGame();
            ControlPane.getInstance().reset();
            SoundLogic.getInstance().playBGM("TitleScreen.mp3");
        });

        layout.getChildren().addAll(titleText, scoreText, sumText,
                restart, menu);
        Scene scene = new Scene(layout);
        window.setScene(scene);
        window.showAndWait();
    }
}
