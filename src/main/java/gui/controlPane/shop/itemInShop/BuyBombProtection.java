package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;

/**
 * Represents a shop item that provides protection against Bomb explosions.
 * <p>
 * This item uses linear inflation, starting at 3 coins and increasing by 2 coins per purchase.
 * </p>
 */
public class BuyBombProtection extends LinearInflationItem {
    /**
     * Constructs the BuyBombProtection item with a base price of 3 and inflation of 2.
     */
    public BuyBombProtection(){
        super("Bomb Protection", 3, 2);
    }

    /**
     * Activates Bomb protection in {@link GameLogic}, preventing the next triggered bomb from destroying tiles.
     */
    public void usePower(){
        GameLogic.getInstance().setBombProtection(true);
    }

    /**
     * This protection can only be purchased if the player does not currently have it active.
     * @return true if protection is currently false.
     */
    public boolean canUse(){
        return !GameLogic.getInstance().isBombProtection();
    }
}