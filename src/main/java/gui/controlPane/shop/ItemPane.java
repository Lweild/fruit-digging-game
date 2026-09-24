package gui.controlPane.shop;

import base.Inflationable;
import base.Item;
import base.LinearInflationItem;
import base.MultiplyInflationItem;
import gui.controlPane.ControlPane;
import javafx.animation.PauseTransition;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.TextAlignment;
import javafx.util.Duration;
import logic.GameLogic;
import logic.SoundLogic;

/** Compact shop tile. Details and pricing are shown on hover. */
public class ItemPane extends VBox {
    private final Button buy = new Button();
    private final Label priceLabel = new Label();
    private final Item item;
    private final Tooltip tooltip = new Tooltip();
    private final String description;

    public ItemPane(Item item) {
        this.item = item;
        this.description = descriptionFor(item);
        setId("item-" + item.getName().toLowerCase().replaceAll("[^a-z0-9]+", "-"));
        getStyleClass().add("shop-card");
        setMinWidth(0);
        setMaxWidth(Double.MAX_VALUE);
        ImageView image = new ImageView(item.getImg());
        image.setFitWidth(26);
        image.setFitHeight(26);
        image.setPreserveRatio(true);
        Label name = new Label(item.getName());
        name.setWrapText(true);
        name.setAlignment(Pos.CENTER);
        name.setTextAlignment(TextAlignment.CENTER);
        name.setPrefWidth(88);
        name.setMaxWidth(88);
        name.setMinHeight(Region.USE_PREF_SIZE);
        name.getStyleClass().add("shop-item-name");
        priceLabel.getStyleClass().add("shop-item-price");
        VBox face = new VBox(2, image, name, priceLabel);
        face.setAlignment(Pos.CENTER);
        face.setMouseTransparent(true);
        buy.setGraphic(face);
        buy.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        buy.getStyleClass().add("shop-item-button");
        buy.setPrefSize(100, 84);
        buy.setMinSize(0, 84);
        buy.setMaxWidth(Double.MAX_VALUE);
        buy.setOnAction(e -> purchase());
        tooltip.setWrapText(true);
        tooltip.setMaxWidth(320);
        tooltip.setShowDelay(Duration.millis(180));
        tooltip.setShowDuration(Duration.seconds(12));
        buy.setTooltip(tooltip);
        updateItemPrice(item.getPrice());
        getChildren().add(buy);
    }

    public static String descriptionFor(Item item) {
        return switch (item.getName()) {
            case "+1 Turn" -> "Add one turn to your current game.";
            case "Reset Board" -> "Replace the board with freshly shuffled, concealed tiles.";
            case "Beer Protection" -> "Block the next beer penalty. Requires no active beer protection.";
            case "Bomb Protection" -> "Protect against the next bomb. Requires no active bomb protection.";
            case "Pineapple Buff" -> "Activate the 1.5x score buff. Requires the buff to be inactive.";
            case "Delete Debuff" -> "Remove the 0.5x score penalty. Requires an active debuff.";
            case "Reveal Tile" -> "Choose a concealed tile to preview its contents without digging.";
            case "Reveal Destroyed" -> "Choose a destroyed tile to preview its contents. Requires a destroyed tile.";
            case "Recover Destroyed" -> "Choose a destroyed tile to make it diggable again. Requires a destroyed tile.";
            case "Fruit Upgrader" -> "Choose a fruit to raise its tier. Bombs, beer and top-tier fruit waste the ability.";
            case "Mines Upgrade" -> "Your next Mines dig reveals nearby bombs. Requires no pending Mines upgrade.";
            case "Anchor Upgrade" -> "Your next Anchor dig reveals nearby hidden fruits. Requires no pending Anchor upgrade.";
            case "Treasure Upgrade" -> "Your next Treasure dig reveals a nearby high-value fruit. Requires no pending Treasure upgrade.";
            default -> "Activate " + item.getName() + ".";
        };
    }

    private static String pricePolicy(Item item) {
        if (!GameLogic.getInstance().getDifficultyMode().isPriceInflationEnabled())
            return "Prices stay fixed in Easy mode.";
        if (item instanceof LinearInflationItem linear)
            return "Price increases by " + linear.getInflationRate() + " coins after each purchase.";
        if (item instanceof MultiplyInflationItem multiply)
            return "Price is multiplied by " + multiply.getInflationRate() + " after each purchase.";
        return "Fixed price.";
    }

    private void purchase() {
        GameLogic logic = GameLogic.getInstance();
        if (logic.isUsingSpecial()) {
            failed("Choose a target for your active special ability before buying another item.");
            return;
        }
        int paid = item.getPrice();
        if (item.purchase()) {
            if (logic.getDifficultyMode().isPriceInflationEnabled()
                    && item instanceof Inflationable inflation) inflation.addPrice();
            updateItemPrice(item.getPrice());
            ControlPane.getInstance().addLogMessage("Purchased " + item.getName() + " for " + paid + " coins.");
            ControlPane.getInstance().refreshToolSelection();
            feedback("purchase-success");
            SoundLogic.getInstance().playSFX("NoteBlockPling.wav");
        } else if (logic.checkGameEnd()) {
            failed("The game has ended. Start a new game to use the shop.");
        } else if (logic.getCoins() < paid) {
            failed("Not enough coins for " + item.getName() + ": need " + paid
                    + ", have " + logic.getCoins() + ".");
        } else {
            failed(switch (item.getName()) {
                case "Delete Debuff" -> "There is no active 0.5x debuff to remove.";
                case "Reveal Destroyed", "Recover Destroyed" -> "There are no destroyed tiles to target.";
                default -> item.getName() + " is already active. Use it before buying it again.";
            });
        }
    }

    private void failed(String message) {
        ControlPane.getInstance().addLogMessage(message);
        feedback("purchase-failed");
        SoundLogic.getInstance().playSFX("EnderTele.wav");
    }

    private void feedback(String style) {
        getStyleClass().removeAll("purchase-success", "purchase-failed");
        getStyleClass().add(style);
        PauseTransition pause = new PauseTransition(Duration.millis(350));
        pause.setOnFinished(e -> getStyleClass().remove(style));
        pause.play();
    }

    public void updateItemPrice(int price) {
        String priceText = price == 0 ? "Use free" : "Buy · " + price + " coins";
        priceLabel.setText(price == 0 ? "FREE" : price + " coins");
        buy.setText(priceText);
        buy.setAccessibleText(item.getName() + ", " + priceText + ". Click to purchase.");
        tooltip.setText(item.getName() + "\n" + description + "\n\n" + priceText + "\n" + pricePolicy(item));
    }
}
