package gui;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;

public class TutorialScreen {

    private final AnchorPane root;
    private final Scene scene;
    private final Stage stage;
    private int currentPage = 0;
    private final String[] tutorialPages = {
            "/image/howtoplay/Howtoplay_1.png",
            "/image/howtoplay/Howtoplay_2.png",
            "/image/howtoplay/Howtoplay_3.png",
            "/image/howtoplay/Howtoplay_4.png"
    };
    private ImageView currentImageView;
    private StackPane imageContainer;

    public TutorialScreen(Stage stage) {
        this.stage = stage;
        root = new AnchorPane();

        // Load background image (same as title screen for consistency)
        var imageStream = getClass().getResourceAsStream("/image/bg_tt.png");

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
            System.err.println("Error: Could not find image at /resources/image/bg_tt.png");
        }

        // Create image container for tutorial pages
        imageContainer = new StackPane();
        imageContainer.setPickOnBounds(false);
        imageContainer.setMaxWidth(Double.MAX_VALUE);
        imageContainer.setMaxHeight(Double.MAX_VALUE);
        AnchorPane.setTopAnchor(imageContainer, 50.0);
        AnchorPane.setLeftAnchor(imageContainer, 50.0);
        AnchorPane.setRightAnchor(imageContainer, 50.0);
        AnchorPane.setBottomAnchor(imageContainer, 100.0);
        root.getChildren().add(imageContainer);

        // Load and display the first tutorial page with pop animation
        displayTutorialPage(0);

        // Create navigation buttons (left and right arrows)
        createNavigationButtons();

        // Create back button using backmenu.png image
        var backMenuStream = getClass().getResourceAsStream("/image/howtoplay/backmenu.png");
        Button backBtn = new Button();

        if (backMenuStream != null) {
            Image backMenuImage = new Image(backMenuStream);
            ImageView backMenuView = new ImageView(backMenuImage);
            backMenuView.setFitWidth(280);
            backMenuView.setFitHeight(140);
            backMenuView.setPreserveRatio(true);
            backBtn.setGraphic(backMenuView);
            backBtn.setStyle(
                    "-fx-background-color: transparent;" +
                    "-fx-cursor: hand;" +
                    "-fx-padding: 5px;"
            );
        } else {
            // Fallback to text button if backmenu.png is not found
            System.err.println("Warning: backmenu.png not found. Using text button as fallback.");
            backBtn.setText("Back");
            backBtn.setStyle(
                    "-fx-font-size: 14px;" +
                    "-fx-padding: 10px 25px;" +
                    "-fx-background-color: #8B4513;" +
                    "-fx-text-fill: white;" +
                    "-fx-cursor: hand;" +
                    "-fx-border-radius: 5px;" +
                    "-fx-background-radius: 5px;"
            );
        }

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

    private void displayTutorialPage(int pageIndex) {
        if (pageIndex < 0 || pageIndex >= tutorialPages.length) {
            return;
        }

        currentPage = pageIndex;
        imageContainer.getChildren().clear();

        var stream = getClass().getResourceAsStream(tutorialPages[pageIndex]);
        if (stream != null) {
            Image pageImage = new Image(stream);
            currentImageView = new ImageView(pageImage);
            currentImageView.setPreserveRatio(true);
            currentImageView.fitWidthProperty().bind(imageContainer.widthProperty());
            currentImageView.fitHeightProperty().bind(imageContainer.heightProperty());

            // Initial animation state
            currentImageView.setOpacity(0.0);
            currentImageView.setScaleX(0.8);
            currentImageView.setScaleY(0.8);

            imageContainer.getChildren().add(currentImageView);

            // Create pop animation: scale + fade
            ScaleTransition st = new ScaleTransition(Duration.millis(300), currentImageView);
            st.setFromX(0.8);
            st.setFromY(0.8);
            st.setToX(1.0);
            st.setToY(1.0);

            FadeTransition ft = new FadeTransition(Duration.millis(300), currentImageView);
            ft.setFromValue(0.0);
            ft.setToValue(1.0);

            ParallelTransition pop = new ParallelTransition(st, ft);
            pop.play();
        } else {
            System.err.println("Error: Could not find image at " + tutorialPages[pageIndex]);
        }
    }

    private void createNavigationButtons() {
        // Load arrow image
        var arrowStream = getClass().getResourceAsStream("/image/howtoplay/arrow.png");
        if (arrowStream == null) {
            System.err.println("Error: Could not find arrow.png");
            return;
        }

        Image arrowImage = new Image(arrowStream);

        // Left arrow button (previous page)
        Button leftArrowBtn = new Button();
        ImageView leftArrow = new ImageView(arrowImage);
        leftArrow.setFitWidth(90);
        leftArrow.setFitHeight(90);
        leftArrow.setPreserveRatio(true);
        leftArrow.setRotate(180); // Rotate to point left
        leftArrowBtn.setGraphic(leftArrow);
        leftArrowBtn.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-cursor: hand;" +
                "-fx-padding: 10px;"
        );
        leftArrowBtn.setOnAction(e -> {
            if (currentPage > 0) {
                displayTutorialPage(currentPage - 1);
            }
        });

        AnchorPane.setLeftAnchor(leftArrowBtn, 10.0);
        AnchorPane.setTopAnchor(leftArrowBtn, stage.getHeight() / 2 - 20);
        root.getChildren().add(leftArrowBtn);

        // Right arrow button (next page)
        Button rightArrowBtn = new Button();
        ImageView rightArrow = new ImageView(arrowImage);
        rightArrow.setFitWidth(90);
        rightArrow.setFitHeight(90);
        rightArrow.setPreserveRatio(true);
        rightArrowBtn.setGraphic(rightArrow);
        rightArrowBtn.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-cursor: hand;" +
                "-fx-padding: 10px;"
        );
        rightArrowBtn.setOnAction(e -> {
            if (currentPage < tutorialPages.length - 1) {
                displayTutorialPage(currentPage + 1);
            }
        });

        AnchorPane.setRightAnchor(rightArrowBtn, 10.0);
        AnchorPane.setTopAnchor(rightArrowBtn, stage.getHeight() / 2 - 20);
        root.getChildren().add(rightArrowBtn);

        // Make arrow buttons dynamically position themselves vertically centered
        stage.heightProperty().addListener((obs, oldVal, newVal) -> {
            AnchorPane.setTopAnchor(leftArrowBtn, newVal.doubleValue() / 2 - 20);
            AnchorPane.setTopAnchor(rightArrowBtn, newVal.doubleValue() / 2 - 20);
        });
    }

    public Scene getScene() {
        return scene;
    }
}
