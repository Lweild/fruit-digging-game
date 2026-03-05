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

public class ShovelSelection extends StackPane {
    private int buttonSize = 70;
    private static final Image IMGMines = new Image("image/pickax/Pickax1.png");
    private static final Image IMGAnchor = new Image("image/pickax/Pickax2.png");
    private static final Image IMGTreasure = new Image("image/pickax/Pickax3.png");

    public ShovelSelection(ShovelMode shovelMode){
        ImageView pic = null;
        Button button = null;
        switch (shovelMode){
            case MINES:
                pic = initializeShovelImageView(IMGMines);
                button = initializeShovelButton(Color.LIGHTGRAY);
                break;
            case ANCHOR:
                pic = initializeShovelImageView(IMGAnchor);
                button = initializeShovelButton(Color.LIGHTBLUE);
                break;
            case TREASURE:
                pic = initializeShovelImageView(IMGTreasure);
                button = initializeShovelButton(Color.LIGHTYELLOW);
                break;
        }
        if(pic == null) return;
        button.setOnAction(e-> {
            GameLogic.getInstance().setShovelMode(shovelMode);
            SoundLogic.getInstance().playSFX("FaS.wav");
        });
        initializeShovelPane(pic,button);
    }

    private void initializeShovelPane(ImageView imageView,Button button){
        this.setCursor(Cursor.HAND);
        this.setPrefSize(buttonSize,buttonSize);
        this.setStyle("""
            -fx-background-radius: 15;
            -fx-border-radius: 15;
            -fx-border-width: 3;
            -fx-border-color: transparent;
        """);
        this.setOnMouseEntered(e -> {
            this.setOpacity(0.85);
            this.setStyle("""
            -fx-border-color: black;
            -fx-border-width: 2;
            -fx-background-radius: 15;
            -fx-border-radius: 15;
        """);
        });
        this.setOnMouseExited(e -> {
            this.setOpacity(1);
            this.setStyle("""
            -fx-border-color: white;
            -fx-border-width: 0;
            -fx-background-radius: 15;
            -fx-border-radius: 15;
        """);
        });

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
    private ImageView initializeShovelImageView(Image image){
        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(buttonSize*.75);
        imageView.setFitWidth(buttonSize*.75);
        imageView.setMouseTransparent(true);
        return imageView;
    }
    private Button initializeShovelButton(Color color){
        Button button = new Button();
        button.setPrefSize(buttonSize,buttonSize);
        button.setBackground(new Background(new BackgroundFill(color, CornerRadii.EMPTY, Insets.EMPTY)));
        button.setMouseTransparent(true);
        return button;
    }

    public int getButtonSize(){
        return buttonSize;
    }
}


