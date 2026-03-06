package model;

import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

/**
 * Represents the Peach fruit (T6) on the game board.
 * <p>
 * The Peach features a progressive scoring mechanic where the points earned
 * increase significantly if the player has already dug up a Peach previously
 * in the same game session.
 * </p>
 */
public class Peach extends GameObject {

    /**
     * Constructs a Peach object at a specific coordinate with an initial value of 200 points.
     * @param x The X coordinate on the grid.
     * @param y The Y coordinate on the grid.
     */
    public Peach(int x, int y){
        super(x, y, 200);
    }

    /**
     * Default constructor for Peach, initializing it with a base value of 200 points.
     */
    public Peach(){
        super();
        this.points = 200;
    }

    /**
     * Defines the logic triggered when a Peach is dug up.
     * <p>
     * Scoring Logic:
     * 1. If this is the first Peach dug (T6 flag is false), it is worth 200 base points[cite: 87].
     * 2. If a Peach has been dug before (T6 flag is true), the base value increases to 500 points.
     * </p>
     * <p>
     * After determining the base value, the final score is calculated using active multipliers
     * via {@link #pointAfterMulti(int)} and added to the total. Finally, the T6 flag in
     * {@link GameLogic} is set to true.
     * </p>
     */
    @Override
    public void onDig() {
        int add = points;
        // Check if this is the second time a Peach is dug in this game session
        if(GameLogic.getInstance().isT6()) {
            add = 500;
        }

        // Add calculated points to the total score
        GameLogic.getInstance().pointAdd(pointAfterMulti(add));

        // Mark that a Peach has been discovered to trigger the bonus for the next one
        GameLogic.getInstance().setT6(true);
    }

    /**
     * Returns the unique mark identifying this object as a Peach.
     * @return {@link SquareMark#PEACH}.
     */
    @Override
    public SquareMark getMark() {
        return SquareMark.PEACH;
    }
}