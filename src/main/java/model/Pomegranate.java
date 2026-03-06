package model;

import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

/**
 * Represents the Pomegranate fruit (T8) on the game board.
 * <p>
 * The Pomegranate is the rarest and most valuable fruit in the game.
 * While it provides a massive base score, it does not grant any
 * additional buffs or side effects.
 * </p>
 */
public class Pomegranate extends GameObject {

    /**
     * Constructs a Pomegranate object at a specific coordinate with a base value of 1200 points.
     * @param x The X coordinate on the grid.
     * @param y The Y coordinate on the grid.
     */
    public Pomegranate(int x, int y){
        super(x, y, 1200);
    }

    /**
     * Default constructor for Pomegranate, initializing it with a base value of 1200 points.
     */
    public Pomegranate(){
        super();
        this.points = 1200;
    }

    /**
     * Defines the logic triggered when a Pomegranate is dug up.
     * <p>
     * Calculates the final score by applying any active multipliers
     * (such as the 1.5x Pineapple buff or 0.5x Papaya debuff) to the 1200 base points
     * and adds the result to the total score via {@link GameLogic#pointAdd}.
     * </p>
     */
    @Override
    public void onDig() {
        // Calculate the high-value score after multipliers and update the game state
        GameLogic.getInstance().pointAdd(pointAfterMulti(points));
    }

    /**
     * Returns the unique mark identifying this object as a Pomegranate.
     * @return {@link SquareMark#POMEGRANATE}.
     */
    @Override
    public SquareMark getMark() {
        return SquareMark.POMEGRANATE;
    }
}