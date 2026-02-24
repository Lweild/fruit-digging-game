package gui;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import main.Main;

public class TitleScreen {

    private AnchorPane root;
    private Scene scene;
    private Stage stage; // เก็บ stage ไว้สำหรับเปลี่ยนหน้า

    public TitleScreen(Stage stage) {
        this.stage = stage;
        root = new AnchorPane();

        var imageStream = getClass().getResourceAsStream("/image/title_bg.png");

        if (imageStream != null) {
            Image bgImage = new Image(imageStream);

            // Use BackgroundImage with a BackgroundSize configured to 'cover' the pane
            // BackgroundSize(width, height, widthAsPercentage, heightAsPercentage, contain, cover)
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
        startBtn.setLayoutX(20);
        startBtn.setLayoutY(20);
        startBtn.setOnAction(e -> {
            System.out.println("Switching to Game Scene...");
            Main.mainScreen(stage);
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

    public Scene getScene() {
        return scene;
    }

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