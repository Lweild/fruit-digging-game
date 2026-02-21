package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.ImageCursor;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import logic.GameLogic;
import logic.ShovelMode;
import logic.SquareMark;

import java.awt.*;
import java.lang.classfile.instruction.SwitchCase;
import java.util.ArrayList;

public class FruitSquarePane extends GridPane {
    private ArrayList<FruitSquare> allCells;
    private static final Image IMGMines = new Image("image/bomb.png");
    private static final Image IMGAnchor = new Image("image/sand.png");
    private static final Image IMGTreasure = new Image("image/pear.png");
    public FruitSquarePane(){
        allCells = new ArrayList<FruitSquare>();
        setHgap(8);
        setVgap(8);
        setPadding(new Insets(8));
        setPrefWidth(1000);
        setAlignment(Pos.CENTER);
        setBorder(new Border(new BorderStroke(
                Color.LIGHTGRAY,
                BorderStrokeStyle.SOLID,
                CornerRadii.EMPTY,
                BorderWidths.DEFAULT
        )));
        setBackground(new Background(new BackgroundFill(
                Color.WHITE,
                CornerRadii.EMPTY,
                Insets.EMPTY
        )));
        for(int i=0;i<7;i++){
            for(int j=0;j<7;j++){
                FruitSquare square = new FruitSquare(i,j);
                allCells.add(square);
                this.add(square, i, j);
            }
        }
        setCursorImage();
    }

    public FruitSquare getSquare(int x, int y){
        for(FruitSquare f:allCells){
            if(f.getX()==x && f.getY()==y){
                return f;
            }
        }
        return null;
    }

    public void clearAllDraft(){
        for(FruitSquare f:allCells)
            f.clearDraft();
    }

    public ArrayList<FruitSquare> getAllCells() {
        return allCells;
    }
    public void refreshAll(){
        for(FruitSquare f : allCells){
            f.updateImage();
        }
    }
    public void refreshAround(int x,int y){
        for(int i=x-1;i<=x+1;i++){
            for(int j=y-1;j<=y+1;j++){
                if(!(i==x && j==y) && ((0<=i && i<=6)&&(0<=j && j<=6))){
                    allCells.get(i*7+j).updateImage();
                }
            }
        }
    }
    public void setCursorImage(){
        ShovelMode sm = GameLogic.getInstance().getShovelMode();
        switch (sm){
            case MINES:
                setCursor(new ImageCursor(IMGMines));
                break;
            case ANCHOR:
                setCursor(new ImageCursor(IMGAnchor));
                break;
            case TREASURE:
                setCursor(new ImageCursor(IMGTreasure));
                break;
        }
    }
}