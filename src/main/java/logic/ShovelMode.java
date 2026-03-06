package logic;

/**
 * Enumeration of available digging tool modes.
 * <p>
 * Each mode provides different strategic information about the items
 * hidden beneath the sand tiles.
 * </p>
 */
public enum ShovelMode {
    /** * Mines Shovel: Counts hidden bombs in a 3x3 area.
     */
    MINES,
    /** * Anchor Shovel: Locates the coordinate of the fruit with the lowest score in a 3x3 area.
     */
    ANCHOR,
    /** * Treasure Shovel: Identifies the type of the fruit with the highest score in a 3x3 area.
     */
    TREASURE
}