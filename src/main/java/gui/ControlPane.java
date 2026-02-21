package gui;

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
    private static final Image IMGMines = new Image("image/Pickax1.png");
    private static final Image IMGAnchor = new Image("image/Pickax2.png");
    private static final Image IMGTreasure = new Image("image/Pickax3.png");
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
        double buttonSize = 40;


        ImageView minesPic = initializeShovelImageView(IMGMines,buttonSize);
        Button minesButton = initializeShovelButton(buttonSize,Color.LIGHTGRAY);
        minesButton.setOnAction(e-> {
            GameLogic.getInstance().setShovelToMines();
        });

        ImageView anchorPic = initializeShovelImageView(IMGAnchor,buttonSize);
        Button anchorButton = initializeShovelButton(buttonSize,Color.LIGHTBLUE);
        anchorButton.setOnAction(e-> {
            GameLogic.getInstance().setShovelToAnchors();
        });

        ImageView treasurePic = initializeShovelImageView(IMGTreasure,buttonSize);
        Button treasureButton = initializeShovelButton(buttonSize,Color.LIGHTYELLOW);
        treasureButton.setOnAction(e->{
            GameLogic.getInstance().setShovelToTreasures();
        });

        StackPane minesPane = initializeShovelPane(minesPic,minesButton,buttonSize);
        StackPane anchorPane = initializeShovelPane(anchorPic,anchorButton,buttonSize);
        StackPane treasurePane = initializeShovelPane(treasurePic,treasureButton,buttonSize);

        shovel = new HBox();
        shovel.setPrefWidth(200);
        shovel.setPrefHeight(buttonSize);
        shovel.setAlignment(Pos.CENTER);
        shovel.setSpacing(buttonSize/5);
        shovel.getChildren().addAll(minesPane, anchorPane,treasurePane);

        this.getChildren().add(shovel);
    }
    private StackPane initializeShovelPane(ImageView imageView,Button button,double buttonSize){
        StackPane stackPane = new StackPane();
        stackPane.setCursor(Cursor.HAND);
        stackPane.setPrefSize(buttonSize,buttonSize);
        stackPane.setStyle("""
            -fx-background-radius: 12;
            -fx-border-radius: 12;
            -fx-border-width: 3;
            -fx-border-color: transparent;
        """);
        stackPane.setOnMouseEntered(e -> {
            stackPane.setOpacity(0.85);
            stackPane.setStyle("""
            -fx-border-color: black;
            -fx-border-width: 2;
        """);
        });
        stackPane.setOnMouseExited(e -> {
            stackPane.setOpacity(1);
            stackPane.setStyle("""
            -fx-border-color: white;
            -fx-border-width: 0;
        """);
        });

        stackPane.setOnMousePressed(e -> {
            button.fire();
            stackPane.setScaleX(0.9);
            stackPane.setScaleY(0.9);
        });
        stackPane.setOnMouseReleased(e -> {
            stackPane.setScaleX(1);
            stackPane.setScaleY(1);
        });

        stackPane.getChildren().addAll(button,imageView);
        return stackPane;
    }
    private ImageView initializeShovelImageView(Image image,double buttonSize){
        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(buttonSize*.7);
        imageView.setFitWidth(buttonSize*.7);
        imageView.setMouseTransparent(true);
        return imageView;
    }
    private Button initializeShovelButton(double buttonSize,Color color){
        Button button = new Button();
        button.setPrefSize(buttonSize,buttonSize);
        button.setBackground(new Background(new BackgroundFill(color,CornerRadii.EMPTY,Insets.EMPTY)));
        button.setMouseTransparent(true);
        return button;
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
