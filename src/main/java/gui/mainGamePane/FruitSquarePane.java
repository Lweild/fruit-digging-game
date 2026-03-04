package gui.mainGamePane;

import gui.controlPane.ControlPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.ImageCursor;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import logic.GameLogic;
import logic.ShovelMode;

import java.util.ArrayList;

public class FruitSquarePane extends GridPane {
    private ArrayList<FruitSquare> allCells;

    private static FruitSquarePane instance;
    private static final Image IMGMines =
            new Image("image/pickax/Pickax1.png", 32, 32, true, true);

    private static final Image IMGAnchor =
            new Image("image/pickax/Pickax2.png", 32, 32, true, true);

    private static final Image IMGTreasure =
            new Image("image/pickax/Pickax3.png", 32, 32, true, true);
    public FruitSquarePane(){
        allCells = new ArrayList<FruitSquare>();
        setHgap(8);
        setVgap(8);
        setPadding(new Insets(8,8,8,8));
        setPrefWidth(800);
        setAlignment(Pos.CENTER);
        setBorder(new Border(new BorderStroke(
                Color.LIGHTGRAY,
                BorderStrokeStyle.SOLID,
                CornerRadii.EMPTY,
                BorderWidths.DEFAULT
        )));

        //Set Background
        Image bgImage = new Image("image/Gameplay_bg2.png");
        BackgroundImage backgroundImage = new BackgroundImage(
                bgImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1.0, 1.0, true, true, false, false)
        );
        setBackground(new Background(backgroundImage));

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
        int arrayX[] = {-1,0,-1,1,-1,1,0,1};
        int arrayY[] = {-1,-1,0,-1,1,0,1,1};

        for(int idx = 0; idx < 8; idx++){
            int i = x + arrayX[idx];
            int j = y + arrayY[idx];
            if(!(i==x && j==y) && ((0<=i && i<=6)&&(0<=j && j<=6))){
                int index = i*7+j;
                allCells.get(index).updateImage();
            }
        }
    }

    public void setCursorImage(){
        ShovelMode sm = GameLogic.getInstance().getShovelMode();
        Image img = null;
        switch (sm){
            case MINES:
                img = IMGMines;
                break;
            case ANCHOR:
                img = IMGAnchor;
                break;
            case TREASURE:
                img = IMGTreasure;
                break;
        }
        setCursor(new ImageCursor(img));
    }

    public static FruitSquarePane getInstance(){
        if(instance == null) instance = new FruitSquarePane();
        return instance;
    }
}