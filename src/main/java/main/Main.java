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
import javafx.scene.layout.HBox;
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
        // Size the window to the available screen area so the title background fills it
        Rectangle2D bounds = Screen.getPrimary().getVisualBounds();
        primaryStage.setX(bounds.getMinX());
        primaryStage.setY(bounds.getMinY());
        primaryStage.setWidth(bounds.getWidth());
        primaryStage.setHeight(bounds.getHeight());
        // Also maximize so users see it at full available size; still resizable
        primaryStage.setMaximized(true);
        primaryStage.setResizable(true);
        SoundLogic.getInstance().playBGM("TitleScreen.mp3");
        primaryStage.show();
    }
    public static void mainScreen(Stage primaryStage){
        FruitSquarePane fruitSquarePane = new FruitSquarePane();
        ControlPane controlPane = ControlPane.getInstance();
//        ShopPane shopPane = ShopPane.getInstance();

        ShopBackgroundHandler shopBackgroundHandler = ShopBackgroundHandler.getInstance();

        GameLogic.getInstance().setUiPane(fruitSquarePane);
        HBox root = new HBox(-2);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(shopBackgroundHandler,fruitSquarePane,controlPane);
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