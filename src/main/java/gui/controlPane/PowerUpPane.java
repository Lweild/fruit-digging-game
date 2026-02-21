package gui.controlPane;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import logic.GameLogic;

public class PowerUpPane extends VBox {
    private TilePane powerBox;
    private static final Image IMGPomelo = new Image("image/object/fruit/pomelo.png");
    private static final Image IMGPeach = new Image("image/object/fruit/peach.png");

    public PowerUpPane(){
        setAlignment(Pos.CENTER);
        setPrefWidth(70);
        setBackground(new Background(new BackgroundFill(Color.LIGHTYELLOW, CornerRadii.EMPTY, Insets.EMPTY)));
        Text header = new Text("Your Modification");
        header.setFont(Font.font(30));

        powerBox = new TilePane();
        powerBox.setPrefColumns(3);
        powerBox.setHgap(5);
        powerBox.setVgap(5);
        powerBox.setAlignment(Pos.CENTER);

        getChildren().addAll(header,powerBox);
    }

    public void updatePowerPane(){
        double imgSize = 30;
        int pomeloCount = 0;
        powerBox.getChildren().clear();
        for(String power : GameLogic.getInstance().getPowerUpList()){
            if(power.equals("t2")){
                pomeloCount++;
                continue;
            }else if(power.equals("t6")){
                ImageView peach = new ImageView(IMGPeach);
                peach.setFitWidth(imgSize);
                peach.setFitHeight(imgSize);
                powerBox.getChildren().add(peach);
                continue;
            }
            Text text = new Text(power);
            //System.out.println("adding " + power);
            powerBox.getChildren().add(text);
        }
        if(pomeloCount>0) {
            pomeloHandler(pomeloCount,imgSize);
        }
    }

    private void pomeloHandler(int pomeloCount,double imgSize){
        StackPane pomeloShow = new StackPane();
        pomeloShow.setAlignment(Pos.CENTER);
        pomeloShow.setPrefSize(imgSize, imgSize);

        ImageView pomelo = new ImageView(IMGPomelo);
        pomelo.setFitWidth(imgSize);
        pomelo.setFitHeight(imgSize);

        Text text = new Text(String.valueOf(pomeloCount));
        text.setFont(Font.font("Arial", FontWeight.BOLD, imgSize / 2));
        text.setFill(Color.PURPLE);
//        text.setTranslateX(-2.5);
//        text.setTranslateY(1.5);

        pomeloShow.getChildren().addAll(pomelo, text);

        powerBox.getChildren().add(pomeloShow);
    }
}
