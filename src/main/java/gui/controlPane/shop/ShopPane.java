package gui.controlPane.shop;

import base.Item;
import gui.controlPane.shop.itemInShop.*;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;

import java.util.ArrayList;


public class ShopPane extends VBox {
    private static ShopPane instance;
    private ArrayList<Item> allItemList;
    private TilePane shopLayout;

    public ShopPane(){
        newGame();
    }

    public void newGame(){
        this.getChildren().clear();
        this.setAlignment(Pos.CENTER);
        this.setPrefWidth(300);

        // Set background image from left_bg.png
        try {
            var imageStream = getClass().getResourceAsStream("/image/left_bg.png");
            if (imageStream != null) {
                Image bgImage = new Image(imageStream);
                BackgroundSize bgSize = new BackgroundSize(100, 100, true, true, true, false);
                BackgroundImage bg = new BackgroundImage(bgImage,
                        BackgroundRepeat.NO_REPEAT,
                        BackgroundRepeat.NO_REPEAT,
                        BackgroundPosition.CENTER,
                        bgSize);
                this.setBackground(new Background(bg));
            } else {
                System.err.println("Warning: Could not find left_bg.png resource");
            }
        } catch (Exception e) {
            System.err.println("Error: Could not load left_bg.png for ShopPane: " + e.getMessage());
        }

        Label shopTitle = new Label("SHOP");
        shopTitle.setStyle("""
            -fx-font-size: 36px;
            -fx-font-weight: bold;
            -fx-text-fill: #3a2e1f;
        """);
        this.getChildren().add(shopTitle);
        this.setSpacing(30);
        initializeAllItemList();

        shopLayout = new TilePane();
        shopLayout.setVgap(40);
        shopLayout.setHgap(40);
        shopLayout.setPrefTileWidth(50);
        shopLayout.setPrefTileHeight(60);
        shopLayout.setAlignment(Pos.CENTER);
        for(Item item : allItemList){
            shopLayout.getChildren().add(new ItemPane(item));
        }
        this.getChildren().add(shopLayout);
    }

    public void initializeAllItemList(){
        allItemList = new ArrayList<>();

        AddingOneTurn addingOneTurn = new AddingOneTurn();
        AnchorShovelUpgrade anchorShovelUpgrade = new AnchorShovelUpgrade();
        BuyBeerProtection buyBeerProtection = new BuyBeerProtection();
        BuyBombProtection buyBombProtection = new BuyBombProtection();
        BuyPointFiveBuff buyPointFiveBuff = new BuyPointFiveBuff();
        DeleteTheDebuff deleteTheDebuff = new DeleteTheDebuff();
        MinesShovelUpgrade minesShovelUpgrade = new MinesShovelUpgrade();
        RecoverDestroyedTile recoverDestroyedTile = new RecoverDestroyedTile();
        ResetBoard resetBoard = new ResetBoard();
        RevealATile revealATile = new RevealATile();
        RevealDestroyedTile revealDestroyedTile = new RevealDestroyedTile();
        TreasureShovelUpgrade treasureShovelUpgrade = new TreasureShovelUpgrade();
        UpgradeTheFruitByOneTier upgradeTheFruitByOneTier = new UpgradeTheFruitByOneTier();


        allItemList.add(resetBoard);
        allItemList.add(addingOneTurn);
        allItemList.add(buyBeerProtection);
        allItemList.add(buyBombProtection);
        allItemList.add(buyPointFiveBuff);
        allItemList.add(deleteTheDebuff);
        allItemList.add(revealATile);
        allItemList.add(revealDestroyedTile);
        allItemList.add(recoverDestroyedTile);
        allItemList.add(upgradeTheFruitByOneTier);
        allItemList.add(minesShovelUpgrade);
        allItemList.add(anchorShovelUpgrade);
        allItemList.add(treasureShovelUpgrade);

    }

    public static ShopPane getInstance(){
        if(instance == null) instance = new ShopPane();
        return instance;
    }
}
