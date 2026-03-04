package gui.controlPane.shop;

import javafx.scene.layout.*;

public class ShopBackgroundHandler extends StackPane {
    private static ShopBackgroundHandler instance;

    public ShopBackgroundHandler() {
        // ===== โปร่งใส — ให้ background ของ root HBox โชว์แทน =====
        this.setBackground(Background.EMPTY);
        // ===========================================================

        ShopPane shopPane = ShopPane.getInstance();
        this.getChildren().add(shopPane);
    }

    public static ShopBackgroundHandler getInstance() {
        if (instance == null) instance = new ShopBackgroundHandler();
        return instance;
    }
}