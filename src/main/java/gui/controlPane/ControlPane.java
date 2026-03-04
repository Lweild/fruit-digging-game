package gui.controlPane;

import gui.TitleScreen;
import gui.controlPane.shop.ShopPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import logic.GameLogic;
import logic.ShovelMode;
import logic.SoundLogic;
import javafx.scene.image.Image;

public class ControlPane extends VBox {
    private static ControlPane instance;
    private Text turns;
    private Text score;
    private Text money;
    private Text lastPoints;
    private Text bombShield;
    private HBox shovel;
    private Text gameLog;
    private Button newGameButton;
    private ShopPane shopPane;
    private PowerUpPane powerUpPane;
    private HBox settings;

    public ControlPane(){
        this.setPadding(new Insets(15));
        this.setSpacing(25);
        this.setPrefWidth(400);
        this.setPadding(new Insets(30));
        this.setAlignment(Pos.CENTER);
        //Set Background
        Image bgImg = new Image("image/Gameplay_bg3.png");
        BackgroundImage backgroundImage = new BackgroundImage(
                bgImg,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                new BackgroundSize(100, 100, true, true, false, true)
        );
        this.setBackground(new Background(backgroundImage));
//        this.setBackground(new Background(new BackgroundFill(Color.LIGHTYELLOW, CornerRadii.EMPTY, Insets.EMPTY)));
        initializeText();
        initializeGameLog();
        initializeShovel();
        initializePowerUpPane();
        //initializeShopPane();
        Region spacer = new Region();
        VBox.setVgrow(spacer,Priority.ALWAYS);
        this.getChildren().add(spacer);
        initializeNewGame();
        initializeSettings();
    }

    public void reset(){
        gameLog.setText("");
        updateScore();
        updateTurn();
        updateCoins();
//        updateBombShield();
        updateLastPoints(0);
        ShopPane.getInstance().newGame();
    }
    private void initializeText(){
        HBox hbox = new HBox();
        score = new Text("Score: 0");
        lastPoints = new Text(" (+ 0)");
        money = new Text("Money : 0");
        turns = new Text("Turns Left: 15");
        hbox.setAlignment(Pos.CENTER);
        hbox.getChildren().addAll(score,lastPoints);
//        bombShield = new Text("Bomb Protection: Inactive");

        this.getChildren().addAll(turns,money,hbox); //bombShield
    }
    private void initializeShovel(){
        StackPane minesPane = new ShovelSelection(ShovelMode.MINES);
        StackPane anchorPane = new ShovelSelection(ShovelMode.ANCHOR);
        StackPane treasurePane = new ShovelSelection(ShovelMode.TREASURE);

        shovel = new HBox();
        shovel.setPrefWidth(200);
        shovel.setPrefHeight(minesPane.getPrefHeight());
        shovel.setAlignment(Pos.CENTER);
        shovel.setSpacing(15);
        shovel.getChildren().addAll(minesPane, anchorPane,treasurePane);

        this.getChildren().add(shovel);
    }
    private void initializeGameLog(){
        gameLog = new Text();
        this.getChildren().add(gameLog);
    }
    private void initializeNewGame(){
        newGameButton = new Button("New Game");
        newGameButton.setPrefWidth(150);
        newGameButton.setPrefHeight(40);
        newGameButton.setFont(Font.font(15));
        newGameButton.setAlignment(Pos.BOTTOM_CENTER);
        newGameButton.setStyle("""
            -fx-background-color: linear-gradient(#ffcc66, #ff9933);
            -fx-background-radius: 20;
            -fx-font-size: 16px;
            -fx-font-weight: bold;
            -fx-text-fill: #3a2e1f;
            -fx-padding: 10 30 10 30;
        """);

        newGameButton.setOnMouseEntered(e ->
                {
                    newGameButton.setScaleX(1.05);
                    newGameButton.setScaleY(1.05);
                }
        );
        newGameButton.setOnMouseExited(e ->
                {
                    newGameButton.setScaleX(1);
                    newGameButton.setScaleY(1);
                }
        );
        newGameButton.setOnAction(e -> {
            GameLogic.getInstance().newGame();
            powerUpPane.updatePowerPane();
            reset();
        });
        this.getChildren().add(newGameButton);
    }
    private void initializePowerUpPane(){
        powerUpPane = new PowerUpPane();
        this.getChildren().add(powerUpPane);
    }
    private void initializeShopPane(){
        shopPane = new ShopPane();
        this.getChildren().add(shopPane);
    }
    public static ControlPane getInstance(){
        if(instance == null) instance = new ControlPane();
        return instance;
    }
    public void updateScore(){
        score.setText("Score: " + GameLogic.getInstance().getPoints());
    }
    public void updateCoins() { money.setText("Coin : " + GameLogic.getInstance().getCoins());}
    public void updateTurn(){
        turns.setText("Turns Left: " + GameLogic.getInstance().getTurns());
    }
    public void addLogMessage(String message){
        gameLog.setText(message);
    }
    public void updateLastPoints(int gained){
        String sign = "+";
        if(gained < 0) sign = "-";
        lastPoints.setText(" (" + sign + " " + Math.abs(gained)+")");
    }
//    public void updateBombShield(){
//        if(GameLogic.getInstance().isBombProtection()){
//            bombShield.setText("Bomb Protection: Active");
//        }
//        else{
//            bombShield.setText("Bomb Protection: Inactive");
//        }
//    }
    public void updatePowerUpPane(){
        powerUpPane.updatePowerPane();
    }
    private void initializeSettings(){
        settings = new HBox();
        Button muteMusic = new Button("Mute Music");
        Button muteSfx = new Button("Mute SFX");
        Button back = new Button("Back to Main Menu");
        settings.setSpacing(10);
        settings.setAlignment(Pos.CENTER);
        muteMusic.setOnMouseClicked(e -> {
            boolean isMuted = SoundLogic.getInstance().toggleMuteMusic();
            if(isMuted)
                muteMusic.setText("Unmute Music");
            else
                muteMusic.setText("Mute Music");
        });
        muteSfx.setOnMouseClicked(e -> {
            boolean isMuted = SoundLogic.getInstance().toggleMuteSfx();
            if(isMuted)
                muteSfx.setText("Unmute SFX");
            else
                muteSfx.setText("Mute SFX");
        });
        back.setOnMouseClicked(e -> {
            Stage window = (Stage) back.getScene().getWindow();
            TitleScreen titleScreen = new TitleScreen(window);
            window.setScene(titleScreen.getScene());
            GameLogic.getInstance().newGame();
            reset();
            SoundLogic.getInstance().playBGM("TitleScreen.mp3");
        });
        settings.getChildren().addAll(muteMusic,muteSfx,back);
        this.getChildren().add(settings);
    }
}