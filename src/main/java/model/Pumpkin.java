package model;

import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;
import logic.SquareState;

/**
 * Represents the Pumpkin fruit (T3) on the game board.
 * <p>
 * The Pumpkin has a unique "Harvest Helper" ability. When dug up, it attempts
 * to automatically secure one adjacent hidden fruit, providing a partial score
 * bonus for that neighbor without consuming an extra turn.
 * </p>
 */
public class Pumpkin extends GameObject {

    /**
     * Constructs a Pumpkin object at a specific coordinate with a base value of 100 points.
     * @param x The X coordinate on the grid.
     * @param y The Y coordinate on the grid.
     */
    public Pumpkin(int x, int y){
        super(x, y, 100);
    }

    /**
     * Default constructor for Pumpkin, initializing it with a base value of 100 points.
     */
    public Pumpkin(){
        super();
        this.points = 100;
    }

    /**
     * Defines the logic triggered when a Pumpkin is dug up.
     * <p>
     * 1. Adds the Pumpkin's points (adjusted by multipliers) to the player's total score.
     * </p>
     * <p>
     * 2. Scans the 3x3 area surrounding the Pumpkin for a {@link SquareState#CONCEALED} tile
     * that does not contain a {@link SquareMark#BOMB} or {@link SquareMark#BEER}.
     * </p>
     * <p>
     * 3. If a valid neighboring fruit is found, it is automatically set to {@link SquareState#SECURED},
     * and the player receives 50% of that fruit's base points. This process stops after the
     * first valid neighbor is secured.
     * </p>
     */
    @Override
    public void onDig() {
        // Add Pumpkin's points to the total score
        GameLogic.getInstance().pointAdd(pointAfterMulti(points));

        // Search for an adjacent hidden fruit to automatically harvest
        for(int i = x - 1; i <= x + 1; i++){
            for(int j = y - 1; j <= y + 1; j++){
                // Ensure coordinates are within the 7x7 grid and not the current Pumpkin tile
                if(!(i == x && j == y) && ((0 <= i && i <= 6) && (0 <= j && j <= 6))){
                    SquareState state = GameLogic.getInstance().getSquareStates()[i][j];
                    SquareMark mark = GameLogic.getInstance().getSquareMarks()[i][j];

                    // Only target hidden tiles that are safe fruits
                    if(state == SquareState.CONCEALED &&
                            mark != SquareMark.BOMB && mark != SquareMark.BEER){

                        // Automatically secure the neighbor
                        GameLogic.getInstance().updateState(i, j, SquareState.SECURED);
                        GameObject neighbour = GameLogic.getInstance().getGrid()[i][j];

                        if(neighbour != null){
                            // Award 50% of the neighbor's base points
                            GameLogic.getInstance().pointAdd(neighbour.getPoints() / 2);
                            // Stop after securing one neighbor
                            return;
                        }
                    }
                }
            }
        }
    }

    /**
     * Returns the unique mark identifying this object as a Pumpkin.
     * @return {@link SquareMark#PUMPKIN}.
     */
    @Override
    public SquareMark getMark() {
        return SquareMark.PUMPKIN;
    }
}