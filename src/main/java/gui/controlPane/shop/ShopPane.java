package gui.controlPane.shop;

import base.Item;
import gui.controlPane.shop.itemInShop.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.control.Label;
import logic.GameLogic;

import java.util.ArrayList;

/**
 * The ShopPane class represents the side panel UI where players can purchase upgrades and items.
 * <p>
 * It follows the Singleton pattern to ensure only one shop exists and can be updated globally.
 * It manages a list of {@link Item} objects and displays them within an {@link ItemPane} grid.
 * </p>
 */
public class ShopPane extends VBox {
    /** The single instance of ShopPane. */
    private static ShopPane instance;
    /** List containing all items available for purchase in the shop. */
    private ArrayList<Item> allItemList;
    /** Grid layout for displaying item icons. */
    private TilePane shopLayout;
    /** UI Label that displays the player's current coin balance. */
    private Label coinLabel;

    /**
     * Constructs a new ShopPane and initializes the game state.
     */
    public ShopPane(){
        newGame();
    }

    /**
     * Resets the shop for a new game session.
     * <p>
     * This method clears existing UI elements, sets up the layout dimensions,
     * re-initializes the item list, and populates the {@link TilePane} with new {@link ItemPane} instances.
     * </p>
     */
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

        // Adjust margin to align with the background UI graphics
        VBox.setMargin(shopLayout, new Insets(175, 0, 0, 10));

        for(Item item : allItemList){
            shopLayout.getChildren().add(new ItemPane(item));
        }
        this.getChildren().add(shopLayout);
        updateCoins(GameLogic.getInstance().getCoins());
    }

    /**
     * Instantiates all available shop items and adds them to the internal list.
     * <p>
     * Includes utility items (Refills, Reveals), protections (Beer/Bomb),
     * and shovel upgrades (Mines, Anchor, Treasure).
     * </p>
     */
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

    /**
     * Retrieves the Singleton instance of ShopPane.
     * @return The active ShopPane instance.
     */
    public static ShopPane getInstance(){
        if(instance == null) instance = new ShopPane();
        return instance;
    }

    /**
     * Configures the layout and styling for the currency (coin) display.
     */
    private void setupCoinDisplay() {
        HBox coinBox = new HBox(10);
        coinBox.setAlignment(Pos.CENTER);
        // Position it to align with the "Coin:" graphic in the background image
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

    /**
     * Updates the coin label text to reflect the player's current balance.
     * @param amount The current number of coins to display.
     */
    public void updateCoins(int amount) {
        if (coinLabel != null) {
            coinLabel.setText(String.valueOf(amount));
        }
    }
}