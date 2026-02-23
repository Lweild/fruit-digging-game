package base;

import gui.controlPane.ControlPane;
import javafx.scene.image.Image;
import logic.GameLogic;

public abstract class Item {
    private int price;
    private String name;
    private Image img;

    private static final Image IMGCross = new Image("image/cross.png");

    public Item(String name, int price){
        setName(name);
        setPrice(price);
        setImg(setCorrectImage(this.name));
    }

    public Image setCorrectImage(String name){
        return IMGCross;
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
            usePower();
            return true;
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
