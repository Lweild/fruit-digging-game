package model;

import base.GameObject;
import logic.GameLogic;
import logic.SoundLogic;
import logic.SquareMark;

/**
 * Represents a Bomb obstacle on the game board.
 * <p>
 * When a Bomb is dug up, it triggers an explosion that destroys adjacent fruits
 * in a 3x3 area, unless the player is protected by a specific buff.
 * </p>
 */
public class Bomb extends GameObject {

    /**
     * Constructs a Bomb object at a specific coordinate.
     * @param x The X coordinate on the grid.
     * @param y The Y coordinate on the grid.
     */
    public Bomb(int x, int y){
        super(x,y,0);
    }

    /**
     * Default constructor for Bomb, initializing it with 0 points.
     */
    public Bomb(){
        super();
        this.points = 0;
    }

    /**
     * Defines the logic triggered when this bomb is dug up.
     * <p>
     * If Bomb Protection is active: The protection is consumed (set to false),
     * the explosion is prevented, and the "Break.wav" sound is played.
     * </p>
     * <p>
     * If Bomb Protection is NOT active: Triggers a 3x3 explosion via {@link GameLogic#bombTrigger}
     * and plays the "explosion.wav" sound.
     * </p>
     */
    @Override
    public void onDig() {
        if(GameLogic.getInstance().isBombProtection()){
            // Buff (from Pear) prevents the explosion and is consumed
            GameLogic.getInstance().setBombProtection(false);
            SoundLogic.getInstance().playSFX("Break.wav");
        }
        else{
            // Standard behavior: destroy surrounding fruits
            GameLogic.getInstance().bombTrigger(getX(), getY());
            SoundLogic.getInstance().playSFX("explosion.wav");
        }
    }

    /**
     * Returns the unique mark identifying this object as a Bomb.
     * @return {@link SquareMark#BOMB}
     */
    @Override
    public SquareMark getMark() {
        return SquareMark.BOMB;
    }
}