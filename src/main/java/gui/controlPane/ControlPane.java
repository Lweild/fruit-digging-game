package gui.controlPane;

import gui.TitleScreen;
import gui.controlPane.shop.ShopPane;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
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

    public ControlPane() {
        this.setPadding(new Insets(30));
        this.setSpacing(25);
        this.setPrefWidth(400);
        this.setAlignment(Pos.CENTER);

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

        GridPane shovelGrid = new GridPane();
        shovelGrid.setAlignment(Pos.CENTER);
        shovelGrid.setHgap(20); // spacing between columns
        shovelGrid.setPadding(new Insets(10, 0, 10, 0));
        shovelGrid.setMaxWidth(Double.MAX_VALUE);

        // Set column constraints to make them evenly spaced
//        ColumnConstraints col1 = new ColumnConstraints();
//        col1.setPercentWidth(33.33);
//        col1.setHalignment(HPos.CENTER);
//        ColumnConstraints col2 = new ColumnConstraints();
//        col2.setPercentWidth(33.33);
//        col2.setHalignment(HPos.CENTER);
//        ColumnConstraints col3 = new ColumnConstraints();
//        col3.setPercentWidth(33.33);
//        col3.setHalignment(HPos.CENTER);
//        shovelGrid.getColumnConstraints().addAll(col1, col2, col3);

        shovelGrid.add(minesPane, 0, 0);
        shovelGrid.add(anchorPane, 1, 0);
        shovelGrid.add(treasurePane, 2, 0);

        this.getChildren().add(shovelGrid);
    }

    private void initializeGameLog() {
        gameLog = new Text();
        this.getChildren().add(gameLog);
    }

    private void initializeButtonGrid() {

        Button newGameButton = new Button("New Game");
        newGameButton.setPrefSize(220, 50);
        newGameButton.setStyle("""
        -fx-background-color: linear-gradient(#ffcc66, #ff9933);
        -fx-background-radius: 22;
        -fx-font-size: 15px;
        -fx-font-weight: bold;
        -fx-text-fill: #3a2e1f;
        -fx-cursor: hand;
        """);

        newGameButton.setOnMouseEntered(e -> {
            newGameButton.setScaleX(1.05);
            newGameButton.setScaleY(1.05);
        });

        newGameButton.setOnMouseExited(e -> {
            newGameButton.setScaleX(1);
            newGameButton.setScaleY(1);
        });

        newGameButton.setOnAction(e -> {
            GameLogic.getInstance().newGame();
            powerUpPane.updatePowerPane();
            reset();
        });


        Button muteMusic = new Button("Mute Music");
        Button muteSfx = new Button("Mute SFX");
        Button back = new Button("Back to Main Menu");

        muteMusic.setPrefSize(140, 40);
        muteSfx.setPrefSize(140, 40);
        back.setPrefSize(240, 40);

        String buttonStyle = """
        -fx-font-size: 12px;
        -fx-font-weight: bold;
        -fx-background-color: #d4a574;
        -fx-background-radius: 8;
        -fx-border-width: 1;
        -fx-border-color: #8b7355;
        -fx-cursor: hand;
        """;

        muteMusic.setStyle(buttonStyle);
        muteSfx.setStyle(buttonStyle);
        back.setStyle(buttonStyle);


        muteMusic.setOnMouseClicked(e -> {
            boolean isMuted = SoundLogic.getInstance().toggleMuteMusic();
            muteMusic.setText(isMuted ? "Unmute Music" : "Mute Music");
        });

        muteSfx.setOnMouseClicked(e -> {
            boolean isMuted = SoundLogic.getInstance().toggleMuteSfx();
            muteSfx.setText(isMuted ? "Unmute SFX" : "Mute SFX");
        });

        back.setOnMouseClicked(e -> {
            Stage window = (Stage) back.getScene().getWindow();
            TitleScreen titleScreen = new TitleScreen(window);
            window.setScene(titleScreen.getScene());

            GameLogic.getInstance().newGame();
            reset();
            SoundLogic.getInstance().playBGM("TitleScreen.mp3");
        });


        GridPane buttonGrid = new GridPane();
        buttonGrid.setAlignment(Pos.CENTER);
        buttonGrid.setHgap(12);   // ปรับระยะห่างตรงนี้
        buttonGrid.setVgap(18);
        buttonGrid.setPadding(new Insets(50, 0, 10, -20));


        ColumnConstraints col1 = new ColumnConstraints();
        col1.setHalignment(HPos.RIGHT);

        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHalignment(HPos.LEFT);

        buttonGrid.getColumnConstraints().addAll(col1, col2);


        buttonGrid.add(newGameButton, 0, 0, 2, 1);
        buttonGrid.add(muteMusic, 0, 1);
        buttonGrid.add(muteSfx, 1, 1);
        buttonGrid.add(back, 0, 2, 2, 1);


        buttonGrid.setMaxWidth(420);
        buttonGrid.setPrefWidth(420);

        GridPane.setHalignment(newGameButton, HPos.CENTER);
        GridPane.setHalignment(back, HPos.CENTER);


        this.getChildren().add(buttonGrid);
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
