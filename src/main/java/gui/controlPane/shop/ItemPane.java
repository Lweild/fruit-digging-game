package gui.controlPane.shop;

import base.Inflationable;
import base.Item;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.image.ImageView;
import javafx.scene.text.TextAlignment;

import javafx.animation.Interpolator;
import javafx.animation.PauseTransition;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;

import logic.GameLogic;
import logic.SoundLogic;

/**
 * A UI component representing an individual item in the game shop.
 * <p>
 * This class handles the visual display of an item (icon, name, and price),
 * provides interactive animations (hover scaling, clicking, and shaking),
 * and manages the purchase logic integration with {@link GameLogic}.
 * </p>
 */
public class ItemPane extends StackPane {
    /** Thread used for smooth scaling animations on hover. */
    private Thread animThread;
    /** Flag to track if the mouse is currently hovering over the item. */
    private volatile boolean hovering = false;
    /** The main container for item visuals. */
    private VBox content;
    /** Text display for the item's current price. */
    private Text price;
    /** Text display for the item's name. */
    private Text name;
    /** A tooltip/description box that appears on hover (currently set to hidden by default). */
    private VBox itemDescriptionBox;

    /**
     * Constructs a new ItemPane for a specific shop item.
     * <p>
     * Initializes the layout, loads the item image, and sets up event handlers for
     * clicking and hovering effects.
     * </p>
     * @param item The {@link Item} object containing the data to be displayed.
     */
    public ItemPane(Item item){
        int iconSize = 45;
        content = new VBox();
        content.setPrefWidth(50);
        content.setPrefHeight(60);
        content.setMaxSize(50,60);
        content.setAlignment(Pos.CENTER);

        // Click handler for purchasing
        content.setOnMouseClicked(e -> {
            contentOnClickedHandler(item);
        });

        // Hover effects: Scale up and show description
        content.setOnMouseEntered(e -> {
            animateScale(content.getScaleX(), 1.12, 300);
            Platform.runLater(() -> {
                itemDescriptionBox.setOpacity(1);
            });
        });

        // Exit effects: Scale back to normal and hide description
        content.setOnMouseExited(e -> {
            animateScale(content.getScaleX(), 1.0, 150);
            Platform.runLater(() -> {
                itemDescriptionBox.setOpacity(0);
            });
        });

        // Press/Release visual feedback
        content.setOnMousePressed(e -> {
            content.setScaleX(0.8);
            content.setScaleY(0.8);
        });
        content.setOnMouseReleased(e -> {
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
        itemDescriptionBox.setBackground(new Background(new BackgroundFill(Color.LIGHTBLUE, CornerRadii.EMPTY, Insets.EMPTY)));

        name = new Text(item.getName());
        name.setStyle("-fx-font-size:9.5px; -fx-font-family:'Fredoka'; -fx-fill:black;");
        name.setTextAlignment(TextAlignment.CENTER);

        price = new Text(String.valueOf(item.getPrice()));
        price.setStyle("-fx-font-size:9.5px; -fx-font-family:'Fredoka'; -fx-fill:black;");

        content.getChildren().addAll(imageView, name, price);
        this.getChildren().addAll(content);
    }

    /**
     * Internal handler for the item click event.
     * <p>
     * Logic flow:
     * 1. Check if the player is currently using a special ability (prevents purchase).
     * 2. Attempt the purchase via {@link Item#purchase()}.
     * 3. If successful and the item is {@link Inflationable}, update the displayed price.
     * 4. Provide visual (green flash) and audio feedback for success or failure.
     * </p>
     * @param item The item instance to be purchased.
     */
    private void contentOnClickedHandler(Item item){
        if(GameLogic.getInstance().isUsingSpecial()) {
            failedPurchase();
            return;
        }
        if(item.purchase()){
            if(item instanceof Inflationable){
                updateItemPrice(((Inflationable) item).addPrice());
            }
            playFeedbackAnimation(Color.rgb(144, 238, 144, 0.5)); // Light green
            SoundLogic.getInstance().playSFX("NoteBlockPling.wav");
        } else {
            failedPurchase();
        }
    }

    /**
     * Plays feedback for a failed purchase attempt, including a "shake" animation,
     * a red flash, and a failure sound effect.
     */
    private void failedPurchase(){
        SoundLogic.getInstance().playSFX("EnderTele.wav");
        playFeedbackAnimation(Color.rgb(255, 99, 71, 0.5)); // Tomato red
        playShakeAnimation();
    }

    /**
     * Updates the displayed price text on the UI.
     * @param price The new price value to display.
     */
    public void updateItemPrice(int price){
        this.price.setText(String.valueOf(price));
    }

    /**
     * Performs a smooth cubic-eased scaling animation using a background thread.
     * @param start Starting scale factor.
     * @param end Target scale factor.
     * @param durationMillis Duration of the animation in milliseconds.
     */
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
                double eased = 1 - Math.pow(1 - t, 3); // Cubic ease-out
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

    /**
     * Briefly changes the background color of the item pane to provide visual feedback.
     * @param color The color to flash.
     */
    private void playFeedbackAnimation(Color color) {
        content.setBackground(new Background(new BackgroundFill(color, new CornerRadii(5), Insets.EMPTY)));
        PauseTransition pause = new PauseTransition(Duration.millis(300));
        pause.setOnFinished(e -> content.setBackground(Background.EMPTY));
        pause.play();
    }

    /**
     * Plays a horizontal shaking animation to indicate an error (e.g., insufficient funds).
     */
    private void playShakeAnimation() {
        TranslateTransition tt = new TranslateTransition(Duration.millis(50), content);
        tt.setFromX(0);
        tt.setByX(10);
        tt.setCycleCount(6);
        tt.setAutoReverse(true);
        tt.setInterpolator(Interpolator.LINEAR);
        tt.play();
    }
}