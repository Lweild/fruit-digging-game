package gui.controlPane.shop;

import base.Item;
import gui.controlPane.shop.itemInShop.ResetBoard;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;


public class ShopPane extends GridPane {
    private ArrayList<Item> allItemList;
    public ShopPane(){
        this.setAlignment(Pos.CENTER);
        Label shopTitle = new Label("SHOP");
        shopTitle.setStyle("""
            -fx-font-size: 36px;
            -fx-font-weight: bold;
            -fx-text-fill: #3a2e1f;
        """);
        this.getChildren().add(shopTitle);

        initializeAllItemList();
        for(Item item : allItemList){
            this.getChildren().add(new ItemPane(item));
        }
    }

    public void initializeAllItemList(){
        allItemList = new ArrayList<>();
        ResetBoard resetBoard = new ResetBoard();
        this.allItemList.add(resetBoard);
    }
}
