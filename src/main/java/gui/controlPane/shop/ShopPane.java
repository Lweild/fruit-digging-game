package gui.controlPane.shop;

import base.Item;
import gui.controlPane.shop.itemInShop.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.control.Label;
import logic.DifficultyMode;
import logic.GameLogic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * The ShopPane class represents the side panel UI where players can purchase upgrades and items.
 * <p>
 * It follows the Singleton pattern to ensure only one shop exists and can be updated globally.
 * It manages a list of {@link Item} objects and displays them as readable {@link ItemPane} cards.
 * </p>
 */
public class ShopPane extends VBox {
    /** The single instance of ShopPane. */
    private static ShopPane instance;
    /** List containing all items available for purchase in the shop. */
    private ArrayList<Item> allItemList;
    /** Item cards indexed by name for targeted UI updates and verification. */
    private Map<String, ItemPane> itemCards;
    /** Compact two-column layout for shop tiles. */
    private TilePane shopLayout;
    /** Scrolls item cards while the shop balance remains visible. */
    private ScrollPane itemScroll;
    /** UI Label that displays the player's current coin balance. */
    private Label coinLabel;
    /** Shows saved progress toward the next Hard-mode coin. */
    private Label coinProgressLabel;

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
     * re-initializes the item list, and populates a compact grid with new {@link ItemPane} instances.
     * </p>
     */
    public void newGame(){
        this.getChildren().clear();

        this.setAlignment(Pos.TOP_CENTER);
        this.setMinWidth(0);
        this.setPrefWidth(250);
        this.setPadding(new Insets(12));
        this.setSpacing(12);
        this.setId("shop-panel");
        if (!getStyleClass().contains("panel")) getStyleClass().add("panel");
        setupCoinDisplay();
        initializeAllItemList();
        shopLayout = new TilePane(6, 6);
        shopLayout.setId("shop-items-grid");
        shopLayout.setPrefColumns(2);
        shopLayout.setPrefTileWidth(100);
        shopLayout.setPrefTileHeight(88);
        shopLayout.setAlignment(Pos.TOP_CENTER);
        shopLayout.setTileAlignment(Pos.CENTER);
        itemCards = new HashMap<>();

        for(Item item : allItemList){
            ItemPane card = new ItemPane(item);
            itemCards.put(item.getName(), card);
            shopLayout.getChildren().add(card);
        }
        itemScroll = new ScrollPane(shopLayout);
        itemScroll.setId("shop-items-scroll");
        itemScroll.setFitToWidth(true);
        itemScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        itemScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        VBox.setVgrow(itemScroll, Priority.ALWAYS);
        this.getChildren().add(itemScroll);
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
        Label heading = new Label("Supply shop");
        heading.getStyleClass().add("section-heading");
        coinLabel = new Label();
        coinLabel.setId("coin-value");
        coinLabel.getStyleClass().add("coin-balance");
        coinProgressLabel = new Label();
        coinProgressLabel.setId("coin-progress");
        coinProgressLabel.getStyleClass().add("shop-help");
        boolean hardMode = GameLogic.getInstance().getDifficultyMode() == DifficultyMode.HARD;
        coinProgressLabel.setVisible(hardMode);
        coinProgressLabel.setManaged(hardMode);
        String pricing = switch (GameLogic.getInstance().getDifficultyMode()) {
            case NORMAL -> "Normal: some prices rise.";
            case EASY -> "Easy: fixed prices.";
            case HARD -> "Hard: 125 points per coin; some prices rise.";
        };
        Label help = new Label(pricing + " Hover for details.");
        help.setWrapText(true);
        help.setMinHeight(Region.USE_PREF_SIZE);
        help.getStyleClass().add("shop-help");
        VBox header = new VBox(6, heading, coinLabel, coinProgressLabel, help);
        header.setId("shop-header");
        header.getStyleClass().add("shop-header");
        this.getChildren().add(header);
    }

    /**
     * Updates the coin label text to reflect the player's current balance.
     * @param amount The current number of coins to display.
     */
    public void updateCoins(int amount) {
        if (coinLabel != null) {
            coinLabel.setText("Coins: " + amount);
        }
        if (coinProgressLabel != null && GameLogic.getInstance().getDifficultyMode() == DifficultyMode.HARD) {
            GameLogic game = GameLogic.getInstance();
            coinProgressLabel.setText(game.getCoinPointsTowardNext() + "/"
                    + game.getDifficultyMode().getPointsPerCoin() + " points toward next coin");
        }
    }

    /** Returns an item card by its display name. */
    public ItemPane getItemCard(String name) {
        return itemCards.get(name);
    }
}
