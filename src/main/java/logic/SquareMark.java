package logic;

/**
 * Enumeration representing the possible contents of a tile (square) on the game board.
 * <p>
 * This includes various types of fruits with different point values and special effects,
 * as well as obstacles like bombs and beers.
 * </p>
 */
public enum SquareMark {
    /** * Plum (Common): Worth 100 points.
     * Total of 10 units on the board.
     */
    PLUM,

    /** * Pomelo (T2): Worth 100 points multiplied by the current T2 stack.
     * Total of 8 units on the board.
     */
    POMELO,

    /** * Pumpkin (T3): Worth 250 points and grants +1 extra turn.
     * Total of 4 units on the board.
     */
    PUMPKIN,

    /** * Pineapple (T4): Worth 300 points and grants a 1.5x score multiplier buff.
     * Total of 4 units on the board.
     */
    PINEAPPLE,

    /** * Pear (T5): Worth 400 points and provides protection against bomb chain reactions.
     * Total of 3 units on the board.
     */
    PEAR,

    /** * Peach (T6): Worth 500 points. If dug a second time, provides a massive score boost.
     * Total of 2 units on the board.
     */
    PEACH,

    /** * Papaya (T7): Worth 600 points but imposes a 0.5x score multiplier penalty (debuff).
     * Total of 2 units on the board.
     */
    PAPAYA,

    /** * Pomegranate (T8): The rarest fruit, worth 1000 points.
     * Only 1 unit exists on the board.
     */
    POMEGRANATE,

    /** * Bomb: When triggered, it destroys adjacent fruits in a 3x3 area.
     * Total of 10 units on the board.
     */
    BOMB,

    /** * Beer: An obstacle that consumes +1 extra turn when dug up.
     * Total of 5 units on the board.
     */
    BEER,

    /** * Empty: Represents an empty square or a tile with no specific item.
     */
    EMPTY
}