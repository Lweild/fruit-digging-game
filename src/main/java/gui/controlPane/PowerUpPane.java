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
    private static final Image IMGPowerUpPomelo = new Image("image/powerUp/powerup_pomelo.png");
    private static final Image IMGPowerUpPeach = new Image("image/powerUp/powerup_peach.png");
    private static final Image IMGDebuffHalf = new Image("image/powerUp/debuff0.5.png");
    private static final Image IMGPowerUpOnePointFive = new Image("image/powerUp/powerup_1.5.png");
    private static final Image IMGBombProtection = new Image("image/powerUp/powerup_1.5.png");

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
        double imgSize = 50;
        int pomeloCount = 0;
        powerBox.getChildren().clear();

        for(String power : GameLogic.getInstance().getPowerUpList()){
            Image img = null;
            if(power.equals("t2")){
                pomeloCount++;
                continue;
            }else if(power.equals("t6")){
                img = IMGPowerUpPeach;
            }else if(power.equals("bombProtection")){
                img = IMGBombProtection;
            }else if(power.equals("half")){
                img = IMGDebuffHalf;
            }else if(power.equals("pointFive")){
                img = IMGPowerUpOnePointFive;
            }
            ImageView pic = new ImageView(img);
            pic.setFitWidth(imgSize);
            pic.setFitHeight(imgSize);
            powerBox.getChildren().add(pic);
        }
        if(pomeloCount>0) {
            pomeloHandler(pomeloCount,imgSize);
        }
    }

    private void pomeloHandler(int pomeloCount,double imgSize){
        StackPane pomeloShow = new StackPane();
        pomeloShow.setAlignment(Pos.CENTER);
        pomeloShow.setPrefSize(imgSize, imgSize);

        ImageView pomelo = new ImageView(IMGPowerUpPomelo);
        pomelo.setFitWidth(imgSize);
        pomelo.setFitHeight(imgSize);

        Text text = new Text(String.valueOf(pomeloCount));
        text.setFont(Font.font("Arial", FontWeight.BOLD, imgSize / 2));
        text.setFill(Color.PURPLE);
        pomeloShow.setAlignment(Pos.BOTTOM_RIGHT);
//        text.setTranslateX(3);
        text.setTranslateY(5);

        pomeloShow.getChildren().addAll(pomelo, text);

        powerBox.getChildren().addFirst(pomeloShow);
    }
}
