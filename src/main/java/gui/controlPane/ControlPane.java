package gui.controlPane;

import gui.TitleScreen;
import gui.controlPane.shop.ShopPane;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import logic.GameLogic;
import logic.ShovelMode;
import logic.SoundLogic;

public class ControlPane extends VBox {
    private static ControlPane instance;
    private Text turns;
    private Text score;
    private Text money;
    private Text lastPoints;
    private Text gameLog;
    private PowerUpPane powerUpPane;
    private Pane backToMenuButton;
    private Pane muteMusicButton;
    private Pane muteSFXButton;
    private Pane newGameButton;
    private GridPane buttonPane;

    private static final Image backToMenuImg = new Image("image/button/BackToMenu.png");
    private static final Image muteMusicImg = new Image("image/button/MuteMusic.png");
    private static final Image muteSFXImg = new Image("image/button/MuteSFX.png");
    private static final Image unMuteMusicImg = new Image("image/button/UnmuteMusic.png");
    private static final Image unMuteSFXImg = new Image("image/button/UnmuteSFX.png");
    private static final Image newGameImg = new Image("image/button/NewGame.png");

    public ControlPane() {
        this.setPadding(new Insets(30));
        this.setSpacing(25);
        this.setPrefWidth(400);
        this.setAlignment(Pos.CENTER);
        this.setTranslateY(-10);

        this.setBackground(Background.EMPTY);

        initializeText();
        //initializeGameLog();
        gameLog = new Text();
        initializeShovel();
        initializePowerUpPane();
        Region spacer = new Region();
        spacer.setPrefHeight(30);
        this.getChildren().add(spacer);

        initializeButtonGrid();
    }

    public void reset() {
        gameLog.setText("");
        updateScore();
        updateTurn();
        updateCoins();
        updateLastPoints(0);
        ShopPane.getInstance().newGame();
    }

    private void initializeText() {
        turns = new Text("15");
        turns.setStyle("-fx-font-size:30px;"
                + "-fx-font-family:'Fredoka';"
                + "-fx-fill:black;");
        turns.setTranslateX(100);
        turns.setTranslateY(4);

        HBox hbox = new HBox();

        int scoreX = 170;
        int scoreY = 8;
        score = new Text("0");
        score.setStyle("-fx-font-size:30px;"
                + "-fx-font-family:'Fredoka';"
                + "-fx-fill:black;");
        score.setTranslateX(scoreX);
        score.setTranslateY(scoreY);
        lastPoints = new Text(" (+ 0)");
        lastPoints.setStyle("-fx-font-size:20px;"
                + "-fx-font-family:'Fredoka';"
                + "-fx-fill:black;");
        lastPoints.setTranslateX(scoreX);
        lastPoints.setTranslateY(scoreY*1.2);
        money = new Text("0");


        hbox.getChildren().addAll(score, lastPoints);
        hbox.setAlignment(Pos.CENTER_LEFT);

        this.getChildren().addAll(turns, hbox);
        this.setSpacing(35);
    }

    private void initializeShovel() {
        StackPane minesPane = new ShovelSelection(ShovelMode.MINES);
        minesPane.setTranslateX(-5);
        StackPane anchorPane = new ShovelSelection(ShovelMode.ANCHOR);
        anchorPane.setTranslateX(12);
        StackPane treasurePane = new ShovelSelection(ShovelMode.TREASURE);
        treasurePane.setTranslateX(30);

        AnimPane animPane1 = new AnimPane();
        animPane1.getChildren().add(minesPane);
        AnimPane animPane2 = new AnimPane();
        animPane2.getChildren().add(anchorPane);
        AnimPane animPane3 = new AnimPane();
        animPane3.getChildren().add(treasurePane);

        GridPane shovelGrid = new GridPane();
        shovelGrid.setAlignment(Pos.CENTER);
        shovelGrid.setHgap(20); // spacing between columns
        shovelGrid.setPadding(new Insets(10, 0, 10, 0));
        shovelGrid.setMaxWidth(Double.MAX_VALUE);

        shovelGrid.add(animPane1, 0, 0);
        shovelGrid.add(animPane2, 1, 0);
        shovelGrid.add(animPane3, 2, 0);

        this.getChildren().add(shovelGrid);
    }

    private void initializeGameLog() {
        gameLog = new Text();
        this.getChildren().add(gameLog);
    }

    private void initializeButtonGrid() {

        backToMenuButton = initializeButton(backToMenuImg);
        if(SoundLogic.getInstance().toggleMuteMusic()){
            muteMusicButton = initializeButton(unMuteMusicImg);
        }else{
            muteMusicButton = initializeButton(muteMusicImg);
        }
        muteSFXButton = initializeButton(muteSFXImg);
        newGameButton = initializeButton(newGameImg);


        buttonPane = new GridPane();
        buttonPane.setAlignment(Pos.CENTER);
        buttonPane.setMaxWidth(420);
        buttonPane.setHgap(-50);
        buttonPane.setVgap(-35);
        buttonPane.setTranslateX(0);
        buttonPane.setTranslateY(20);
        buttonPane.add(newGameButton,1,0);
        buttonPane.add(muteMusicButton,0,1);
        buttonPane.add(muteSFXButton,2,1);
        buttonPane.add(backToMenuButton,1,2);



        this.getChildren().add(buttonPane);
    }

    private Pane initializeButton(Image image){
        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(90);
        imageView.setPreserveRatio(true);

        imageView.setOnMouseClicked(e -> {
            if(image.equals(backToMenuImg)){
                Stage window = (Stage) imageView.getScene().getWindow();
                TitleScreen titleScreen = new TitleScreen(window);
                window.setScene(titleScreen.getScene());

                GameLogic.getInstance().newGame();
                reset();
                SoundLogic.getInstance().playBGM("TitleScreen.mp3");
            }else if(image.equals(muteMusicImg) || image.equals(unMuteMusicImg)){
                boolean isMuted = SoundLogic.getInstance().toggleMuteMusic();
                imageView.setImage(isMuted ? unMuteMusicImg : muteMusicImg);
                //muteMusic.setText(isMuted ? "Unmute Music" : "Mute Music");
            }else if(image.equals(muteSFXImg) || image.equals(unMuteSFXImg)){
                boolean isMuted = SoundLogic.getInstance().toggleMuteSfx();
                imageView.setImage(isMuted ? unMuteSFXImg : muteSFXImg);
                //muteSfx.setText(isMuted ? "Unmute SFX" : "Mute SFX");
            }else if(image.equals(newGameImg)){
                GameLogic.getInstance().newGame();
                powerUpPane.updatePowerPane();
                reset();
            }
        });

        AnimPane pane = new AnimPane();
        pane.getChildren().add(imageView);

        return pane;
    }

    private void initializePowerUpPane() {
        powerUpPane = new PowerUpPane();
        this.getChildren().add(powerUpPane);
    }


    public static ControlPane getInstance() {
        if (instance == null) instance = new ControlPane();
        return instance;
    }

    public void updateScore() {
        score.setText("" + GameLogic.getInstance().getPoints());
    }

    public void updateCoins() {
        money.setText("" + GameLogic.getInstance().getCoins());
        ShopPane.getInstance().updateCoins(GameLogic.getInstance().getCoins());
    }

    public void updateTurn() {
        turns.setText("" + GameLogic.getInstance().getTurns());
    }

    public void addLogMessage(String message) {
        gameLog.setText(message);
    }

    public void updateLastPoints(int gained) {
        String sign = "+";
        if (gained < 0) sign = "-";
        lastPoints.setText(" (" + sign + " " + Math.abs(gained) + ")");
    }

    public void updatePowerUpPane() {
        powerUpPane.updatePowerPane();
    }
}
