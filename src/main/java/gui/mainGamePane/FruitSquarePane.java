package gui.mainGamePane;

import gui.controlPane.ControlPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.ImageCursor;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import logic.GameLogic;
import logic.ShovelMode;

import java.util.ArrayList;

/**
 * FruitSquarePane represents the main game grid where all {@link FruitSquare}
 * cells are displayed. It extends {@link GridPane} and arranges the cells
 * in a 7x7 layout.
 *
 * <p>This class is responsible for:
 * <ul>
 *     <li>Creating and storing all game cells</li>
 *     <li>Updating visual states of cells</li>
 *     <li>Refreshing nearby cells when special events occur</li>
 *     <li>Managing cursor images based on the current shovel mode</li>
 * </ul>
 *
 * <p>This class also follows a Singleton pattern so that only one instance
 * of the game grid exists during the game.
 */
public class FruitSquarePane extends GridPane {

    /** List storing all fruit squares in the grid. */
    private ArrayList<FruitSquare> allCells;

    /** Singleton instance of the pane. */
    private static FruitSquarePane instance;

    /** Cursor image for Mines shovel mode. */
    private static final Image IMGMines =
            new Image("image/pickax/Pickax1.png", 32, 32, true, true);

    /** Cursor image for Anchor shovel mode. */
    private static final Image IMGAnchor =
            new Image("image/pickax/Pickax2.png", 32, 32, true, true);

    /** Cursor image for Treasure shovel mode. */
    private static final Image IMGTreasure =
            new Image("image/pickax/Pickax3.png", 32, 32, true, true);

    /** Cursor image for special shovel usage. */
    private static final Image IMGSpecial =
            new Image("image/pickax/spepixax.png",32,32,true,true);

    /**
     * Constructs the game grid and initializes a 7x7 board of {@link FruitSquare}.
     * Each square is stored in {@code allCells} and added to the GridPane layout.
     */
    public FruitSquarePane() {
        allCells = new ArrayList<FruitSquare>();
        setHgap(8);
        setVgap(8);
        setPadding(new Insets(8, 8, 8, 8));
        setPrefWidth(800);
        setAlignment(Pos.CENTER);

        setBackground(Background.EMPTY);

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                FruitSquare square = new FruitSquare(i, j);
                allCells.add(square);
                this.add(square, i, j);
            }
        }
        setCursorImage();
    }

    /**
     * Returns the {@link FruitSquare} at the specified grid coordinates.
     *
     * @param x x-coordinate of the square
     * @param y y-coordinate of the square
     * @return the matching FruitSquare, or null if not found
     */
    public FruitSquare getSquare(int x, int y) {
        for (FruitSquare f : allCells) {
            if (f.getX() == x && f.getY() == y) {
                return f;
            }
        }
        return null;
    }

    /**
     * Clears all draft indicators from every square.
     * Draft indicators are temporary previews shown by some shovel abilities.
     */
    public void clearAllDraft() {
        for (FruitSquare f : allCells)
            f.clearDraft();
    }

    /**
     * Returns the list of all fruit squares in the grid.
     *
     * @return list of FruitSquare objects
     */
    public ArrayList<FruitSquare> getAllCells() {
        return allCells;
    }

    /**
     * Refreshes the visual state of every square in the grid.
     * This ensures that the UI matches the current game state.
     */
    public void refreshAll() {
        for (FruitSquare f : allCells) {
            f.updateImage();
        }
    }

    /**
     * Refreshes the eight surrounding cells around a given coordinate.
     * This is typically used when an event (such as a bomb) affects nearby tiles.
     *
     * @param x x-coordinate of the center tile
     * @param y y-coordinate of the center tile
     */
    public void refreshAround(int x, int y) {
        int arrayX[] = {-1, 0, -1, 1, -1, 1, 0, 1};
        int arrayY[] = {-1, -1, 0, -1, 1, 0, 1, 1};

        for (int idx = 0; idx < 8; idx++) {
            int i = x + arrayX[idx];
            int j = y + arrayY[idx];
            if (!(i == x && j == y) && ((0 <= i && i <= 6) && (0 <= j && j <= 6))) {
                int index = i * 7 + j;
                allCells.get(index).updateImage();
            }
        }
    }

    /**
     * Updates the cursor image based on the currently selected shovel mode.
     * If a special shovel is active, a special cursor will be displayed.
     */
    public void setCursorImage() {
        ShovelMode sm = GameLogic.getInstance().getShovelMode();
        Image img = null;

        if(GameLogic.getInstance().isUsingSpecial()){
            img = IMGSpecial;
        }else{
            switch (sm) {
                case MINES:
                    img = IMGMines;
                    break;
                case ANCHOR:
                    img = IMGAnchor;
                    break;
                case TREASURE:
                    img = IMGTreasure;
                    break;
            }
        }

        setCursor(new ImageCursor(img));
    }

    /**
     * Returns the singleton instance of {@link FruitSquarePane}.
     * If it does not exist, a new instance will be created.
     *
     * @return the single instance of FruitSquarePane
     */
    public static FruitSquarePane getInstance() {
        if (instance == null) instance = new FruitSquarePane();
        return instance;
    }
}