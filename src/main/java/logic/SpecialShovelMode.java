package logic;

/**
 * Enumeration of special digging modes used by advanced tools or power-ups.
 * <p>
 * These modes allow players to interact with the grid in ways that go beyond
 * standard digging, such as recovering lost tiles or upgrading existing fruits.
 * </p>
 */
public enum SpecialShovelMode {

    /**
     * Standard special mode to reveal a hidden tile without consuming a normal turn
     * or to use a specific reveal ability.
     */
    REVEALTILE,

    /**
     * Mode used to reveal the contents of a tile that has been previously
     * destroyed (e.g., by a bomb) without restoring it.
     */
    REVEALDESTROYEDTILE,

    /**
     * Mode used to recover a tile that was destroyed by a bomb,
     * returning it to its original hidden state so it can be dug up again.
     */
    RECOVERDESTROYEDTILE,

    /**
     * Mode used to upgrade a fruit currently hidden or revealed on the board
     * to a higher-tier fruit with a greater score value.
     */
    UPGRADEFRUIT
}