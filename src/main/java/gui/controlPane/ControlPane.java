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

/**
 * ControlPane represents the right-side control panel of the game UI.
 *
 * <p>This pane contains the following elements:
 * <ul>
 *     <li>Game statistics (score, turns, last points gained)</li>
 *     <li>Shovel selection controls</li>
 *     <li>Power-up controls</li>
 *     <li>Game control buttons such as new game, mute audio, and return to menu</li>
 * </ul>
 *
 * <p>The class follows a Singleton pattern to ensure that only one instance
 * of the control panel exists during the game.</p>
 */
public class ControlPane extends VBox {

    /** Singleton instance of ControlPane */
    private static ControlPane instance;

    /** Text displaying remaining turns */
    private Text turns;

    /** Text displaying the current score */
    private Text score;

    /** Text displaying the last points gained or lost */
    private Text lastPoints;

    /** Text displaying game log messages */
    private Text gameLog;

    /** Pane containing power-up controls */
    private PowerUpPane powerUpPane;

    /** Button pane for returning to menu */
    private Pane backToMenuButton;

    /** Button pane for muting/unmuting music */
    private Pane muteMusicButton;

    /** Button pane for muting/unmuting sound effects */
    private Pane muteSFXButton;

    /** Button pane for starting a new game */
    private Pane newGameButton;

    /** GridPane holding control buttons */
    private GridPane buttonPane;

    /** Image for back to menu button */
    private static final Image backToMenuImg = new Image("image/button/BackToMenu.png");

    /** Image for mute music button */
    private static final Image muteMusicImg = new Image("image/button/MuteMusic.png");

    /** Image for mute sound effects button */
    private static final Image muteSFXImg = new Image("image/button/MuteSFX.png");

    /** Image for unmute music button */
    private static final Image unMuteMusicImg = new Image("image/button/UnmuteMusic.png");

    /** Image for unmute sound effects button */
    private static final Image unMuteSFXImg = new Image("image/button/UnmuteSFX.png");

    /** Image for new game button */
    private static final Image newGameImg = new Image("image/button/NewGame.png");

    /**
     * Constructs the ControlPane and initializes all UI components
     * including score display, shovel selection, power-ups, and control buttons.
     */
    public ControlPane() {
        this.setPadding(new Insets(30));
        this.setSpacing(25);
        this.setPrefWidth(400);
        this.setAlignment(Pos.CENTER);
        this.setTranslateY(-10);

        this.setBackground(Background.EMPTY);

        initializeText();
        gameLog = new Text();
        initializeShovel();
        initializePowerUpPane();
        Region spacer = new Region();
        spacer.setPrefHeight(30);
        this.getChildren().add(spacer);

        initializeButtonGrid();
    }

    /**
     * Resets the control panel UI when a new game starts.
     * Updates score, turns, coins, and power-up display.
     */
    public void reset() {
        gameLog.setText("");
        updateScore();
        updateTurn();
        updateCoins();
        updateLastPoints(0);
        powerUpPane.updatePowerPane();
        ShopPane.getInstance().newGame();
    }

    /**
     * Initializes score and turn display elements.
     */
    private void initializeText() {
        turns = new Text("15");
        turns.setStyle("-fx-font-size:30px;"
                + "-fx-font-family:'Fredoka';"
                + "-fx-fill:black;");
        turns.setTranslateX(100);
        turns.setTranslateY(8);

        HBox hbox = new HBox();

        int scoreX = 170;
        int scoreY = 16;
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

        hbox.getChildren().addAll(score, lastPoints);
        hbox.setAlignment(Pos.CENTER_LEFT);

        this.getChildren().addAll(turns, hbox);
        this.setSpacing(35);
    }

    /**
     * Initializes shovel selection UI allowing the player to choose
     * between different digging modes.
     */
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
        shovelGrid.setHgap(20);
        shovelGrid.setPadding(new Insets(10, 0, 10, 0));
        shovelGrid.setMaxWidth(Double.MAX_VALUE);

        shovelGrid.add(animPane1, 0, 0);
        shovelGrid.add(animPane2, 1, 0);
        shovelGrid.add(animPane3, 2, 0);

        this.getChildren().add(shovelGrid);
    }

    /**
     * Initializes the game log display.
     */
    private void initializeGameLog() {
        gameLog = new Text();
        this.getChildren().add(gameLog);
    }

    /**
     * Initializes the grid of control buttons such as
     * new game, mute audio, and back to menu.
     */
    private void initializeButtonGrid() {

        backToMenuButton = initializeButton(backToMenuImg);
        if(SoundLogic.getInstance().isMuteMusic()){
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

    /**
     * Creates a clickable image button with animation effects.
     *
     * @param image the image used for the button
     * @return a pane containing the animated button
     */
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
            }else if(image.equals(muteSFXImg) || image.equals(unMuteSFXImg)){
                boolean isMuted = SoundLogic.getInstance().toggleMuteSfx();
                imageView.setImage(isMuted ? unMuteSFXImg : muteSFXImg);
            }else if(image.equals(newGameImg)){
                GameLogic.getInstance().newGame();
                powerUpPane.updatePowerPane();
                reset();
            }
        });

        imageView.setOnMousePressed(e -> {
            imageView.setScaleX(0.8);
            imageView.setScaleY(0.8);
        });
        imageView.setOnMouseReleased(e -> {
            imageView.setScaleX(1);
            imageView.setScaleY(1);
        });

        AnimPane pane = new AnimPane();
        pane.getChildren().add(imageView);

        return pane;
    }

    /**
     * Initializes the PowerUpPane UI component.
     */
    private void initializePowerUpPane() {
        powerUpPane = new PowerUpPane();
        this.getChildren().add(powerUpPane);
    }

    /**
     * Returns the singleton instance of ControlPane.
     *
     * @return ControlPane instance
     */
    public static ControlPane getInstance() {
        if (instance == null) instance = new ControlPane();
        return instance;
    }

    /**
     * Updates the score display.
     */
    public void updateScore() {
        score.setText("" + GameLogic.getInstance().getPoints());
    }

    /**
     * Updates the coin display in the shop pane.
     */
    public void updateCoins() {
        ShopPane.getInstance().updateCoins(GameLogic.getInstance().getCoins());
    }

    /**
     * Updates the remaining turns display.
     */
    public void updateTurn() {
        turns.setText("" + GameLogic.getInstance().getTurns());
    }

    /**
     * Displays a message in the game log.
     *
     * @param message message to display
     */
    public void addLogMessage(String message) {
        gameLog.setText(message);
    }

    /**
     * Updates the last points gained or lost display.
     *
     * @param gained points gained in the last move
     */
    public void updateLastPoints(int gained) {
        String sign = "+";
        if (gained < 0) sign = "-";
        lastPoints.setText(" (" + sign + " " + Math.abs(gained) + ")");
    }

    /**
     * Updates the power-up pane display.
     */
    public void updatePowerUpPane() {
        powerUpPane.updatePowerPane();
    }
}