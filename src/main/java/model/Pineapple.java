package model;

import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

/**
 * Represents the Pineapple fruit (T4) on the game board.
 * <p>
 * The Pineapple is a beneficial fruit that provides points and grants a
 * "Point Five" buff, which increases the score of all subsequently dug fruits.
 * </p>
 */
public class Pineapple extends GameObject {

    /**
     * Constructs a Pineapple object at a specific coordinate with a base value of 200 points.
     * @param x The X coordinate on the grid.
     * @param y The Y coordinate on the grid.
     */
    public Pineapple(int x, int y){
        super(x, y, 200);
    }

    /**
     * Default constructor for Pineapple, initializing it with a base value of 200 points.
     */
    public Pineapple(){
        super();
        this.points = 200;
    }

    /**
     * Defines the logic triggered when a Pineapple is dug up.
     * <p>
     * 1. Calculates the final score by applying any currently active multipliers
     * to the 200 base points and adds it to the total score via {@link GameLogic#pointAdd}.
     * </p>
     * <p>
     * 2. Activates the score multiplier buff by setting the "pointFive" flag to true in
     * {@link GameLogic}. This grants a 1.5x multiplier to the points of all fruits
     * dug after this one.
     * </p>
     */
    @Override
    public void onDig() {
        // Add points for the Pineapple itself, considering previous buffs/debuffs
        GameLogic.getInstance().pointAdd(pointAfterMulti(points));

        // Activate the 1.5x score multiplier buff for future digs
        GameLogic.getInstance().setPointFive(true);
    }

    /**
     * Returns the unique mark identifying this object as a Pineapple.
     * @return {@link SquareMark#PINEAPPLE}.
     */
    @Override
    public SquareMark getMark() {
        return SquareMark.PINEAPPLE;
    }
}