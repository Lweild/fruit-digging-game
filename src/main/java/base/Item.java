package base;

import javafx.scene.image.Image;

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
