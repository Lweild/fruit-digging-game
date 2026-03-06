package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import gui.controlPane.ControlPane;
import logic.GameLogic;

/**
 * Represents a shop item that grants the player an additional turn.
 * <p>
 * This item uses linear inflation, starting at a base price of 6 coins
 * and increasing by 3 coins with each purchase.
 * </p>
 */
public class AddingOneTurn extends LinearInflationItem {
    /**
     * Constructs the AddingOneTurn item with a base price of 6 and inflation of 3.
     */
    public AddingOneTurn(){
        super("+1 Turn", 6, 3);
    }

    /**
     * Increases the current turn count by 1 in {@link GameLogic} and
     * updates the turn display in {@link ControlPane}.
     */
    public void usePower(){
        GameLogic.getInstance().setTurns(GameLogic.getInstance().getTurns() + 1);
        ControlPane.getInstance().updateTurn();
    }

    /**
     * Determines if the item can be used. This item is always available for purchase.
     * @return true
     */
    public boolean canUse(){
        return true;
    }
}