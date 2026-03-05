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

        // ===== โปร่งใส — ให้ background ของ root HBox โชว์แทน =====
        this.setBackground(Background.EMPTY);
        // ===========================================================

        initializeText();
        initializeGameLog();
        initializeShovel();
        initializePowerUpPane();
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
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
        HBox hbox = new HBox();
        score = new Text("Score: 0");
        lastPoints = new Text(" (+ 0)");
        money = new Text("Money : 0");
        turns = new Text("Turns Left: 15");
        hbox.setAlignment(Pos.CENTER);
        hbox.getChildren().addAll(score, lastPoints);

        this.getChildren().addAll(turns, money, hbox);
    }

    private void initializeShovel() {
        StackPane minesPane = new ShovelSelection(ShovelMode.MINES);
        StackPane anchorPane = new ShovelSelection(ShovelMode.ANCHOR);
        StackPane treasurePane = new ShovelSelection(ShovelMode.TREASURE);

        GridPane shovelGrid = new GridPane();
        shovelGrid.setAlignment(Pos.CENTER);
        shovelGrid.setHgap(20); // spacing between columns
        shovelGrid.setPadding(new Insets(10, 0, 10, 0));
        shovelGrid.setMaxWidth(Double.MAX_VALUE);

        // Set column constraints to make them evenly spaced
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(33.33);
        col1.setHalignment(HPos.CENTER);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(33.33);
        col2.setHalignment(HPos.CENTER);
        ColumnConstraints col3 = new ColumnConstraints();
        col3.setPercentWidth(33.33);
        col3.setHalignment(HPos.CENTER);
        shovelGrid.getColumnConstraints().addAll(col1, col2, col3);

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
        newGameButton.setPrefHeight(45);
        newGameButton.setFont(Font.font(16));
        newGameButton.setStyle("""
                -fx-background-color: linear-gradient(#ffcc66, #ff9933);
                -fx-background-radius: 22;
                -fx-font-size: 16px;
                -fx-font-weight: bold;
                -fx-text-fill: #3a2e1f;
                -fx-padding: 10 35 10 35;
                -fx-cursor: hand;
                """);
        newGameButton.setOnMouseEntered(_ -> {
            newGameButton.setScaleX(1.08);
            newGameButton.setScaleY(1.08);
        });
        newGameButton.setOnMouseExited(_ -> {
            newGameButton.setScaleX(1);
            newGameButton.setScaleY(1);
        });
        newGameButton.setOnAction(_ -> {
            GameLogic.getInstance().newGame();
            powerUpPane.updatePowerPane();
            reset();
        });

        Button muteMusic = new Button("Mute Music");
        Button muteSfx = new Button("Mute SFX");
        Button back = new Button("Back to Main Menu");
        String buttonStyle = """
                -fx-font-size: 13px;
                -fx-font-weight: bold;
                -fx-padding: 8 15 8 15;
                -fx-background-radius: 8;
                -fx-cursor: hand;
                -fx-border-width: 1;
                -fx-border-color: #8b7355;
                """;
        muteMusic.setStyle(buttonStyle + "-fx-background-color: #d4a574;");
        muteSfx.setStyle(buttonStyle + "-fx-background-color: #d4a574;");
        back.setStyle(buttonStyle + "-fx-background-color: #d4a574;");
        muteMusic.setOnMouseClicked(_ -> {
            boolean isMuted = SoundLogic.getInstance().toggleMuteMusic();
            muteMusic.setText(isMuted ? "Unmute Music" : "Mute Music");
        });
        muteSfx.setOnMouseClicked(_ -> {
            boolean isMuted = SoundLogic.getInstance().toggleMuteSfx();
            muteSfx.setText(isMuted ? "Unmute SFX" : "Mute SFX");
        });
        back.setOnMouseClicked(_ -> {
            Stage window = (Stage) back.getScene().getWindow();
            TitleScreen titleScreen = new TitleScreen(window);
            window.setScene(titleScreen.getScene());
            GameLogic.getInstance().newGame();
            reset();
            SoundLogic.getInstance().playBGM("TitleScreen.mp3");
        });

        GridPane buttonGrid = new GridPane();
        buttonGrid.setAlignment(Pos.CENTER);
        buttonGrid.setHgap(18);
        buttonGrid.setVgap(18);
        buttonGrid.setPadding(new Insets(10, 0, 10, 0));
        buttonGrid.setMaxWidth(Double.MAX_VALUE);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);
        col1.setHalignment(HPos.CENTER);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);
        col2.setHalignment(HPos.CENTER);
        buttonGrid.getColumnConstraints().addAll(col1, col2);

        RowConstraints row1 = new RowConstraints();
        row1.setPercentHeight(50);
        row1.setValignment(VPos.CENTER);
        RowConstraints row2 = new RowConstraints();
        row2.setPercentHeight(50);
        row2.setValignment(VPos.CENTER);
        buttonGrid.getRowConstraints().addAll(row1, row2);

        buttonGrid.add(newGameButton, 0, 0);
        buttonGrid.add(muteMusic, 1, 0);
        buttonGrid.add(muteSfx, 0, 1);
        buttonGrid.add(back, 1, 1);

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
        score.setText("Score: " + GameLogic.getInstance().getPoints());
    }

    public void updateCoins() {
        money.setText("Coin : " + GameLogic.getInstance().getCoins());
    }

    public void updateTurn() {
        turns.setText("Turns Left: " + GameLogic.getInstance().getTurns());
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
