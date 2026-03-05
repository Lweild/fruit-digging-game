package gui.controlPane.shop;

import base.Item;
import gui.controlPane.shop.itemInShop.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.control.Label;
import logic.GameLogic;

import java.util.ArrayList;

public class ShopPane extends VBox {
    private static ShopPane instance;
    private ArrayList<Item> allItemList;
    private TilePane shopLayout;
    private Label coinLabel;

    public ShopPane(){
        newGame();
    }

    public void newGame(){
        this.getChildren().clear();

        this.setAlignment(Pos.TOP_CENTER);
        this.setMinWidth(300);
        this.setPrefWidth(300);
        this.setMaxWidth(300);
        this.setPadding(new Insets(20, 0, 0, 0));

        setupCoinDisplay();
        initializeAllItemList();

        shopLayout = new TilePane();
        shopLayout.setVgap(15);
        shopLayout.setHgap(30);
        shopLayout.setPrefTileWidth(50);
        shopLayout.setPrefTileHeight(60);
        shopLayout.setPrefWidth(250);
        shopLayout.setMaxWidth(250);
        shopLayout.setAlignment(Pos.CENTER);

        VBox.setMargin(shopLayout, new Insets(175,0,0,10));

        for(Item item : allItemList){
            shopLayout.getChildren().add(new ItemPane(item));
        }
        this.getChildren().add(shopLayout);
        updateCoins(GameLogic.getInstance().getCoins());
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

    private void setupCoinDisplay() {
        HBox coinBox = new HBox(10);
        coinBox.setAlignment(Pos.CENTER);
        // Position it to match your "Coin:" background image area
        coinBox.setPadding(new Insets(25, 20, 0, 40));

        Label labelName = new Label();

        labelName.setFont(Font.font("Tahoma", 22));
        labelName.setTextFill(Color.BLACK);

        coinLabel = new Label("0");
        coinLabel.setFont(Font.font("Tahoma", 22));
        coinLabel.setTextFill(Color.BLACK);

        coinBox.getChildren().addAll(labelName, coinLabel);
        this.getChildren().add(coinBox);
    }
    public void updateCoins(int amount) {
        if (coinLabel != null) {
            coinLabel.setText(String.valueOf(amount));
        }
    }
}
