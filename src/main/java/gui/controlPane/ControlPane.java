package gui.controlPane;

import gui.TitleScreen;
import gui.controlPane.shop.ShopPane;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import logic.GameLogic;
import logic.ShovelMode;
import logic.SoundLogic;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.function.DoubleConsumer;

/** Statistics, active tool instructions and a bounded visible activity log. */
public class ControlPane extends VBox {
    private static ControlPane instance;
    private final Label turns = new Label();
    private final Label score = new Label();
    private final Label lastPoints = new Label();
    private final Label activeTool = new Label();
    private final Label instruction = new Label();
    private final VBox gameLog = new VBox(6);
    private final ArrayDeque<String> messages = new ArrayDeque<>();
    private final javafx.beans.property.StringProperty latestMessage = new javafx.beans.property.SimpleStringProperty("");
    private final ArrayList<ShovelSelection> shovels = new ArrayList<>();
    private final PowerUpPane powerUpPane = new PowerUpPane();

    public ControlPane() {
        setId("control-panel");
        getStyleClass().add("panel");
        setPadding(new Insets(16));
        setSpacing(14);
        setMinWidth(0);
        setPrefWidth(280);
        turns.setId("turns-value");
        score.setId("score-value");
        turns.getStyleClass().add("stat-value");
        score.getStyleClass().add("stat-value");
        VBox turnCard = new VBox(3, new Label("Turns left"), turns);
        VBox scoreCard = new VBox(3, new Label("Score"), score, lastPoints);
        turnCard.getStyleClass().add("stat-card");
        scoreCard.getStyleClass().add("stat-card");
        HBox.setHgrow(turnCard, Priority.ALWAYS);
        HBox.setHgrow(scoreCard, Priority.ALWAYS);
        HBox stats = new HBox(8, turnCard, scoreCard);
        HBox tools = new HBox(6);
        for (ShovelMode mode : ShovelMode.values()) {
            ShovelSelection shovel = new ShovelSelection(mode);
            shovels.add(shovel);
            tools.getChildren().add(shovel);
            HBox.setHgrow(shovel, Priority.ALWAYS);
        }
        activeTool.setId("active-tool");
        activeTool.getStyleClass().add("section-heading");
        instruction.setId("tool-instruction");
        instruction.setWrapText(true);
        instruction.setMaxWidth(Double.MAX_VALUE);
        VBox toolStatus = new VBox(5, activeTool, instruction);
        toolStatus.getStyleClass().add("tool-status");
        gameLog.setId("game-log");
        gameLog.setMinHeight(Region.USE_PREF_SIZE);
        getChildren().addAll(heading("Your expedition"), stats, tools, toolStatus,
                heading("Active effects"), powerUpPane, heading("Recent activity"), gameLog,
                createControls());
        updateScore();
        updateTurn();
        updateLastPoints(0);
        powerUpPane.updatePowerPane();
        refreshToolSelection();
        addLogMessage("Choose a shovel, then click a tile to dig.");
    }

    private static Label heading(String text) {
        Label label = new Label(text);
        label.getStyleClass().add("section-heading");
        return label;
    }

    private VBox createControls() {
        Button restart = new Button("New game");
        restart.getStyleClass().add("primary-button");
        restart.setOnAction(e -> { GameLogic.getInstance().newGame(); reset(); });
        Button menu = new Button("Back to menu");
        menu.setOnAction(e -> {
            Stage stage = (Stage) getScene().getWindow();
            stage.setScene(new TitleScreen(stage).getScene());
            GameLogic.getInstance().newGame();
            reset();
            SoundLogic.getInstance().playBGM("TitleScreen.mp3");
        });
        TilePane buttons = new TilePane(6, 6, restart, menu);
        buttons.setPrefColumns(2);
        for (var node : buttons.getChildren()) ((Button) node).setMaxWidth(Double.MAX_VALUE);
        SoundLogic sound = SoundLogic.getInstance();
        VBox audio = new VBox(7,
                volumeControl("Music", "music-volume-slider", sound.getMusicVolume(), sound::setMusicVolume),
                volumeControl("Effects", "effects-volume-slider", sound.getSfxVolume(), sound::setSfxVolume));
        audio.getStyleClass().add("audio-controls");
        return new VBox(10, buttons, audio);
    }

    private HBox volumeControl(String name, String id, double initialVolume, DoubleConsumer setter) {
        Label title = new Label(name);
        title.getStyleClass().add("volume-title");
        Slider slider = new Slider(0, 100, initialVolume * 100);
        slider.setId(id);
        slider.setBlockIncrement(10);
        slider.setMaxWidth(Double.MAX_VALUE);
        Label value = new Label();
        value.getStyleClass().add("volume-value");
        value.setMinWidth(36);
        value.setAlignment(javafx.geometry.Pos.CENTER_RIGHT);
        value.setText(Math.round(slider.getValue()) + "%");
        slider.valueProperty().addListener((observable, oldValue, newValue) -> {
            setter.accept(newValue.doubleValue() / 100.0);
            value.setText(Math.round(newValue.doubleValue()) + "%");
        });
        HBox row = new HBox(8, title, slider, value);
        row.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        row.getStyleClass().add("volume-row");
        HBox.setHgrow(slider, Priority.ALWAYS);
        return row;
    }

    public void reset() {
        messages.clear();
        updateScore();
        updateTurn();
        updateLastPoints(0);
        powerUpPane.updatePowerPane();
        ShopPane.getInstance().newGame();
        refreshToolSelection();
        addLogMessage("New game. Choose a shovel, then click a tile to dig.");
    }

    public void refreshToolSelection() {
        GameLogic logic = GameLogic.getInstance();
        shovels.forEach(ShovelSelection::refreshSelection);
        if (logic.isUsingSpecial()) {
            activeTool.setText("Special ability ready");
            instruction.setText(switch (logic.getSpecialShovelMode()) {
                case REVEALTILE -> "Reveal tile: choose a concealed tile to preview its contents.";
                case REVEALDESTROYEDTILE -> "Reveal destroyed: choose a destroyed tile to preview its contents.";
                case RECOVERDESTROYEDTILE -> "Recover tile: choose a destroyed tile to make it diggable again.";
                case UPGRADEFRUIT -> "Upgrade fruit: choose a fruit tile. Bombs, beer and top-tier fruit waste this ability.";
            });
        } else {
            activeTool.setText("Selected: " + logic.getShovelModeName());
            instruction.setText(switch (logic.getShovelMode()) {
                case MINES -> "Dig a tile to count nearby bombs.";
                case ANCHOR -> "Dig a tile to reveal a nearby low-value fruit.";
                case TREASURE -> "Dig a tile to identify a nearby high-value fruit.";
            });
        }
    }

    public static ControlPane getInstance() {
        if (instance == null) instance = new ControlPane();
        return instance;
    }
    public void updateScore() { score.setText(String.valueOf(GameLogic.getInstance().getPoints())); }
    public void updateTurn() { turns.setText(String.valueOf(GameLogic.getInstance().getTurns())); }
    public void updateCoins() { ShopPane.getInstance().updateCoins(GameLogic.getInstance().getCoins()); }
    public void updateLastPoints(int gained) { lastPoints.setText("Last dig: " + (gained >= 0 ? "+" : "") + gained); }
    public void updatePowerUpPane() { powerUpPane.updatePowerPane(); }
    public javafx.beans.property.ReadOnlyStringProperty instructionProperty() { return instruction.textProperty(); }
    public javafx.beans.property.ReadOnlyStringProperty activeToolProperty() { return activeTool.textProperty(); }
    public javafx.beans.property.ReadOnlyStringProperty latestMessageProperty() { return latestMessage; }

    public void addLogMessage(String message) {
        if (message == null || message.isBlank()) return;
        latestMessage.set(message);
        messages.addFirst(message);
        while (messages.size() > 4) messages.removeLast();
        gameLog.getChildren().clear();
        for (String entry : messages) {
            Label label = new Label(entry);
            label.setWrapText(true);
            label.setMaxWidth(Double.MAX_VALUE);
            label.getStyleClass().add("log-entry");
            gameLog.getChildren().add(label);
        }
    }
}
