package logic;

/**
 * Enumeration representing the current physical or visibility state of a tile on the grid.
 * <p>
 * This state determines how the tile is rendered in the UI and whether the player
 * can interact with it using different shovel modes.
 * </p>
 */
public enum SquareState {
    /**
     * The initial state of a tile. The content is hidden under the sand,
     * and the player has not yet dug or interacted with this square.
     */
    CONCEALED,

    /**
     * The tile has been partially uncovered or identified by a shovel's
     * secondary ability (e.g., through a Draft or a Hint), but it is not
     * yet fully "dug" or collected.
     */
    REVEALED,

    /**
     * The tile has been successfully dug up by the player. The item's
     * points have been added to the total, and the tile is now permanently open.
     */
    SECURED,

    /**
     * The tile and its contents have been destroyed, typically by a
     * {@link SquareMark#BOMB} explosion. Destroyed tiles provide 0 points
     * unless recovered by a special ability.
     */
    DESTROYED
}