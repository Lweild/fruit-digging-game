package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;

/**
 * Represents a shop item that provides protection against Beer obstacles.
 * <p>
 * This item uses linear inflation, starting at 3 coins and increasing by 1 coin per purchase.
 * </p>
 */
public class BuyBeerProtection extends LinearInflationItem {
    /**
     * Constructs the BuyBeerProtection item with a base price of 3 and inflation of 1.
     */
    public BuyBeerProtection(){
        super("Beer Protection", 3, 1);
    }

    /**
     * Activates Beer protection in {@link GameLogic}, preventing the next Beer turn penalty.
     */
    public void usePower(){
        GameLogic.getInstance().setBeerProtection(true);
    }

    /**
     * This protection can only be purchased if the player does not currently have it active.
     * @return true if protection is currently false.
     */
    public boolean canUse(){
        return !GameLogic.getInstance().isBeerProtection();
    }
}