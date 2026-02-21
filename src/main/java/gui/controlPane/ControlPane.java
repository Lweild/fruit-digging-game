package gui.controlPane;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import logic.GameLogic;
import logic.ShovelMode;

public class ControlPane extends VBox {
    private static ControlPane instance;
    private Text turns;
    private Text score;
    private Text lastPoints;
    private Text bombShield;
    private HBox shovel;
    private ListView<String> gameLog;
    private Button newGame;
    private PowerUpPane powerUpPane;

    public ControlPane(){
        this.setPadding(new Insets(15));
        this.setSpacing(15);
        this.setPrefWidth(250);
        this.setAlignment(Pos.TOP_CENTER);
        this.setBackground(new Background(new BackgroundFill(Color.LIGHTYELLOW, CornerRadii.EMPTY, Insets.EMPTY)));
        initializeText();
        initializeShovel();
        initializeGameLog();
        initializeNewGame();
        initializePowerUpPane();
    }

    public void reset(){
        gameLog.getItems().clear();
        updateScore();
        updateTurn();
        updateBombShield();
        updateLastPoints(0);
    }
    private void initializeText(){
        score = new Text("Score: 0");
        turns = new Text("Turns: 0/15");
        lastPoints = new Text("+ 0");
        bombShield = new Text("Bomb Protection: Inactive");

        this.getChildren().addAll(turns, score, lastPoints, bombShield);
    }
    private void initializeShovel(){
        StackPane minesPane = new ShovelSelection(ShovelMode.MINES);
        StackPane anchorPane = new ShovelSelection(ShovelMode.ANCHOR);
        StackPane treasurePane = new ShovelSelection(ShovelMode.TREASURE);

        shovel = new HBox();
        shovel.setPrefWidth(200);
        shovel.setPrefHeight(40);
        shovel.setAlignment(Pos.CENTER);
        shovel.setSpacing(8);
        shovel.getChildren().addAll(minesPane, anchorPane,treasurePane);

        this.getChildren().add(shovel);
    }
    private void initializeGameLog(){
        gameLog = new ListView<>();
        gameLog.setPrefHeight(300);
        gameLog.setFocusTraversable(false);
        this.getChildren().add(gameLog);
    }
    private void initializeNewGame(){
        newGame = new Button("New Game");
        newGame.setPrefWidth(150);
        newGame.setPrefHeight(40);
        newGame.setFont(Font.font(15));
        newGame.setStyle(
                "-fx-border-color: black;" +
                "-fx-border-width: 2px;" +
                "-fx-border-radius: 5px;" +
                "-fx-border-radius: 15px;" +
                "-fx-background-radius: 15px;"
        );
        newGame.setOnAction(e -> {
            GameLogic.getInstance().newGame();
            powerUpPane.updatePowerPane();
            reset();
        });
        this.getChildren().add(newGame);
    }
    public void initializePowerUpPane(){
        powerUpPane = new PowerUpPane();
        this.getChildren().add(powerUpPane);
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
    public void updateLastPoints(int gained){
        lastPoints.setText("+ " + gained);
    }
    public void updateBombShield(){
        if(GameLogic.getInstance().isBombProtection()){
            bombShield.setText("Bomb Protection: Active");
        }
        else{
            bombShield.setText("Bomb Protection: Inactive");
        }
    }
    public void updatePowerUpPane(){
        powerUpPane.updatePowerPane();
    }
}