package main;

import gui.controlPane.ControlPane;
import gui.controlPane.shop.ShopBackgroundHandler;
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

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        TitleScreen titleScreen = new TitleScreen(primaryStage);
        primaryStage.setTitle("Fruit Square Game");
        primaryStage.setScene(titleScreen.getScene());
        Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
        primaryStage.setX(bounds.getMinX());
        primaryStage.setY(bounds.getMinY());
        primaryStage.setWidth(bounds.getWidth());
        primaryStage.setHeight(bounds.getHeight());
        primaryStage.setMaximized(true);
        primaryStage.setResizable(true);
        SoundLogic.getInstance().playBGM("TitleScreen.mp3");
        primaryStage.show();
    }

    public static void mainScreen(Stage primaryStage) {
        FruitSquarePane fruitSquarePane = new FruitSquarePane();
        ControlPane controlPane = ControlPane.getInstance();
        ShopBackgroundHandler shopBackgroundHandler = ShopBackgroundHandler.getInstance();

        GameLogic.getInstance().setUiPane(fruitSquarePane);

        HBox root = new HBox(0);
        root.setAlignment(Pos.CENTER);

        // ===== วาง background รวมที่ root เพียงจุดเดียว =====
        Image bgImage = new Image("image/Gameplay_bg.png");
        BackgroundImage backgroundImage = new BackgroundImage(
                bgImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1.0, 1.0, true, true, false, false) // stretch เต็ม root
        );
        root.setBackground(new Background(backgroundImage));
        // =====================================================

        root.getChildren().addAll(shopBackgroundHandler, fruitSquarePane, controlPane);
        Scene scene = new Scene(root);
        primaryStage.setTitle("Fruit Digging Game");
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setResizable(true);
        SoundLogic.getInstance().playBGM("BGM.mp3");
    }

    public static void main(String[] args) {
        launch(args);
    }
}