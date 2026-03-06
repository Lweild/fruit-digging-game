package model;

import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

/**
 * Represents the Pear fruit (T5) on the game board.
 * <p>
 * The Pear is a valuable fruit that not only provides points but also
 * grants a defensive buff to protect the player from explosive hazards.
 * </p>
 */
public class Pear extends GameObject {

    /**
     * Constructs a Pear object at a specific coordinate with a base value of 200 points.
     * @param x The X coordinate on the grid.
     * @param y The Y coordinate on the grid.
     */
    public Pear(int x, int y){
        super(x, y, 200);
    }

    /**
     * Default constructor for Pear, initializing it with a base value of 200 points.
     */
    public Pear(){
        super();
        this.points = 200;
    }

    /**
     * Defines the logic triggered when a Pear is dug up.
     * <p>
     * 1. Calculates the final score by applying current multipliers (1.5x or 0.5x) to the
     * 200 base points and adds it to the total score via {@link GameLogic#pointAdd}.
     * </p>
     * <p>
     * 2. Sets the bomb protection flag to true in {@link GameLogic}, which prevents
     * the next bomb dug from destroying adjacent fruits.
     * </p>
     */
    @Override
    public void onDig() {
        // Calculate points based on active multipliers and add to total score
        GameLogic.getInstance().pointAdd(pointAfterMulti(points));

        // Grant the player protection against the next bomb explosion
        GameLogic.getInstance().setBombProtection(true);
    }

    /**
     * Returns the unique mark identifying this object as a Pear.
     * @return {@link SquareMark#PEAR}.
     */
    @Override
    public SquareMark getMark() {
        return SquareMark.PEAR;
    }
}