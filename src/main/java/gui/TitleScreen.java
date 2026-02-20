package gui;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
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
            ImageView background = new ImageView(bgImage);

            background.setFitWidth(800);
            background.setFitHeight(800);
            background.setPreserveRatio(false);
            root.getChildren().add(background);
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
        //tutorialBtn.setOnAction(e -> ());

        Button exitBtn = createInvisibleButton(175, 45);
        exitBtn.setLayoutX(20);
        exitBtn.setLayoutY(160);
        exitBtn.setOnAction(e -> Platform.exit());

        root.getChildren().addAll(startBtn, tutorialBtn, exitBtn);

        scene = new Scene(root, 800, 800);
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