package gui.controlPane.shop;

import base.Inflationable;
import base.Item;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.image.ImageView;
import javafx.scene.text.TextAlignment;

import javafx.animation.Interpolator;
import javafx.animation.PauseTransition;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;

import logic.GameLogic;
import logic.SoundLogic;

public class ItemPane extends StackPane {
    private Thread animThread;
    private volatile boolean hovering = false;
    private VBox content;
    private Text price;
    private Text name;
    private VBox itemDescriptionBox;

    public ItemPane(Item item){
        int iconSize = 50;
        content = new VBox();
        content.setPrefWidth(50);
        content.setPrefHeight(60);
        content.setMaxSize(50,60);
        content.setAlignment(Pos.CENTER);


        content.setOnMouseClicked(e->{
            contentOnClickedHandler(item);
        });
        content.setOnMouseEntered(e -> {
            animateScale(content.getScaleX(), 1.12, 300);

            Platform.runLater(() -> {
                itemDescriptionBox.setOpacity(1);
//                name.setOpacity(1);
//                name.setTranslateY(-50);
            });
        });
        content.setOnMouseExited(e -> {
            animateScale(content.getScaleX(), 1.0, 150);

            Platform.runLater(() -> {
                itemDescriptionBox.setOpacity(0);
//                name.setOpacity(0);
//                name.setTranslateY(-25);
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
        itemDescriptionBox = new VBox();
        itemDescriptionBox.setMouseTransparent(true);
        itemDescriptionBox.setOpacity(0);
        itemDescriptionBox.setTranslateY(-50);
        itemDescriptionBox.setMaxHeight(30);
        itemDescriptionBox.setPadding(new Insets(10));
        itemDescriptionBox.setBackground(
                new Background(new BackgroundFill(
                        Color.LIGHTBLUE,
                        CornerRadii.EMPTY,
                        Insets.EMPTY
                ))
        );
        name = new Text(item.getName());
        name.setFont(Font.font(11));
        name.setTextAlignment(TextAlignment.CENTER);
        name.setOpacity(1);
        price = new Text(String.valueOf(item.getPrice()));
        content.getChildren().addAll(imageView,name,price);
//        itemDescriptionBox.getChildren().add(name);
        this.getChildren().addAll(content);
    }
    private void contentOnClickedHandler(Item item){
        if(GameLogic.getInstance().isUsingSpecial()) {
            failedPurchase();
            return;
        }
        if(item.purchase()){
            if(item instanceof Inflationable){
                updateItemPrice(((Inflationable) item).addPrice());
            }
            playFeedbackAnimation(Color.rgb(144, 238, 144, 0.5));
            SoundLogic.getInstance().playSFX("NoteBlockPling.wav");
        }else{
            failedPurchase();
        }
    }
    private void failedPurchase(){
        SoundLogic.getInstance().playSFX("EnderTele.wav");
        playFeedbackAnimation(Color.rgb(255, 99, 71, 0.5));
        playShakeAnimation();
    }
    public void updateItemPrice(int price){
        this.price.setText(String.valueOf(price));
    }
    private void animateScale(double start, double end, int durationMillis) {
        if (animThread != null && animThread.isAlive()) {
            animThread.interrupt();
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

    private void playFeedbackAnimation(Color color) {
        // เปลี่ยนสีพื้นหลังชั่วคราว
        content.setBackground(new Background(new BackgroundFill(color, new CornerRadii(5), Insets.EMPTY)));

        // ตั้งเวลา 300ms แล้วเปลี่ยนกลับเป็นพื้นหลังว่าง (หรือสีเดิมของคุณ)
        PauseTransition pause = new PauseTransition(Duration.millis(300));
        pause.setOnFinished(e -> content.setBackground(Background.EMPTY));
        pause.play();
    }

    private void playShakeAnimation() {
        TranslateTransition tt = new TranslateTransition(Duration.millis(50), content);
        tt.setFromX(0);
        tt.setByX(10); // ส่ายไปทางขวา 10 หน่วย
        tt.setCycleCount(6); // ทำซ้ำ 6 ครั้ง (ไป-กลับ)
        tt.setAutoReverse(true); // ส่ายกลับมาที่เดิม
        tt.setInterpolator(Interpolator.LINEAR);
        tt.play();
    }
}
