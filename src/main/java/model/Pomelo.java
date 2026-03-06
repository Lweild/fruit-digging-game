package model;

import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

/**
 * Represents the Pomelo fruit (T2) on the game board.
 * <p>
 * The Pomelo features a unique "stacking" score mechanic. Instead of having a
 * fixed point value, its worth increases based on how many Pomelos the player
 * has already discovered during the game session.
 * </p>
 */
public class Pomelo extends GameObject {

    /**
     * Constructs a Pomelo object at a specific coordinate.
     * Initial points are set to 0 as the value is calculated dynamically upon digging.
     * @param x The X coordinate on the grid.
     * @param y The Y coordinate on the grid.
     */
    public Pomelo(int x, int y){
        super(x, y, 0);
    }

    /**
     * Default constructor for Pomelo, initializing it with 0 base points.
     */
    public Pomelo(){
        super();
        this.points = 0;
    }

    /**
     * Defines the logic triggered when a Pomelo is dug up.
     * <p>
     * Scoring Logic:
     * 1. Increments the T2 (Pomelo) counter in {@link GameLogic} using {@code T2plus()}.
     * 2. Calculates the base score as: (100 * current_T2_stack).
     * 3. Applies current multipliers (1.5x Pineapple buff or 0.5x Papaya debuff) to this
     * calculated base via {@link #pointAfterMulti(int)}.
     * 4. Adds the resulting points to the total score.
     * </p>
     */
    @Override
    public void onDig() {
        // Increment the stack counter (e.g., if this is the 3rd Pomelo, T2 becomes 3)
        GameLogic.getInstance().T2plus();

        // Calculate points based on the new stack level (e.g., 3 * 100 = 300 base points)
        // and apply game-wide multipliers.
        GameLogic.getInstance().pointAdd(
                pointAfterMulti(100 * GameLogic.getInstance().getT2())
        );
    }

    /**
     * Returns the unique mark identifying this object as a Pomelo.
     * @return {@link SquareMark#POMELO}.
     */
    @Override
    public SquareMark getMark() {
        return SquareMark.POMELO;
    }
}