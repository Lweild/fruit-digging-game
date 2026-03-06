package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;
import logic.SpecialShovelMode;

/**
 * Represents a shop item that allows a player to upgrade a fruit to its next tier.
 * <p>
 * This item uses linear inflation, starting at a base price of 4 coins
 * and increasing by 2 coins with each purchase.
 * </p>
 */
public class UpgradeTheFruitByOneTier extends LinearInflationItem {
    /**
     * Constructs the UpgradeTheFruitByOneTier item with a base price of 4 and inflation of 2.
     */
    public UpgradeTheFruitByOneTier(){
        super("Fruit Upgrader", 4, 2);
    }

    /**
     * Activates the special fruit upgrade mode in {@link GameLogic}.
     * <p>
     * Sets the "usingSpecial" flag to true and updates the mode to
     * {@link SpecialShovelMode#UPGRADEFRUIT}.
     * </p>
     */
    public void usePower(){
        GameLogic.getInstance().setUsingSpecial(true);
        GameLogic.getInstance().setSpecialShovelMode(SpecialShovelMode.UPGRADEFRUIT);
    }

    /**
     * Determines if the item can be purchased.
     * @return true if no other special mode is currently active.
     */
    public boolean canUse(){
        return !GameLogic.getInstance().isUsingSpecial();
    }
}