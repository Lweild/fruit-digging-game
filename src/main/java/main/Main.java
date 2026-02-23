package main;

import gui.controlPane.ControlPane;
import gui.controlPane.shop.ShopPane;
import gui.mainGamePane.FruitSquarePane;
import gui.TitleScreen;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import logic.GameLogic;
import logic.SoundLogic;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        TitleScreen titleScreen = new TitleScreen(primaryStage);
        primaryStage.setTitle("Fruit Square Game");
        primaryStage.setScene(titleScreen.getScene());
        primaryStage.setResizable(true);
        SoundLogic.getInstance().playBGM("TitleScreen.mp3");
        primaryStage.show();
    }
    public static void mainScreen(Stage primaryStage){
        FruitSquarePane fruitSquarePane = new FruitSquarePane();
        ControlPane controlPane = ControlPane.getInstance();
        ShopPane shopPane = ShopPane.getInstance();
        GameLogic.getInstance().setUiPane(fruitSquarePane);
        HBox root = new HBox(-2);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(shopPane,fruitSquarePane,controlPane);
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