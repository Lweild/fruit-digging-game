package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import logic.GameLogic;

import javax.swing.text.TabExpander;
import java.util.ArrayList;

public class PowerUpPane extends VBox {
    private TilePane powerBox;

    public PowerUpPane(){
        setAlignment(Pos.CENTER);
        setPrefWidth(70);
        setBackground(new Background(new BackgroundFill(Color.LIGHTYELLOW, CornerRadii.EMPTY, Insets.EMPTY)));
        Text header = new Text("Your Modification");
        header.setFont(Font.font(30));

        powerBox = new TilePane();
        powerBox.setPrefColumns(3);
        powerBox.setHgap(5);
        powerBox.setVgap(10);
        powerBox.setAlignment(Pos.CENTER);

        getChildren().addAll(header,powerBox);
    }

//    public void refresh(){
//        powerBox.getChildren().clear();
//    }

    public void updatePowerPane(){
        powerBox.getChildren().clear();
        for(String power : GameLogic.getInstance().getPowerUpList()){
            Text text = new Text(power);
            System.out.println("adding " + power);
            powerBox.getChildren().add(text);
        }
    }
}
