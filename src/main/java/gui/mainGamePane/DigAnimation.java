package gui.mainGamePane;

import javafx.animation.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.util.Duration;
import logic.ShovelMode;

/** A mouse-transparent, tile-local effect; game state never depends on its timing. */
final class DigAnimation extends Pane {
    private static final Image SAND = new Image("image/sand.png");
    private static final Image MINES = new Image("image/pickax/Pickax1.png");
    private static final Image ANCHOR = new Image("image/pickax/Pickax2.png");
    private static final Image TREASURE = new Image("image/pickax/Pickax3.png");
    private final Timeline timeline = new Timeline();

    DigAnimation(ShovelMode mode, int points) {
        getStyleClass().add("dig-animation");
        setManaged(false);
        setMouseTransparent(true);
        resize(100, 100);
        ImageView soil = new ImageView(SAND);
        soil.setFitWidth(100);
        soil.setFitHeight(100);
        ImageView shovel = new ImageView(switch (mode) {
            case MINES -> MINES;
            case ANCHOR -> ANCHOR;
            case TREASURE -> TREASURE;
        });
        shovel.setFitWidth(64);
        shovel.setFitHeight(64);
        shovel.relocate(20, 5);
        shovel.setRotate(-40);
        getChildren().addAll(soil, shovel);
        timeline.getKeyFrames().addAll(
                new KeyFrame(Duration.ZERO, new KeyValue(shovel.rotateProperty(), -40),
                        new KeyValue(shovel.translateYProperty(), -12)),
                new KeyFrame(Duration.millis(150), new KeyValue(shovel.rotateProperty(), 30, Interpolator.EASE_IN),
                        new KeyValue(shovel.translateYProperty(), 18, Interpolator.EASE_IN),
                        new KeyValue(soil.opacityProperty(), 1)),
                new KeyFrame(Duration.millis(340), new KeyValue(soil.opacityProperty(), 0),
                        new KeyValue(shovel.opacityProperty(), 0), new KeyValue(shovel.rotateProperty(), -15)));

        for (int i = 0; i < 12; i++) {
            double angle = Math.PI * 2 * i / 12;
            Circle particle = new Circle(50, 58, 2 + i % 3,
                    Color.web(i % 2 == 0 ? "#e5b75f" : "#926030"));
            particle.setOpacity(0);
            getChildren().add(particle);
            timeline.getKeyFrames().addAll(
                    new KeyFrame(Duration.millis(149), new KeyValue(particle.opacityProperty(), 0)),
                    new KeyFrame(Duration.millis(150), new KeyValue(particle.opacityProperty(), 1)),
                    new KeyFrame(Duration.millis(390),
                            new KeyValue(particle.translateXProperty(), Math.cos(angle) * 35),
                            new KeyValue(particle.translateYProperty(), Math.sin(angle) * 24 - 18)),
                    new KeyFrame(Duration.millis(620), new KeyValue(particle.opacityProperty(), 0),
                            new KeyValue(particle.translateXProperty(), Math.cos(angle) * 44),
                            new KeyValue(particle.translateYProperty(), Math.sin(angle) * 24 + 10)));
        }
        Text score = new Text((points >= 0 ? "+" : "") + points);
        score.getStyleClass().add("dig-score");
        score.setFont(Font.font("Segoe UI", FontWeight.BOLD, 23));
        score.setFill(Color.web(points < 0 ? "#ffb4a2" : "#fff0a8"));
        score.setStroke(Color.web("#243b29"));
        score.setStrokeWidth(0.7);
        score.setX((100 - score.getLayoutBounds().getWidth()) / 2);
        score.setY(61);
        score.setOpacity(0);
        getChildren().add(score);
        timeline.getKeyFrames().addAll(
                new KeyFrame(Duration.millis(240), new KeyValue(score.opacityProperty(), 0)),
                new KeyFrame(Duration.millis(360), new KeyValue(score.opacityProperty(), 1)),
                new KeyFrame(Duration.millis(700), new KeyValue(score.opacityProperty(), 1)),
                new KeyFrame(Duration.millis(950), new KeyValue(score.translateYProperty(), -32, Interpolator.EASE_OUT),
                        new KeyValue(score.opacityProperty(), 0)));
    }

    void play(Runnable finished) {
        timeline.setOnFinished(event -> finished.run());
        timeline.playFromStart();
    }

    void stop() {
        timeline.stop();
        timeline.setOnFinished(null);
    }
}
