package gui.controlPane.shop;

import base.Item;
import gui.controlPane.shop.itemInShop.ResetBoard;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;


public class ShopPane extends VBox {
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

        TilePane shopLayout = new TilePane();
        shopLayout.setVgap(5);
        shopLayout.setHgap(5);
        for(Item item : allItemList){
            shopLayout.getChildren().add(new ItemPane(item));
        }

        this.getChildren().add(shopLayout);
    }

    public void initializeAllItemList(){
        allItemList = new ArrayList<>();
        for(int i = 0;i < 10;i++){
            ResetBoard resetBoard = new ResetBoard();
            this.allItemList.add(resetBoard);
        }

    }
}
