package model;

import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

/**
 * Represents the Plum fruit (T1) on the game board.
 * <p>
 * The Plum is the most common fruit in the game. It provides a steady
 * source of points without any additional side effects or buffs.
 * </p>
 */
public class Plum extends GameObject {

    /**
     * Constructs a Plum object at a specific coordinate with a base value of 300 points.
     * @param x The X coordinate on the grid.
     * @param y The Y coordinate on the grid.
     */
    public Plum(int x, int y){
        super(x, y, 300);
    }

    /**
     * Default constructor for Plum, initializing it with a base value of 300 points.
     */
    public Plum(){
        super();
        this.points = 300;
    }

    /**
     * Defines the logic triggered when a Plum is dug up.
     * <p>
     * Calculates the final score by applying any currently active multipliers
     * (such as the 1.5x Pineapple buff or 0.5x Papaya debuff) to the 300 base points
     * and adds the result to the total score via {@link GameLogic#pointAdd}.
     * </p>
     */
    @Override
    public void onDig() {
        // Apply multipliers to the base points and update the game score
        GameLogic.getInstance().pointAdd(pointAfterMulti(points));
    }

    /**
     * Returns the unique mark identifying this object as a Plum.
     * @return {@link SquareMark#PLUM}.
     */
    @Override
    public SquareMark getMark() {
        return SquareMark.PLUM;
    }
}