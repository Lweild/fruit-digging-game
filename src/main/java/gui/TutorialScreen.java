package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import main.Main;

public class TutorialScreen {

    private AnchorPane root;
    private Scene scene;
    private Stage stage;

    public TutorialScreen(Stage stage) {
        this.stage = stage;
        root = new AnchorPane();

        // Load background image (same as title screen for consistency)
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

        // Create tutorial content pane (window pop-up style)
        VBox tutorialPane = createTutorialPane();
        root.getChildren().add(tutorialPane);

        // Create back button
        Button backBtn = new Button("Back to Menu");
        backBtn.setStyle(
                "-fx-font-size: 16px;" +
                "-fx-padding: 10px 30px;" +
                "-fx-background-color: #8B4513;" +
                "-fx-text-fill: white;" +
                "-fx-cursor: hand;" +
                "-fx-border-radius: 5px;" +
                "-fx-background-radius: 5px;"
        );
        backBtn.setOnAction(e -> {
            System.out.println("Returning to Title Screen...");
            TitleScreen titleScreen = new TitleScreen(stage);
            stage.setScene(titleScreen.getScene());
        });

        AnchorPane.setBottomAnchor(backBtn, 30.0);
        AnchorPane.setRightAnchor(backBtn, 30.0);
        root.getChildren().add(backBtn);

        scene = new Scene(root);
    }

    private VBox createTutorialPane() {
        VBox tutorialPane = new VBox(20);
        tutorialPane.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.9);" +
                "-fx-border-color: #333333;" +
                "-fx-border-width: 2;" +
                "-fx-background-radius: 10;" +
                "-fx-border-radius: 10;"
        );
        tutorialPane.setPadding(new Insets(30));
        tutorialPane.setPrefWidth(700);
        tutorialPane.setMaxWidth(700);
        tutorialPane.setLayoutX(50);
        tutorialPane.setLayoutY(50);

        // Title
        Label titleLabel = new Label("How to Play");
        titleLabel.setFont(new Font("Arial", 32));
        titleLabel.setStyle("-fx-text-fill: #333333; -fx-font-weight: bold;");
        titleLabel.setAlignment(Pos.CENTER);

        // Rules content
        Label rulesLabel = new Label("Game Rules & Instructions");
        rulesLabel.setFont(new Font("Arial", 18));
        rulesLabel.setStyle("-fx-text-fill: #555555; -fx-font-weight: bold;");

        String rulesText = "1. Objective: Dig and collect fruits to earn points!\n\n" +
                "2. Game Board: You have a square grid of tiles to dig through.\n\n" +
                "3. Mining: Click on any tile to dig and reveal what's underneath.\n\n" +
                "4. Fruits: Collect different fruits:\n" +
                "   • Each fruit has different point values\n" +
                "   • Rarer fruits give more points\n\n" +
                "5. Power-ups: Find special items to boost your abilities:\n" +
                "   • Bombs: Clear multiple tiles at once\n" +
                "   • Beer: Increase your points temporarily\n\n" +
                "6. Inflatable Items: Some items grow in value over time.\n" +
                "   • Watch your score multiply!\n\n" +
                "7. Strategy: Plan your digs wisely and maximize your score!";

        Label contentLabel = new Label(rulesText);
        contentLabel.setFont(new Font("Arial", 13));
        contentLabel.setStyle("-fx-text-fill: #333333;");
        contentLabel.setTextAlignment(TextAlignment.LEFT);
        contentLabel.setWrapText(true);

        tutorialPane.getChildren().addAll(titleLabel, rulesLabel, contentLabel);
        tutorialPane.setAlignment(Pos.TOP_LEFT);

        return tutorialPane;
    }

    public Scene getScene() {
        return scene;
    }
}
