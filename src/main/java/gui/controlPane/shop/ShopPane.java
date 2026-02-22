package gui.controlPane.shop;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;


public class ShopPane extends GridPane {
    public ShopPane(){
        this.setAlignment(Pos.CENTER);
        Label shopTitle = new Label("SHOP");
        shopTitle.setStyle("""
            -fx-font-size: 36px;
            -fx-font-weight: bold;
            -fx-text-fill: #3a2e1f;
        """);
        this.getChildren().addAll(shopTitle);
    }
}
