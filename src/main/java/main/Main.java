package main;

import gui.ControlPane;
import gui.FruitSquarePane;
import gui.TitleScreen;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import logic.GameLogic;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
//        TitleScreen titleScreen = new TitleScreen(primaryStage);
//        primaryStage.setTitle("Fruit Square Game");
//        primaryStage.setScene(titleScreen.getScene());
//        primaryStage.setResizable(false);
//        primaryStage.show();
        FruitSquarePane fruitSquarePane = new FruitSquarePane();
        ControlPane controlPane = ControlPane.getInstance();
        GameLogic.getInstance().setUiPane(fruitSquarePane);
        HBox root = new HBox(10);
        root.getChildren().addAll(fruitSquarePane,controlPane);
        Scene scene = new Scene(root);
        primaryStage.setTitle("Fruit Digging Game");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}