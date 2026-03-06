package gui.controlPane.shop.itemInShop;

import base.MultiplyInflationItem;
import logic.GameLogic;

/**
 * Represents a shop item that completely re-randomizes the board contents.
 * <p>
 * This item uses multiplicative inflation, starting at 10 coins and doubling (multiplier of 2)
 * with each purchase.
 * </p>
 */
public class ResetBoard extends MultiplyInflationItem {
    /**
     * Constructs the ResetBoard item with a base price of 10 and a multiplier of 2.
     */
    public ResetBoard(){
        super("Reset Board", 10, 2);
    }

    /**
     * Re-initializes the game board via {@link GameLogic#initializeBoard()}.
     */
    public void usePower(){
        GameLogic.getInstance().setBoard(GameLogic.getInstance().initializeBoard());
    }

    /**
     * This item is always available for purchase.
     * @return true
     */
    public boolean canUse(){
        return true;
    }
}