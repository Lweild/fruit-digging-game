package gui.controlPane;

import javafx.geometry.Insets;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import logic.GameLogic;
import logic.ShovelMode;
import logic.SoundLogic;

/**
 * ShovelSelection is a UI component that represents a selectable shovel
 * used in the game.
 *
 * <p>This component displays an icon of a shovel and allows the player
 * to select it by clicking. When selected, the current shovel mode
 * in {@link GameLogic} will be updated and a sound effect will be played.</p>
 *
 * <p>The class supports three shovel types defined in {@link ShovelMode}:
 * MINES, ANCHOR, and TREASURE.</p>
 */
public class ShovelSelection extends StackPane {

    /** Size of the shovel button */
    private int buttonSize = 70;

    /** Image resource for the Mines shovel */
    private static final Image IMGMines = new Image("image/pickax/Pickax1.png");

    /** Image resource for the Anchor shovel */
    private static final Image IMGAnchor = new Image("image/pickax/Pickax2.png");

    /** Image resource for the Treasure shovel */
    private static final Image IMGTreasure = new Image("image/pickax/Pickax3.png");

    /**
     * Constructs a ShovelSelection component for a specific shovel mode.
     *
     * <p>The constructor determines which shovel image should be displayed
     * based on the given {@link ShovelMode}. When the shovel is clicked,
     * the game will switch to that shovel mode and play a sound effect.</p>
     *
     * @param shovelMode the shovel mode that this component represents
     */
    public ShovelSelection(ShovelMode shovelMode){
        ImageView pic = null;
        Button button = null;
        switch (shovelMode){
            case MINES:
                pic = initializeShovelImageView(IMGMines);
                button = initializeShovelButton();
                break;
            case ANCHOR:
                pic = initializeShovelImageView(IMGAnchor);
                button = initializeShovelButton();
                break;
            case TREASURE:
                pic = initializeShovelImageView(IMGTreasure);
                button = initializeShovelButton();
                break;
        }
        if(pic == null) return;
        button.setOnAction(e-> {
            GameLogic.getInstance().setShovelMode(shovelMode);
            SoundLogic.getInstance().playSFX("FaS.wav");
        });
        initializeShovelPane(pic,button);
    }

    /**
     * Initializes the layout and interaction behavior of the shovel pane.
     *
     * <p>This method configures the button appearance, cursor style,
     * mouse press animation (scale effect), and adds both the button
     * and the image to the pane.</p>
     *
     * @param imageView the image representing the shovel
     * @param button the button used to detect user interaction
     */
    private void initializeShovelPane(ImageView imageView,Button button){
        this.setCursor(Cursor.HAND);
        this.setPrefSize(buttonSize, buttonSize);
        this.setStyle("""
            -fx-background-radius: 15;
        """);
        this.setOnMousePressed(e -> {
            button.fire();
            this.setScaleX(0.9);
            this.setScaleY(0.9);
        });
        this.setOnMouseReleased(e -> {
            this.setScaleX(1);
            this.setScaleY(1);
        });
        this.getChildren().addAll(button,imageView);
    }

    /**
     * Creates and configures an ImageView for displaying a shovel icon.
     *
     * <p>The image is resized relative to the button size and made
     * mouse transparent so that the button receives the click events.</p>
     *
     * @param image the image used for the shovel icon
     * @return a configured ImageView object
     */
    private ImageView initializeShovelImageView(Image image){
        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(buttonSize*.75);
        imageView.setFitWidth(buttonSize*.75);
        imageView.setMouseTransparent(true);
        return imageView;
    }

    /**
     * Creates and configures a transparent button used for
     * handling shovel selection.
     *
     * <p>The button has no background or border and is placed
     * behind the shovel icon to detect click interactions.</p>
     *
     * @return a configured Button object
     */
    private Button initializeShovelButton(){
        Button button = new Button();
        button.setPrefSize(buttonSize, buttonSize);

        button.setBackground(Background.EMPTY);
        button.setBorder(null);
        button.setMouseTransparent(true);
        return button;
    }

    /**
     * Returns the size of the shovel button.
     *
     * @return button size in pixels
     */
    public int getButtonSize(){
        return buttonSize;
    }
}
//done