package gui.mainGamePane;

import gui.EndScreen;
import gui.controlPane.ControlPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import logic.*;
import base.GameObject;
import model.Plum;
import model.Pomelo;

import java.awt.*;

/**
 * FruitSquare represents a single tile in the fruit digging game board.
 * Each square stores its position, visual state, and handles user interaction
 * such as digging, revealing, or using special shovel abilities.
 *
 * This class is responsible for:
 * - Rendering the tile background and objects
 * - Handling click events
 * - Displaying draft hints
 * - Updating the tile based on game logic
 */
public class FruitSquare extends Pane {

    /** X coordinate of the square in the grid. */
    private int x,y;

    /** Indicates whether the square has already been drawn. */
    private boolean isDrawn;

    /** Indicates whether the square is currently showing a draft hint. */
    private boolean isDraft;

    /** Base background color of the square. */
    private Color baseColor;

    /** ImageView used for displaying draft hints. */
    private ImageView draftView;
    private DigAnimation digAnimation;

    /** Image resources used for rendering game objects. */
    private static final Image IMGBomb = new Image("image/object/other/bomb.png");
    private static final Image IMGPeach = new Image("image/object/fruit/peach.png");
    private static final Image IMGPear = new Image("image/object/fruit/pear.png");
    private static final Image IMGPineapple = new Image("image/object/fruit/pineapple.png");
    private static final Image IMGPlum = new Image("image/object/fruit/plum.png");
    private static final Image IMGPumpkin = new Image("image/object/fruit/pumpkin.png");
    private static final Image IMGPomelo = new Image("image/object/fruit/pomelo.png");
    private static final Image IMGPapaya = new Image("image/object/fruit/papaya.png");
    private static final Image IMGPomegranate = new Image("image/object/fruit/pomegranate.png");
    private static final Image IMGBeer = new Image("image/object/other/beer.png");
    private static final Image IMGDestroy = new Image("image/destroy.png");
    private static final Image IMGSand = new Image("image/sand.png");
    private static final Image IMGCross = new Image("image/cross.png");

    /**
     * Constructs a FruitSquare with the specified grid coordinates.
     *
     * @param x the x-coordinate of the square
     * @param y the y-coordinate of the square
     */
    public FruitSquare(int x, int y){
        setX(x);
        setY(y);
        setBaseColor(Color.MOCCASIN);
        setPrefHeight(100);
        setPrefWidth(100);
        initializeCellColor();
        setOnMouseClicked(e -> onClickHandler());
        sceneProperty().addListener((observable, previous, current) -> {
            if (current == null) stopDigAnimation();
        });
    }

    /**
     * Initializes the square's background and resets its visual state.
     */
    public void initializeCellColor(){
        stopDigAnimation();
        this.getChildren().clear();
        BackgroundFill bgFill = new BackgroundFill(baseColor, CornerRadii.EMPTY, Insets.EMPTY);
        this.setBackground(new Background(bgFill));
        draw(IMGSand, baseColor);
        setDrawn(false);
        setDraft(false);
    }

    /**
     * Handles click events on the square.
     * This method triggers digging logic, score updates, special shovel usage,
     * and checks whether the game has ended.
     */
    private void onClickHandler(){
        if(GameLogic.getInstance().checkGameEnd()) return;

        SquareState state = GameLogic.getInstance().getSquareStates()[x][y];
        SquareMark mark = GameLogic.getInstance().getSquareMarks()[x][y];

        if(GameLogic.getInstance().isUsingSpecial()){
            SpecialShovelMode shovelMode = GameLogic.getInstance().getSpecialShovelMode();
            if(shovelMode == SpecialShovelMode.REVEALTILE) revealATileHandler(state);
            else if (shovelMode == SpecialShovelMode.REVEALDESTROYEDTILE) revealADestroyedTileHandler(state);
            else if (shovelMode == SpecialShovelMode.RECOVERDESTROYEDTILE) recoverADestroyedTile(state);
            else if (shovelMode == SpecialShovelMode.UPGRADEFRUIT) upgradeFruitHandler();
        }else {
            if (state == SquareState.SECURED || state == SquareState.DESTROYED) return;
            GameLogic.getInstance().setSummary(mark, 1);
            int scoreGained = scoreHandler();
            soundHandler();

            if (mark == SquareMark.BOMB || mark == SquareMark.PUMPKIN) {
                if (this.getParent() instanceof FruitSquarePane) {
                    ((FruitSquarePane) this.getParent()).refreshAround(x, y);
                }
            }

            this.getChildren().clear();

            ShovelMode shovelMode = GameLogic.getInstance().getShovelMode();
            if (shovelMode == ShovelMode.MINES) minesModeHandler();
            else if (shovelMode == ShovelMode.ANCHOR) anchorModeHandler();
            else if (shovelMode == ShovelMode.TREASURE) treasureModeHandler();

            Image correctMark = drawCorrectState(mark);
            draw(correctMark, Color.AQUA);

            turnHandler(scoreGained);
            playDigAnimation(shovelMode, scoreGained);
        }

        if(GameLogic.getInstance().checkGameEnd()){
            GameLogic.getInstance().setGameEnd(true);
            Stage mainStage = (Stage) ControlPane.getInstance().getScene().getWindow();
            EndScreen.display(mainStage);
        }
    }

    private void playDigAnimation(ShovelMode mode, int points) {
        stopDigAnimation();
        digAnimation = new DigAnimation(mode, points);
        getChildren().add(digAnimation);
        digAnimation.play(this::stopDigAnimation);
    }

    private void stopDigAnimation() {
        if (digAnimation != null) {
            digAnimation.stop();
            getChildren().remove(digAnimation);
            digAnimation = null;
        }
    }

    /**
     * Plays sound effects depending on the object revealed in the square.
     */
    private void soundHandler(){
        SquareMark mark = GameLogic.getInstance().getSquareMarks()[x][y];
        if(mark == SquareMark.BEER){
        }
        else if(mark == SquareMark.BOMB){
        }
        else{
            SoundLogic.getInstance().playSFX("dig1.wav");
        }
    }

    /**
     * Handles scoring when a square is dug.
     *
     * @return the score gained from digging this square
     */
    private int scoreHandler(){
        int scoreBefore = GameLogic.getInstance().getPoints();
        GameLogic.getInstance().updateState(x,y, SquareState.SECURED);
        GameObject obj = GameLogic.getInstance().getGrid()[x][y];
        obj.onDig();
        int scoreAfter = GameLogic.getInstance().getPoints();
        return scoreAfter - scoreBefore;
    }

    /**
     * Handles Mines shovel mode logic.
     * Displays the number of bombs around the selected square.
     */
    private void minesModeHandler(){
        int bombs = GameLogic.getInstance().minesMode(this.x,this.y);
        String b = "";
        if(bombs>1) b = "bombs";else b = "bomb";
        String mess = "Mines! There are " + bombs + " " + b + " nearby.";
        if(bombs==0) mess = "Mines! There are no bomb nearby.";
        ControlPane.getInstance().addLogMessage(mess);
        showAmountOfMines();
        if(GameLogic.getInstance().isMinesUpgrade()){
            GameLogic.getInstance().upgradeMinesMode(x,y);
            GameLogic.getInstance().setMinesUpgrade(false);
        }
    }

    /**
     * Handles Anchor shovel mode logic which reveals a nearby fruit.
     */
    private void anchorModeHandler(){
        if(GameLogic.getInstance().isAnchorUpgrade()){
            GameLogic.getInstance().upgradeAnchorMode(x,y);
            GameLogic.getInstance().setAnchorUpgrade(false);
        } else {
            Point p = GameLogic.getInstance().anchorMode(this.x, this.y);
            if(p!=null){
                int px = (int) p.getX();
                int py = (int) p.getY();
                SquareMark hiddenMark = GameLogic.getInstance().getSquareMarks()[px][py];
                FruitSquare target = ((FruitSquarePane)this.getParent()).getSquare(px,py);
                String mess = "";
                if(target!=null){
                    target.drawDraft(hiddenMark);
                    String fruit = hiddenMark.name();
                    mess = "Anchor! The " + fruit + " nearby is revealed.";
                }
                ControlPane.getInstance().addLogMessage(mess);
            }
        }
    }

    /**
     * Handles Treasure shovel mode logic which reveals valuable fruits nearby.
     */
    private void treasureModeHandler(){
        if(GameLogic.getInstance().isTreasureUpgrade()){
            Point p = GameLogic.getInstance().upgradeTreasureMode(this.x, this.y);
            if(p!=null){
                int px = (int) p.getX();
                int py = (int) p.getY();
                SquareMark hiddenMark = GameLogic.getInstance().getSquareMarks()[px][py];
                FruitSquare target = ((FruitSquarePane)this.getParent()).getSquare(px,py);
                String mess = "";
                if(target!=null){
                    target.drawDraft(hiddenMark);
                    String fruit = hiddenMark.name();
                    mess = "Upgraded Treasure! The " + fruit + " nearby is revealed.";
                }
                ControlPane.getInstance().addLogMessage(mess);
            }
            GameLogic.getInstance().setTreasureUpgrade(false);
        }else{
            SquareMark s = GameLogic.getInstance().treasureMode(this.x, this.y);
            String mess = "";
            if(s!=null)
                mess = "Treasure! There is a " + s.name() + " nearby.";
            else
                mess = "Treasure! There is no fruit nearby.";
            ControlPane.getInstance().addLogMessage(mess);
            showMostValuableFruit();
        }
    }

    /**
     * Displays the number of nearby bombs visually on the square.
     */
    public void showAmountOfMines(){
        double picSize = 25;
        StackPane box = new StackPane();
        box.setPrefSize(picSize,picSize);
        box.setAlignment(Pos.CENTER);

        ImageView iv = new ImageView(IMGBomb);
        iv.setFitHeight(picSize);
        iv.setFitWidth(picSize);

        Text t = new Text(String.valueOf(GameLogic.getInstance().minesMode(this.x,this.y)));
        t.setFont(Font.font("Arial", FontWeight.BOLD, picSize / 2));
        t.setFill(Color.WHITE);
        t.setTranslateX(-2.5);
        t.setTranslateY(1.5);

        box.getChildren().addAll(iv,t);
        this.getChildren().add(box);
    }

    /**
     * Displays the most valuable fruit detected in treasure mode.
     */
    public void showMostValuableFruit(){
        SquareMark s = GameLogic.getInstance().treasureMode(this.x, this.y);
        Image i;
        if(s == SquareMark.PAPAYA) i = IMGPapaya;
        else if(s == SquareMark.PEACH) i =  IMGPeach;
        else if(s == SquareMark.PEAR) i =  IMGPear;
        else if(s == SquareMark.PINEAPPLE) i =  IMGPineapple;
        else if(s == SquareMark.PLUM) i =  IMGPlum;
        else if(s == SquareMark.POMELO) i =  IMGPomelo;
        else if(s == SquareMark.PUMPKIN) i =  IMGPumpkin;
        else if(s == SquareMark.POMEGRANATE) i =  IMGPomegranate;
        else i =  IMGCross;

        ImageView iv = new ImageView(i);
        iv.setFitWidth(20);
        iv.setFitHeight(20);
        this.getChildren().add(iv);
    }

    /**
     * Reveals a concealed tile using the special shovel ability.
     *
     * @param state current state of the square
     */
    public void revealATileHandler(SquareState state){
        if(state == SquareState.CONCEALED) {
            this.drawDraft(GameLogic.getInstance().getSquareMarks()[x][y]);
            successfulUseSpecialShovel();
        }else{
            ControlPane.getInstance().addLogMessage("You need to choose the concealed tile");
        }
    }

    /**
     * Reveals a destroyed tile using a special shovel.
     *
     * @param state current state of the square
     */
    public void revealADestroyedTileHandler(SquareState state){
        if(state == SquareState.DESTROYED){
            this.drawDestroyedDraft(GameLogic.getInstance().getSquareMarks()[x][y]);
            successfulUseSpecialShovel();
        }else{
            ControlPane.getInstance().addLogMessage("You need to choose the destroyed tile");
        }
    }

    /**
     * Recovers a destroyed tile and resets it to a concealed state.
     *
     * @param state current state of the square
     */
    public void recoverADestroyedTile(SquareState state){
        if(state == SquareState.DESTROYED){
            GameLogic.getInstance().setSquareStates(SquareState.CONCEALED,x,y);
            this.drawCorrectState(SquareMark.EMPTY);
            draw(IMGSand, baseColor);
            successfulUseSpecialShovel();
        }else{
            ControlPane.getInstance().addLogMessage("You need to choose the destroyed tile");
        }
    }

    /**
     * Upgrades the fruit in the current tile to a higher-value fruit.
     */
    public void upgradeFruitHandler(){
        SquareMark curMark = GameLogic.getInstance().getSquareMarks()[x][y];
        SquareMark newMark = SquareMark.EMPTY;

        if(curMark == SquareMark.BOMB || curMark == SquareMark.BEER || curMark == SquareMark.POMEGRANATE)
            ControlPane.getInstance().addLogMessage("You just wasted your power up");
        else if(curMark == SquareMark.PLUM) {
            GameLogic.getInstance().setGrid(new Pomelo(),x,y);
            newMark = SquareMark.POMELO;
        }
        else if(curMark == SquareMark.POMELO) newMark = SquareMark.PUMPKIN;
        else if(curMark == SquareMark.PUMPKIN) newMark = SquareMark.PINEAPPLE;
        else if(curMark == SquareMark.PINEAPPLE) newMark = SquareMark.PEAR;
        else if(curMark == SquareMark.PEAR) newMark = SquareMark.PEACH;
        else if(curMark == SquareMark.PEACH) newMark = SquareMark.PAPAYA;
        else if(curMark == SquareMark.PAPAYA) newMark = SquareMark.POMEGRANATE;

        if(newMark != SquareMark.EMPTY){
            GameLogic.getInstance().setSquareMarks(newMark,x,y);
            GameLogic.getInstance().setGrid(GameLogic.getInstance().getFruitByMarks(x,y),x,y);
            ControlPane.getInstance().addLogMessage("The fruit in this pane is done upgrading");
            if(isDraft) {
                clearDraft();
                isDraft = false;
                drawDraft(newMark);
                if(!isDraft) drawDestroyedDraft(newMark);
            }
        }
        successfulUseSpecialShovel();
    }

    /**
     * Updates turn usage, score display, and remaining turns.
     *
     * @param scoreGained score gained during the turn
     */
    private void turnHandler(int scoreGained){
        GameLogic.getInstance().turnUse();
        if(GameLogic.getInstance().getTurns()>15) GameLogic.getInstance().setTurns(15);
        ControlPane.getInstance().updateScore();
        ControlPane.getInstance().updateTurn();
        ControlPane.getInstance().updateLastPoints(scoreGained);
    }

    /**
     * Draws an image on the square with the specified background color.
     *
     * @param image object image
     * @param backgroundColor background color of the square
     */
    private void draw(Image image, Color backgroundColor){
        BackgroundFill backgroundFill = new BackgroundFill(backgroundColor, CornerRadii.EMPTY, Insets.EMPTY);
        BackgroundSize bgSize = new BackgroundSize(100, 100, false, false, false, false);

        BackgroundImage sandLayer = new BackgroundImage(IMGSand, null, null,null, bgSize);
        BackgroundImage objectLayer = new BackgroundImage(image, null, null, null, bgSize);
        this.setBackground(new Background(
                new BackgroundFill[]{backgroundFill},
                new BackgroundImage[]{sandLayer, objectLayer}
        ));
        setDrawn(true);
    }

    /**
     * Draws a draft hint of a fruit on the square.
     *
     * @param mark fruit type to display
     */
    public void drawDraft(SquareMark mark){
        SquareState state = GameLogic.getInstance().getSquareStates()[x][y];
        if(state != SquareState.CONCEALED) return;
        if(draftView != null)  this.getChildren().remove(draftView);
        Image img = drawCorrectState(mark);
        draftView = new ImageView(img);
        draftView.setOpacity(0.4);
        draftView.setFitWidth(60);
        draftView.setFitHeight(60);
        draftView.setLayoutX(20);
        draftView.setLayoutY(20);
        setDraft(true);
        this.getChildren().add(draftView);
    }

    /**
     * Draws a draft hint for a destroyed tile.
     *
     * @param mark fruit type to display
     */
    public void drawDestroyedDraft(SquareMark mark){
        SquareState state = GameLogic.getInstance().getSquareStates()[x][y];
        if(state != SquareState.DESTROYED) return;
        if(draftView != null)  this.getChildren().remove(draftView);
        Image img = drawCorrectState(mark);
        draftView = new ImageView(img);
        draftView.setOpacity(0.6);
        draftView.setFitWidth(60);
        draftView.setFitHeight(60);
        draftView.setLayoutX(20);
        draftView.setLayoutY(20);
        setDraft(true);
        this.getChildren().add(draftView);
    }

    /**
     * Returns the correct image corresponding to a SquareMark.
     *
     * @param mark the mark to render
     * @return image corresponding to the mark
     */
    public Image drawCorrectState(SquareMark mark){
        if(mark == SquareMark.BOMB) return IMGBomb;
        else if(mark == SquareMark.BEER) return IMGBeer;
        else if(mark == SquareMark.PAPAYA) return IMGPapaya;
        else if(mark == SquareMark.PEACH) return IMGPeach;
        else if(mark == SquareMark.PEAR) return IMGPear;
        else if(mark == SquareMark.PINEAPPLE) return IMGPineapple;
        else if(mark == SquareMark.PLUM) return IMGPlum;
        else if(mark == SquareMark.POMELO) return IMGPomelo;
        else if(mark == SquareMark.PUMPKIN) return IMGPumpkin;
        else if(mark == SquareMark.POMEGRANATE) return IMGPomegranate;
        else if(mark == SquareMark.EMPTY) return IMGDestroy;
        else return IMGSand;
    }

    /**
     * Updates the image displayed on the square based on the current game state.
     */
    public void updateImage(){
        SquareState state = GameLogic.getInstance().getSquareStates()[x][y];
        SquareMark mark = GameLogic.getInstance().getSquareMarks()[x][y];
        GameObject[][] grid = GameLogic.getInstance().getGrid();
        if(state!=SquareState.CONCEALED){
            clearDraft();
        }
        if(grid[x][y]!=null && grid[x][y].isRevealed()){
            Image correctMark = drawCorrectState(mark);
            draw(correctMark, Color.AQUA);
        }
        else if (state == SquareState.DESTROYED){
            draw(IMGDestroy, Color.RED);
        }
        else {
            initializeCellColor();
        }
    }

    /**
     * Removes any draft hint currently displayed on the square.
     */
    public void clearDraft(){
        if(draftView != null){
            this.getChildren().remove(draftView);
            draftView = null;
        }
    }

    /**
     * Marks the successful use of a special shovel.
     */
    private void successfulUseSpecialShovel(){
        GameLogic.getInstance().setUsingSpecial(false);
        ControlPane.getInstance().refreshToolSelection();
    }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public boolean isDrawn() { return isDrawn; }
    public void setDrawn(boolean drawn) { isDrawn = drawn; }

    public Color getBaseColor() { return baseColor; }
    public void setBaseColor(Color baseColor) { this.baseColor = baseColor; }

    public boolean isDraft() { return isDraft; }
    public void setDraft(boolean draft) { isDraft = draft; }

    /**
     * Method used for testing click behavior programmatically.
     */
    public void onClickTest(){
        onClickHandler();
    }
}
