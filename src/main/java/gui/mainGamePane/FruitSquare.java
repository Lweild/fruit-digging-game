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

public class FruitSquare extends Pane {
    private int x,y;
    private boolean isDrawn;
    private boolean isDraft;
    private Color baseColor;
    private ImageView draftView;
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
    //private static final Image IMG404 = new Image("image/unnamed.png");
    private static final Image IMGDestroy = new Image("image/destroy.png");
    private static final Image IMGSand = new Image("image/sand.png");
    private static final Image IMGCross = new Image("image/cross.png");

    public FruitSquare(int x, int y){
        setX(x);
        setY(y);
        setBaseColor(Color.MOCCASIN);
        setPrefHeight(100);
        setPrefWidth(100);
//        setMinHeight(80);
//        setMinWidth(80);
        initializeCellColor();
        setOnMouseClicked(e -> onClickHandler());
    }

    public void initializeCellColor(){
        this.getChildren().clear();
        BackgroundFill bgFill = new BackgroundFill(baseColor, CornerRadii.EMPTY, Insets.EMPTY);
        this.setBackground(new Background(bgFill));
        draw(IMGSand, baseColor);
        setDrawn(false);
        setDraft(false);
    }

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
        }

        if(GameLogic.getInstance().checkGameEnd()){
            GameLogic.getInstance().setGameEnd(true);
            Stage mainStage = (Stage) ControlPane.getInstance().getScene().getWindow();
            EndScreen.display(mainStage);
        }
    }
    private void soundHandler(){
        SquareMark mark = GameLogic.getInstance().getSquareMarks()[x][y];
        if(mark == SquareMark.BEER){
            //SoundLogic.getInstance().playSFX("beer.wav");
        }
        else if(mark == SquareMark.BOMB){
            //SoundLogic.getInstance().playSFX("explosion.wav");
        }
        else{
            SoundLogic.getInstance().playSFX("dig1.wav");
        }
    }
    private int scoreHandler(){
        int scoreBefore = GameLogic.getInstance().getPoints();
        GameLogic.getInstance().updateState(x,y, SquareState.SECURED);
        GameObject obj = GameLogic.getInstance().getGrid()[x][y];
        obj.onDig();
        int scoreAfter = GameLogic.getInstance().getPoints();
        return scoreAfter - scoreBefore;
    }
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
    public void showAmountOfMines(){
        double picSize = 25;
        StackPane box = new StackPane();
        box.setPrefSize(picSize,picSize);
        box.setAlignment(Pos.CENTER);
//        box.setLayoutY(-5);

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
//        Text temp = new Text(s.name());
//        temp.setFont(Font.font(15));
//        p.getChildren().add(temp);
        this.getChildren().add(iv);
    }
    public void revealATileHandler(SquareState state){
        if(state == SquareState.CONCEALED) {
            this.drawDraft(GameLogic.getInstance().getSquareMarks()[x][y]);
            successfulUseSpecialShovel();
        }else{
            ControlPane.getInstance().addLogMessage("You need to choose the concealed tile");
        }
    }
    public void revealADestroyedTileHandler(SquareState state){
        if(state == SquareState.DESTROYED){
            this.drawDestroyedDraft(GameLogic.getInstance().getSquareMarks()[x][y]);
            successfulUseSpecialShovel();
        }else{
            ControlPane.getInstance().addLogMessage("You need to choose the destroyed tile");
        }
    }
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
    private void turnHandler(int scoreGained){
        GameLogic.getInstance().turnUse();
        if(GameLogic.getInstance().getTurns()>15) GameLogic.getInstance().setTurns(15);
        ControlPane.getInstance().updateScore();
        ControlPane.getInstance().updateTurn();
        ControlPane.getInstance().updateLastPoints(scoreGained);
//        ControlPane.getInstance().updateBombShield();
    }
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
    public void clearDraft(){
        if(draftView != null){
            this.getChildren().remove(draftView);
            draftView = null;
        }
    }
    private void successfulUseSpecialShovel(){
        GameLogic.getInstance().setUsingSpecial(false);
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public boolean isDrawn() {
        return isDrawn;
    }

    public void setDrawn(boolean drawn) {
        isDrawn = drawn;
    }

    public Color getBaseColor() {
        return baseColor;
    }

    public void setBaseColor(Color baseColor) {
        this.baseColor = baseColor;
    }

    public boolean isDraft() {
        return isDraft;
    }

    public void setDraft(boolean draft) {
        isDraft = draft;
    }

    public void onClickTest(){
        onClickHandler();
    }
}
