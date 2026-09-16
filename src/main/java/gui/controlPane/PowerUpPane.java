package gui.controlPane;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import logic.GameLogic;

/**
 * PowerUpPane is a UI component responsible for displaying
 * the current power-ups owned by the player in the game.
 *
 * <p>This pane retrieves the player's power-up list from
 * {@link GameLogic} and displays each power-up as an image
 * inside a {@link TilePane}. If multiple Pomelo power-ups
 * are collected, they will be grouped and displayed with
 * a count indicator.</p>
 *
 * <p>The pane also wraps power-up icons inside {@code AnimPane}
 * to allow animation effects.</p>
 */
public class PowerUpPane extends VBox {

    /** Container that holds power-up icons in a grid layout */
    private TilePane powerBox;

    /** Image resource for Pomelo power-up */
    private static final Image IMGPowerUpPomelo = new Image("image/powerUp/powerup_pomelo.png");

    /** Image resource for Peach power-up */
    private static final Image IMGPowerUpPeach = new Image("image/powerUp/powerup_peach.png");

    /** Image resource for Half score debuff */
    private static final Image IMGDebuffHalf = new Image("image/powerUp/debuff0.5.png");

    /** Image resource for 1.5x score power-up */
    private static final Image IMGPowerUpOnePointFive = new Image("image/powerUp/powerup_1.5.png");

    /** Image resource for Bomb protection power-up */
    private static final Image IMGBombProtection = new Image("image/powerUp/bombprotection.png");

    /** Image resource for Beer protection power-up */
    private static final Image IMGBeerProtection = new Image("image/powerUp/beerprotect.png");

    /**
     * Constructs a PowerUpPane and initializes the layout
     * for displaying power-up icons.
     *
     * <p>The pane uses a {@link TilePane} to arrange
     * power-up icons in 3 columns with spacing between them.</p>
     */
    public PowerUpPane(){
        setAlignment(Pos.CENTER);
        setPrefWidth(130);

        setMinWidth(0);
        powerBox = new TilePane();
        powerBox.setPrefColumns(3);
        powerBox.setHgap(10);
        powerBox.setVgap(10);
        powerBox.setPrefHeight(Region.USE_COMPUTED_SIZE);
        powerBox.setAlignment(Pos.TOP_CENTER);

        getChildren().add(powerBox);
    }

    /**
     * Updates the power-up display panel.
     *
     * <p>This method retrieves the list of power-ups from
     * {@link GameLogic#getInstance()} and renders each
     * corresponding image icon.</p>
     *
     * <p>If the player has multiple Pomelo power-ups ("t2"),
     * they are grouped together and displayed with a
     * numeric counter.</p>
     */
    public void updatePowerPane(){
        double imgSize = 60;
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
            }else if(power.equals("beerProtection")){
                img = IMGBeerProtection;
            }

            ImageView pic = new ImageView(img);

            pic.setFitWidth(imgSize);
            pic.setFitHeight(imgSize);

            AnimPane anim = new AnimPane();
            anim.getChildren().add(pic);
            powerBox.getChildren().add(anim);
        }
        if (powerBox.getChildren().isEmpty() && pomeloCount == 0) {
            powerBox.getChildren().add(new javafx.scene.control.Label("No active effects"));
        }
        if(pomeloCount>0) {

            pomeloHandler(pomeloCount,imgSize);
        }
    }

    /**
     * Handles the display of Pomelo power-ups when more than one is collected.
     *
     * <p>This method groups Pomelo power-ups into a single icon
     * and overlays a number indicating how many Pomelos the
     * player currently has.</p>
     *
     * @param pomeloCount number of Pomelo power-ups collected
     * @param imgSize size used for displaying the Pomelo icon
     */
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
        AnimPane anim = new AnimPane();
        anim.getChildren().add(pomeloShow);
        powerBox.getChildren().add(anim);
    }
}