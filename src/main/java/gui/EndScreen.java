package gui;


import gui.controlPane.ControlPane;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import logic.GameLogic;
import logic.SoundLogic;

public class EndScreen {
    public static void display(Stage mainStage){
        int score = GameLogic.getInstance().getPoints();
        StringBuilder summaryB = new StringBuilder();
        Stage window = new Stage();
        System.out.println(GameLogic.getInstance().getSummary());
        GameLogic.getInstance().getSummary().forEach((key, val) -> {
            summaryB.append(key).append(" x").append(val).append("\n");
        });
        String summary = summaryB.toString();

        window.initModality(Modality.APPLICATION_MODAL);
        window.setTitle("Game Results");
        window.setMinWidth(800);
        window.setMinHeight(600);

        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);

        Text titleText = new Text("Game Over!");
        titleText.setFont(new Font(36));
        Text scoreText = new Text("Score: " + score);
        scoreText.setFont(new Font(28));
        Text sumText = new Text(summary);
        sumText.setFont(new Font(22));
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
