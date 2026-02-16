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

    public FruitSquare(int x, int y){
        setX(x);
        setY(y);
        setBaseColor(Color.MOCCASIN);
        setPrefHeight(80);
        setPrefWidth(80);
        setMinHeight(80);
        setMinWidth(80);
        initializeCellColor();
        setOnMouseClicked(e -> onClickHandler());
    }
    public void initializeCellColor(){
        BackgroundFill bgFill = new BackgroundFill(baseColor, CornerRadii.EMPTY, Insets.EMPTY);
        this.setBackground(new Background(bgFill));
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

        ShovelMode shovelMode = GameLogic.getInstance().getShovelMode();
        if(shovelMode == ShovelMode.MINES){
            int bombs = GameLogic.getInstance().minesMode(this.x,this.y);

        }
        else if(shovelMode == ShovelMode.ANCHOR){
            Point p = GameLogic.getInstance().anchorMode(this.x, this.y);

        }
        else if(shovelMode == ShovelMode.TREASURE){
            SquareMark s = GameLogic.getInstance().treasureMode(this.x, this.y);

        }


        GameLogic.getInstance().turnUse();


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
