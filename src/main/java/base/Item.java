package base;

import gui.controlPane.ControlPane;
import javafx.application.Platform;
import javafx.scene.image.Image;
import logic.GameLogic;
import logic.SoundLogic;

public abstract class Item {
    private int price;
    private String name;
    private Image img;

    private static final Image IMGAddTurn = new Image("image/shopIcon/addturn.png");
    private static final Image IMGAnchorPowerUp = new Image("image/shopIcon/Anchor_powerup.png");
    private static final Image IMGBuyPointFive = new Image("image/shopIcon/Buy1.5.png");
    private static final Image IMGBuyBeerProtection = new Image("image/shopIcon/Buy_beer_protection.png");
    private static final Image IMGBuyBombProtection = new Image("image/shopIcon/Buy_bomb_protection.png");
    private static final Image IMGDeleteDebuff = new Image("image/shopIcon/Delete0.5.png");
    private static final Image IMGMinesPowerUp = new Image("image/shopIcon/Mines_powerup.png");
    private static final Image IMGRecoverDestroyedTile = new Image("image/shopIcon/Recover_destroyed_tile.png");
    private static final Image IMGResetBoard = new Image("image/shopIcon/Reset_board.png");
    private static final Image IMGRevealDestroyedTile = new Image("image/shopIcon/Reveal_destroyed_tile.png");
    private static final Image IMGRevealTile = new Image("image/shopIcon/Reveal_tile.png");
    private static final Image IMGTreasurePowerUp = new Image("image/shopIcon/Treasure_powerup.png");
    private static final Image IMGUpgradeFruit = new Image("image/shopIcon/Upgrade_fruit.png");

    public Item(String name, int price){
        setName(name);
        setPrice(price);
        setImg(setCorrectImage(this.name));
    }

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

    public boolean purchase(){
        if(GameLogic.getInstance().checkGameEnd() || !canUse()) return false;

        int curCoins = GameLogic.getInstance().getCoins();
        if(curCoins >= price){
            GameLogic.getInstance().setCoins(GameLogic.getInstance().getCoins() - price);
            ControlPane.getInstance().updateCoins();
//            ControlPane.getInstance().updateScore();
//            ControlPane.getInstance().updateLastPoints(-1*price);
            ControlPane.getInstance().updatePowerUpPane();
            SoundLogic.getInstance().playSFX("NoteBlockPling.wav");

            usePower();
            return true;
        }
        else{
            SoundLogic.getInstance().playSFX("EnderTele.wav");

        }
        return false;
    }

    public abstract void usePower();
    public abstract boolean canUse();

    public String getName() {
        return name;
    }
    public void setName(String name) {
        if(name.isBlank()) name = "GO GET A NAME";
        this.name = name;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = Math.max(0,price);
    }
    public Image getImg() {
        return img;
    }
    public void setImg(Image img) {
        this.img = img;
    }
}
