package gui;

import javafx.geometry.Insets;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import logic.GameLogic;
import logic.ShovelMode;
import logic.SquareMark;
import logic.SquareState;
import model.GameObject;

import java.awt.*;

public class FruitSquare extends Pane {
    private int x,y;
    private boolean isDrawn;
    private Color baseColor;
    private static final Image IMGBomb = new Image("image/bomb.png");
    private static final Image IMGPeach = new Image("image/peach.png");
    private static final Image IMGPear = new Image("image/pear.png");
    private static final Image IMGPineapple = new Image("image/pineapple.png");
    private static final Image IMGPlum = new Image("image/plum.png");
    private static final Image IMGPumpkin = new Image("image/pumpkin.png");
    private static final Image IMGPomelo = new Image("image/pomelo.png");
    private static final Image IMGPapaya = new Image("image/papaya.png");
    private static final Image IMGPomegranate = new Image("image/pomegranate.png");
    private static final Image IMGBeer = new Image("image/beer.png");
    private static final Image IMG404 = new Image("image/unnamed.png");
    private static final Image IMGDestroy = new Image("image/destroy.png");
    private static final Image IMGSand = new Image("image/sand.png");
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
        BackgroundFill bgFill = new BackgroundFill(baseColor, CornerRadii.EMPTY, Insets.EMPTY);
        this.setBackground(new Background(bgFill));
        draw(IMGSand, Color.YELLOW);
        setDrawn(false);
    }
    private void onClickHandler(){
        SquareState state = GameLogic.getInstance().getSquareStates()[x][y];
        SquareMark mark = GameLogic.getInstance().getSquareMarks()[x][y];
        if(GameLogic.getInstance().checkGameEnd()) return;
        if(state == SquareState.SECURED || state == SquareState.DESTROYED) return;

        GameLogic.getInstance().updateState(x,y, SquareState.SECURED);
        GameObject obj = GameLogic.getInstance().getGrid()[x][y];
        obj.onDig();
        if(mark==SquareMark.BOMB || mark==SquareMark.PUMPKIN){
            if(this.getParent() instanceof FruitSquarePane){
                ((FruitSquarePane) this.getParent()).refreshAll();
            }
        }
        ShovelMode shovelMode = GameLogic.getInstance().getShovelMode();
        if(shovelMode == ShovelMode.MINES){
            int bombs = GameLogic.getInstance().minesMode(this.x,this.y);
            String b = "";
            if(bombs>1) b = "bombs";else b = "bomb";
            String mess = "Mines! There are " + bombs + " " + b + " nearby.";
            ControlPane.getInstance().addLogMessage(mess);
        }
        else if(shovelMode == ShovelMode.ANCHOR){
            Point p = GameLogic.getInstance().anchorMode(this.x, this.y);
            String mess = "Anchor! There is a fruit at " + p.getX() + ", " + p.getY();
            ControlPane.getInstance().addLogMessage(mess);
        }
        else if(shovelMode == ShovelMode.TREASURE){
            SquareMark s = GameLogic.getInstance().treasureMode(this.x, this.y);
            String mess = "Treasure! There is a " + s.name() + " nearby.";
            ControlPane.getInstance().addLogMessage(mess);
        }
        Image correctMark = drawCorrectState(mark);
        draw(correctMark, Color.AQUA);
        if(this.getParent() instanceof FruitSquarePane){
            ((FruitSquarePane) this.getParent()).refreshAll();
        }

        GameLogic.getInstance().turnUse();
        ControlPane.getInstance().updateScore();
        ControlPane.getInstance().updateTurn();

    }

    private void draw(Image image, Color backgroundColor){
        BackgroundFill backgroundFill = new BackgroundFill(backgroundColor, CornerRadii.EMPTY, Insets.EMPTY);
        BackgroundFill[] backgroundFills = {backgroundFill};
        BackgroundSize bgSize = new BackgroundSize(100, 100, false, false, false, false);
        BackgroundImage bgImg = new BackgroundImage(image, null, null,null, bgSize);
        BackgroundImage[] bgImgs = {bgImg};
        this.setBackground(new Background(backgroundFills, bgImgs));
        setDrawn(true);
    }

    public void drawDraft(){
        SquareState state = GameLogic.getInstance().getSquareStates()[x][y];
        SquareMark mark = GameLogic.getInstance().getSquareMarks()[x][y];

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
        else return IMG404;
    }

    public void updateImage(){
        SquareState state = GameLogic.getInstance().getSquareStates()[x][y];
        SquareMark mark = GameLogic.getInstance().getSquareMarks()[x][y];
        GameObject[][] grid = GameLogic.getInstance().getGrid();
        if(grid[x][y].isRevealed() && grid[x][y]!=null){
           Image correctMark = drawCorrectState(mark);
           draw(correctMark, Color.AQUA);
        }
        else if (state == SquareState.DESTROYED){
            draw(IMGDestroy, Color.RED);
        }
        else initializeCellColor();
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
}
