package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.util.ArrayList;

public class FruitSquarePane extends GridPane {
    private ArrayList<FruitSquare> allCells;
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
        for(FruitSquare f:allCells){
            f.updateImage();
        }
    }

}
