package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;
import logic.SpecialShovelMode;
import logic.SquareState;

/**
 * Represents a shop item that allows the player to reveal the contents of a destroyed tile.
 * <p>
 * This item uses linear inflation, starting at a base price of 1 coin and
 * increasing by 1 coin with each subsequent purchase.
 * </p>
 */
public class RevealDestroyedTile extends LinearInflationItem {
    /**
     * Constructs the RevealDestroyedTile item with a base price of 1 and inflation of 1.
     */
    public RevealDestroyedTile(){
        super("Reveal Destroyed", 1, 1);
    }

    /**
     * Activates the special shovel mode for revealing destroyed tiles in {@link GameLogic}.
     * <p>
     * Sets the "usingSpecial" flag to true and updates the mode to
     * {@link SpecialShovelMode#REVEALDESTROYEDTILE}.
     * </p>
     */
    public void usePower(){
        GameLogic.getInstance().setUsingSpecial(true);
        GameLogic.getInstance().setSpecialShovelMode(SpecialShovelMode.REVEALDESTROYEDTILE);
    }

    /**
     * Determines if the item can be purchased and used.
     * <p>
     * The item is available only if no other special mode is currently active
     * and there is at least one tile on the board with a {@link SquareState#DESTROYED} status.
     * </p>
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