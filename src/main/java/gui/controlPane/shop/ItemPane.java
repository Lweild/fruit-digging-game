package gui.controlPane.shop;

import base.Inflationable;
import base.Item;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.image.ImageView;

public class ItemPane extends StackPane {
    private Thread animThread;
    private volatile boolean hovering = false;
    private VBox content;
    private Text price;
    private Text name;

    public ItemPane(Item item){
        int iconSize = 50;
        content = new VBox();
        content.setPrefWidth(50);
        content.setPrefHeight(60);
        content.setMaxSize(50,60);
        content.setAlignment(Pos.CENTER);

        content.setOnMouseClicked(e->{
            if(item.purchase()){
                //System.out.println("successfully purchase");
                if(item instanceof Inflationable){
                    updateItemPrice(((Inflationable) item).addPrice());
                }
            }else{
                //System.out.println("f u poor");
            }
        });
        content.setOnMouseEntered(e -> {
            animateScale(content.getScaleX(), 1.12, 300);

            Platform.runLater(() -> {
                name.setOpacity(1);
                name.setTranslateY(-50);
            });
        });
        content.setOnMouseExited(e -> {
            animateScale(content.getScaleX(), 1.0, 150);

            Platform.runLater(() -> {
                name.setOpacity(0);
                name.setTranslateY(-25);
            });
        });
        content.setOnMousePressed(e->{
            content.setScaleX(0.8);
            content.setScaleY(0.8);
        });
        content.setOnMouseReleased(e->{
            content.setScaleX(1);
            content.setScaleY(1);
        });


        ImageView imageView = new ImageView(item.getImg());
        imageView.setFitHeight(iconSize);
        imageView.setFitWidth(iconSize);
        name = new Text(item.getName());
        name.setFont(Font.font(15));
        name.setOpacity(0);
        name.setTranslateY(-25);
        price = new Text(String.valueOf(item.getPrice()));
        content.getChildren().addAll(imageView,price); // name
        this.getChildren().addAll(content,name);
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
                    content.setScaleX(scale);
                    content.setScaleY(scale);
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
