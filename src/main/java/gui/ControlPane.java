package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import logic.GameLogic;

public class ControlPane extends VBox {
    private static ControlPane instance;

    private Text turns;
    private Text score;
    private Button shovel;
    private ListView<String> gameLog;
    public ControlPane(){
        this.setPadding(new Insets(15));
        this.setSpacing(15);
        this.setPrefWidth(250);
        this.setAlignment(Pos.TOP_CENTER);
        this.setBackground(new Background(new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY)));
        initializeText();
        initializeShovel();
        initializeGameLog();


    }
    private void initializeText(){
        score = new Text("Score: 0");
        turns = new Text("Turns: 0/15");
        this.getChildren().addAll(turns, score);
    }
    private void initializeShovel(){
        shovel = new Button("Mode: " + GameLogic.getInstance().getShovelModeName());
        shovel.setPrefWidth(200);
        shovel.setPrefHeight(40);

        shovel.setOnAction(e -> {
            GameLogic.getInstance().cycleShovelMode();
            shovel.setText("Mode: " + GameLogic.getInstance().getShovelModeName());
        });
        this.getChildren().add(shovel);
    }
    private void initializeGameLog(){
        gameLog = new ListView<>();
        gameLog.setPrefHeight(300);
        gameLog.setFocusTraversable(false);
        this.getChildren().add(gameLog);
    }
    public static ControlPane getInstance(){
        if(instance == null) instance = new ControlPane();
        return instance;
    }
    public void updateScore(){
        score.setText("Score: " + GameLogic.getInstance().getPoints());
    }
    public void updateTurn(){
        turns.setText("Turns: " + GameLogic.getInstance().getTurns() + "/15");
    }
    public void addLogMessage(String message){
        gameLog.getItems().addLast(message);
    }
}
