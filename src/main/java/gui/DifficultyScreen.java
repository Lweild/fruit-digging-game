package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import logic.DifficultyMode;
import main.Main;

/** Presents the rules before a new game starts. */
public class DifficultyScreen {
    private final Scene scene;

    public DifficultyScreen(Stage stage) {
        StackPane root = new StackPane();
        root.getStyleClass().add("game-root");

        Label title = new Label("Choose your mode");
        title.getStyleClass().add("difficulty-title");
        Label normalDescription = new Label("Original rules. Some shop items increase in price after purchase.");
        Label easyDescription = new Label("Shop prices stay at their starting values for the whole run.");
        Label hardDescription = new Label("12 turns. Reveal Tile starts at 5 coins. Earn 1 coin per 125 points. Shop prices increase as in Normal.");
        normalDescription.setWrapText(true);
        easyDescription.setWrapText(true);
        hardDescription.setWrapText(true);

        Button normal = new Button("Play Normal");
        normal.setId("mode-normal");
        normal.setAccessibleText("Play Normal. Some shop items increase in price after purchase.");
        normal.setMaxWidth(Double.MAX_VALUE);
        normal.setOnAction(event -> Main.mainScreen(stage, DifficultyMode.NORMAL));

        Button easy = new Button("Play Easy");
        easy.setId("mode-easy");
        easy.setAccessibleText("Play Easy. Shop prices stay at their starting values.");
        easy.setMaxWidth(Double.MAX_VALUE);
        easy.setOnAction(event -> Main.mainScreen(stage, DifficultyMode.EASY));

        Button hard = new Button("Play Hard");
        hard.setId("mode-hard");
        hard.setAccessibleText("Play Hard. 12 turns, Reveal Tile starts at 5 coins, and 125 points earn 1 coin.");
        hard.setMaxWidth(Double.MAX_VALUE);
        hard.setOnAction(event -> Main.mainScreen(stage, DifficultyMode.HARD));

        Button back = new Button("Back to menu");
        back.setId("mode-back");
        back.setOnAction(event -> stage.setScene(new TitleScreen(stage).getScene()));

        VBox card = new VBox(12, title, normal, normalDescription, easy, easyDescription,
                hard, hardDescription, back);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(24));
        card.setMaxWidth(440);
        card.getStyleClass().add("difficulty-card");
        root.getChildren().add(card);

        scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/game.css").toExternalForm());
    }

    public Scene getScene() {
        return scene;
    }
}
