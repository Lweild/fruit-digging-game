package gui.controlPane;

import javafx.application.Platform;
import javafx.scene.layout.Pane;

/**
 * AnimPane is a custom JavaFX Pane that provides a simple hover animation effect.
 *
 * <p>When the mouse enters the pane, the pane smoothly scales up.
 * When the mouse exits, the pane scales back to its original size.</p>
 *
 * <p>The animation is handled in a separate thread and updates the UI
 * using {@link Platform#runLater(Runnable)} to ensure thread safety
 * with the JavaFX Application Thread.</p>
 */
public class AnimPane extends Pane {

    /** Thread responsible for running the scale animation. */
    private Thread animThread;

    /** Flag indicating whether the mouse is currently hovering over the pane. */
    private volatile boolean hovering = false;

    /**
     * Constructs an AnimPane and registers mouse event handlers
     * to trigger scale animations when the cursor enters or exits the pane.
     */
    public AnimPane(){
        this.setOnMouseEntered(e -> {
            animateScale(this.getScaleX(), 1.12, 300);
        });
        this.setOnMouseExited(e -> {
            animateScale(this.getScaleX(), 1.0, 150);
        });
    }

    /**
     * Animates the scaling of the pane from a starting scale value
     * to an ending scale value over a specified duration.
     *
     * <p>The animation uses an easing function to create a smooth transition.</p>
     *
     * @param start starting scale value
     * @param end ending scale value
     * @param durationMillis duration of the animation in milliseconds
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