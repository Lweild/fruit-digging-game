package gui.controlPane.shop;

import base.Item;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.image.ImageView;
import logic.GameLogic;

public class ItemPane extends VBox {
    public ItemPane(Item item){
        int iconSize = 50;
        this.setPrefWidth(60);
        this.setPrefHeight(100);
        this.setAlignment(Pos.CENTER);

        this.setOnMouseClicked(e->{

            if(item.purchase()){

            }
        });

        ImageView imageView = new ImageView(item.getImg());
        imageView.setFitHeight(iconSize);
        imageView.setFitWidth(iconSize);
        Text text = new Text(item.getName());
        Text price = new Text(String.valueOf(item.getPrice()));
        this.getChildren().addAll(imageView,text,price);
    }
}
