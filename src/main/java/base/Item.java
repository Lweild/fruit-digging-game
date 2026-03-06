package base;

import gui.controlPane.ControlPane;
import javafx.application.Platform;
import javafx.scene.image.Image;
import logic.GameLogic;
import logic.SoundLogic;

/**
 * This is the abstract class for Shop Items in the Fruit Digging Game.
 * It serves as a base for all power-ups and upgrades available for purchase.
 */
public abstract class Item {
    /**
     * Stores the current price of the item.
     */
    private int price;
    /**
     * Stores the name of the item.
     */
    private String name;
    /**
     * Stores the visual image of the item.
     */
    private Image img;

    /**
     * Image for the "+1 Turn" item.
     */
    private static final Image IMGAddTurn = new Image("image/shopIcon/addturn.png");
    /**
     * Image for the "Anchor Upgrade" item.
     */
    private static final Image IMGAnchorPowerUp = new Image("image/shopIcon/Anchor_powerup.png");
    /**
     * Image for the "Pineapple Buff" (1.5x points) item.
     */
    private static final Image IMGBuyPointFive = new Image("image/shopIcon/Buy1.5.png");
    /**
     * Image for the "Beer Protection" item.
     */
    private static final Image IMGBuyBeerProtection = new Image("image/shopIcon/Buy_beer_protection.png");
    /**
     * Image for the "Bomb Protection" item.
     */
    private static final Image IMGBuyBombProtection = new Image("image/shopIcon/Buy_bomb_protection.png");
    /**
     * Image for the "Delete Debuff" (0.5x points) item.
     */
    private static final Image IMGDeleteDebuff = new Image("image/shopIcon/Delete0.5.png");
    /**
     * Image for the "Mines Upgrade" item.
     */
    private static final Image IMGMinesPowerUp = new Image("image/shopIcon/Mines_powerup.png");
    /**
     * Image for the "Recover Destroyed" tile item.
     */
    private static final Image IMGRecoverDestroyedTile = new Image("image/shopIcon/Recover_destroyed_tile.png");
    /**
     * Image for the "Reset Board" item.
     */
    private static final Image IMGResetBoard = new Image("image/shopIcon/Reset_board.png");
    /**
     * Image for the "Reveal Destroyed" tile item.
     */
    private static final Image IMGRevealDestroyedTile = new Image("image/shopIcon/Reveal_destroyed_tile.png");
    /**
     * Image for the "Reveal Tile" item.
     */
    private static final Image IMGRevealTile = new Image("image/shopIcon/Reveal_tile.png");
    /**
     * Image for the "Treasure Upgrade" item.
     */
    private static final Image IMGTreasurePowerUp = new Image("image/shopIcon/Treasure_powerup.png");
    /**
     * Image for the "Upgrade Fruit" item.
     */
    private static final Image IMGUpgradeFruit = new Image("image/shopIcon/Upgrade_fruit.png");

    /**
     * Constructs a new Item with a specified name and price, and automatically sets the correct image.
     * @param name The name of the item.
     * @param price The initial price of the item.
     */
    public Item(String name, int price){
        setName(name);
        setPrice(price);
        setImg(setCorrectImage(this.name));
    }

    /**
     * Returns the correct image according to the name of the item.
     * @param name The name of the item to match with an image.
     * @return The corresponding Image object.
     */
    public Image setCorrectImage(String name){
        if(name.equals("+1 Turn")) return IMGAddTurn;
        else if(name.equals("Anchor Upgrade")) return IMGAnchorPowerUp;
        else if(name.equals("Pineapple Buff")) return IMGBuyPointFive;
        else if(name.equals("Beer Protection")) return IMGBuyBeerProtection;
        else if(name.equals("Bomb Protection")) return IMGBuyBombProtection;
        else if(name.equals("Delete Debuff")) return IMGDeleteDebuff;
        else if(name.equals("Mines Upgrade")) return IMGMinesPowerUp;
        else if(name.equals("Recover Destroyed")) return IMGRecoverDestroyedTile;
        else if(name.equals("Reset Board")) return IMGResetBoard;
        else if(name.equals("Reveal Destroyed")) return IMGRevealDestroyedTile;
        else if(name.equals("Reveal Tile")) return IMGRevealTile;
        else if(name.equals("Treasure Upgrade")) return IMGTreasurePowerUp;
        return IMGUpgradeFruit;
    }

    /**
     * Checks if the item can be bought and used. If successful, deducts coins, 
     * updates the UI, and activates the item's power.
     * @return true if the item was successfully purchased and used, false otherwise.
     */
    public boolean purchase(){
        if(GameLogic.getInstance().checkGameEnd()) return false;
        int curCoins = GameLogic.getInstance().getCoins();
        if(curCoins >= price && canUse()){
            GameLogic.getInstance().setCoins(GameLogic.getInstance().getCoins() - price);
            ControlPane.getInstance().updateCoins();
            ControlPane.getInstance().updatePowerUpPane();
            usePower();
            return true;
        }
        else{


        }
        return false;
    }

    /**
     * Activates the item’s ability according to its type.
     */
    public abstract void usePower();

    /**
     * Checks whether the player is currently eligible to buy this power-up.
     * @return true if eligible, false otherwise.
     */
    public abstract boolean canUse();

    /**
     * Gets the name of the item.
     * @return The item's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the item. If the name is blank, it defaults to a placeholder.
     * @param name The new name for the item.
     */
    public void setName(String name) {
        if(name.isBlank()) name = "GO GET A NAME";
        this.name = name;
    }

    /**
     * Gets the price of the item.
     * @return The current price.
     */
    public int getPrice() {
        return price;
    }

    /**
     * Sets the price of the item, ensuring it is not negative.
     * @param price The new price.
     */
    public void setPrice(int price) {
        this.price = Math.max(0,price);
    }

    /**
     * Gets the image of the item.
     * @return The item's image.
     */
    public Image getImg() {
        return img;
    }

    /**
     * Sets the image for the item.
     * @param img The new image.
     */
    public void setImg(Image img) {
        this.img = img;
    }
}