package model;

import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

/**
 * Represents the Papaya fruit (T7) on the game board.
 * <p>
 * The Papaya is a high-value fruit that provides a significant score but
 * carries a negative side effect (debuff) that reduces future earnings.
 * </p>
 */
public class Papaya extends GameObject {

    /**
     * Constructs a Papaya object at a specific coordinate with a base value of 800 points.
     * @param x The X coordinate on the grid[cite: 35, 92].
     * @param y The Y coordinate on the grid[cite: 36, 92].
     */
    public Papaya(int x, int y){
        super(x, y, 800);
    }

    /**
     * Default constructor for Papaya, initializing it with a base value of 800 points.
     */
    public Papaya(){
        super();
        this.points = 800;
    }

    /**
     * Defines the logic triggered when a Papaya is dug up.
     * <p>
     * 1. Calculates the final score by applying current multipliers (1.5x or 0.5x) to the
     * 800 base points and adds it to the total score[cite: 42, 93].
     * </p>
     * <p>
     * 2. Triggers a debuff by setting the "half" multiplier flag to true in {@link GameLogic},
     * which causes subsequent fruit harvests to yield only 50% of their points[cite: 93, 106].
     * </p>
     */
    @Override
    public void onDig() {
        // Add points after applying existing game multipliers
        GameLogic.getInstance().pointAdd(pointAfterMulti(points));

        // Apply the 0.5x score debuff to the player
        GameLogic.getInstance().setHalf(true);
    }

    /**
     * Returns the unique mark identifying this object as a Papaya.
     * @return {@link SquareMark#PAPAYA}[cite: 167].
     */
    @Override
    public SquareMark getMark() {
        return SquareMark.PAPAYA;
    }
}