package gui.controlPane.shop;

import base.Item;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.image.ImageView;

public class ItemPane extends VBox {
    public ItemPane(Item item){
        int iconSize = 50;
        this.setPrefWidth(60);
        this.setPrefHeight(100);

        ImageView imageView = new ImageView(item.getImg());
        imageView.setFitHeight(iconSize);
        imageView.setFitWidth(iconSize);
        Text text = new Text(item.getName());
        Text price = new Text(String.valueOf(item.getPrice()));
        this.getChildren().addAll(imageView,text,price);
    }
}
