package gui.controlPane.shop;

import base.Inflationable;
import base.Item;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.image.ImageView;

public class ItemPane extends VBox {
    private Thread animThread;
    private volatile boolean hovering = false;
    private Text price;
    private Text name;

    public ItemPane(Item item){
        int iconSize = 50;
        this.setPrefWidth(50);
        this.setPrefHeight(60);
        this.setMaxSize(50,60);
        this.setAlignment(Pos.CENTER);

        this.setOnMouseClicked(e->{
            if(item.purchase()){
                System.out.println("successfully purchase");
                if(item instanceof Inflationable){
                    updateItemPrice(((Inflationable) item).addPrice());
                }
            }else{
                System.out.println("f u poor");
            }
        });
        this.setOnMouseEntered(e -> {
            animateScale(this.getScaleX(), 1.12, 300);
        });
        this.setOnMouseExited(e -> {
            animateScale(this.getScaleX(), 1.0, 150);
        });
        this.setOnMousePressed(e->{
            this.setScaleX(0.8);
            this.setScaleY(0.8);
        });
        this.setOnMouseReleased(e->{
            this.setScaleX(1);
            this.setScaleY(1);
        });


        ImageView imageView = new ImageView(item.getImg());
        imageView.setFitHeight(iconSize);
        imageView.setFitWidth(iconSize);
        name = new Text(item.getName());
        name.setFont(Font.font(7));
        price = new Text(String.valueOf(item.getPrice()));
        this.getChildren().addAll(imageView,price); // name
    }
    public void updateItemPrice(int price){
        this.price.setText(String.valueOf(price));
    }
    private void animateScale(double start, double end, int durationMillis) {
        if (animThread != null && animThread.isAlive()) {
            hovering = false;
            try { animThread.join(); } catch (InterruptedException ignored) {}
        }
        hovering = true;

        animThread = new Thread(() -> {

            int frames = 60;
            long sleep = durationMillis / frames;

            for (int i = 0; i <= frames && hovering; i++) {

                double t = (double) i / frames;

                double eased = 1 - Math.pow(1 - t, 3);

                double scale = start + (end - start) * eased;

                Platform.runLater(() -> {
                    this.setScaleX(scale);
                    this.setScaleY(scale);
                });

                try {
                    Thread.sleep(sleep);
                } catch (InterruptedException e) {
                    return;
                }
            }
        });

        animThread.setDaemon(true);
        animThread.start();
    }
}
