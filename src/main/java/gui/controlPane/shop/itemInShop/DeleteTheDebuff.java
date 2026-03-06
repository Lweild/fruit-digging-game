package gui.controlPane.shop.itemInShop;

import base.Item;
import logic.GameLogic;

/**
 * Represents a shop item that removes the Papaya score penalty (0.5x).
 * <p>
 * This is a standard item costing a fixed 3 coins.
 * </p>
 */
public class DeleteTheDebuff extends Item {
    /**
     * Constructs the DeleteTheDebuff item with a fixed price of 3.
     */
    public DeleteTheDebuff(){
        super("Delete Debuff", 3);
    }

    /**
     * Removes the active score debuff (sets "half" multiplier to false) in {@link GameLogic}.
     */
    public void usePower(){
        GameLogic.getInstance().setHalf(false);
    }

    /**
     * This item can only be purchased if the player is currently suffering from the debuff.
     * @return true if the "half" multiplier flag is active.
     */
    public boolean canUse(){
        return GameLogic.getInstance().isHalf();
    }
}