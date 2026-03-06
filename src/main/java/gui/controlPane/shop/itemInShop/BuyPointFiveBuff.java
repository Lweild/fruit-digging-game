package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;

/**
 * Represents a shop item that grants the Pineapple score multiplier (1.5x).
 * <p>
 * This item uses linear inflation, starting at 4 coins and increasing by 1 coin per purchase.
 * </p>
 */
public class BuyPointFiveBuff extends LinearInflationItem {
    /**
     * Constructs the BuyPointFiveBuff item with a base price of 4 and inflation of 1.
     */
    public BuyPointFiveBuff(){
        super("Pineapple Buff", 4, 1);
    }

    /**
     * Activates the "Point Five" (1.5x) score multiplier in {@link GameLogic}.
     */
    public void usePower(){
        GameLogic.getInstance().setPointFive(true);
    }

    /**
     * This buff can only be purchased if it is not currently active.
     * @return true if the buff is currently false.
     */
    public boolean canUse(){
        return !GameLogic.getInstance().isPointFive();
    }
}