package gui.controlPane;

import javafx.css.PseudoClass;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import logic.GameLogic;
import logic.ShovelMode;
import logic.SoundLogic;

/** A labelled shovel control with persistent selection feedback. */
public class ShovelSelection extends StackPane {
    private final ShovelMode mode;
    private final Button button;

    public ShovelSelection(ShovelMode mode) {
        this.mode = mode;
        String filename = switch (mode) {
            case MINES -> "Pickax1.png";
            case ANCHOR -> "Pickax2.png";
            case TREASURE -> "Pickax3.png";
        };
        ImageView icon = new ImageView(new Image("image/pickax/" + filename));
        icon.setFitWidth(38);
        icon.setFitHeight(38);
        icon.setPreserveRatio(true);
        String name = mode.name().substring(0, 1) + mode.name().substring(1).toLowerCase();
        button = new Button(name, icon);
        button.setId("tool-" + mode.name().toLowerCase());
        button.getStyleClass().add("shovel-button");
        button.setContentDisplay(ContentDisplay.TOP);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setTooltip(new Tooltip(switch (mode) {
            case MINES -> "Count bombs around the tile you dig.";
            case ANCHOR -> "Reveal a nearby low-value fruit after digging.";
            case TREASURE -> "Identify a nearby high-value fruit after digging.";
        }));
        button.setOnAction(event -> {
            GameLogic.getInstance().setShovelMode(mode);
            ControlPane.getInstance().refreshToolSelection();
            SoundLogic.getInstance().playSFX("FaS.wav");
        });
        getChildren().add(button);
        setMinWidth(0);
    }

    public void refreshSelection() {
        GameLogic logic = GameLogic.getInstance();
        boolean selected = !logic.isUsingSpecial() && logic.getShovelMode() == mode;
        button.pseudoClassStateChanged(PseudoClass.getPseudoClass("selected"), selected);
        button.setAccessibleText(button.getText() + (selected ? ", selected" : ""));
    }

    public int getButtonSize() { return 70; }
}
