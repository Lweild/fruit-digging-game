package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;
import logic.SpecialShovelMode;
import logic.SquareState;

/**
 * Represents a shop item that allows players to recover a tile destroyed by an explosion.
 * <p>
 * This item uses linear inflation, starting at 2 coins and increasing by 1 coin per purchase.
 * </p>
 */
public class RecoverDestroyedTile extends LinearInflationItem {
    /**
     * Constructs the RecoverDestroyedTile item with a base price of 2 and inflation of 1.
     */
    public RecoverDestroyedTile(){
        super("Recover Destroyed", 2, 1);
    }

    /**
     * Sets the {@link GameLogic} to a special state using {@link SpecialShovelMode#RECOVERDESTROYEDTILE}.
     */
    public void usePower(){
        GameLogic.getInstance().setUsingSpecial(true);
        GameLogic.getInstance().setSpecialShovelMode(SpecialShovelMode.RECOVERDESTROYEDTILE);
    }

    /**
     * This item can only be used if the player is not currently in a special mode
     * and there is at least one {@link SquareState#DESTROYED} tile on the board.
     * @return true if a destroyed tile exists and no special mode is active.
     */
    public boolean canUse(){
        if(GameLogic.getInstance().isUsingSpecial()) return false;
        for(int i = 0; i < 7; i++){
            for(int j = 0; j < 7; j++){
                if(GameLogic.getInstance().getSquareStates()[i][j] == SquareState.DESTROYED){
                    return true;
                }
            }
        }
        return false;
    }
}