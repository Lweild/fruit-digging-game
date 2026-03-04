package gui.controlPane.shop;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

public class ShopBackgroundHandler extends StackPane {
    private static ShopBackgroundHandler instance;
    private Image img = new Image("image/Gameplay_bg1.png");

    public ShopBackgroundHandler(){
        ImageView iv = new ImageView(img);
        iv.setFitWidth(370);
        iv.setFitHeight(800);

        ShopPane shopPane = new ShopPane();

        this.getChildren().add(iv);
        this.getChildren().add(shopPane);
    }

    public static ShopBackgroundHandler getInstance(){
        if(instance == null) instance = new ShopBackgroundHandler();
        return instance;
    }
}
