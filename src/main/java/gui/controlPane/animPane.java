package gui.controlPane;

import javafx.application.Platform;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class animPane extends Pane {
    private Thread animThread;
    private volatile boolean hovering = false;

    public animPane(){
        this.setOnMouseEntered(e -> {
            hovering = true;
            animateScale(this.getScaleX(), 1.12, 300);
        });
        this.setOnMouseExited(e -> {
            hovering = false;
            animateScale(this.getScaleX(), 1.0, 150);
        });
    }

    private void animateScale(double start, double end, int durationMillis) {
        if (animThread != null && animThread.isAlive()) {
            animThread.interrupt();
        }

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
