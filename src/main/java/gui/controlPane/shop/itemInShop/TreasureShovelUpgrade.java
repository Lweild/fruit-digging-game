package gui.controlPane.shop.itemInShop;

import base.Item;
import logic.GameLogic;

/**
 * Represents a permanent upgrade for the Treasure Shovel.
 * <p>
 * This is a one-time purchase that costs a fixed price of 10 coins.
 * </p>
 */
public class TreasureShovelUpgrade extends Item {
    /**
     * Constructs the TreasureShovelUpgrade item with a fixed price of 10.
     */
    public TreasureShovelUpgrade(){
        super("Treasure Upgrade", 10);
    }

    /**
     * Enables the Treasure Shovel upgrade in the {@link GameLogic}.
     */
    public void usePower(){
        GameLogic.getInstance().setTreasureUpgrade(true);
    }

    /**
     * Determines if the upgrade can be purchased.
     * @return true if the Treasure Shovel has not yet been upgraded.
     */
    public boolean canUse(){
        return !GameLogic.getInstance().isTreasureUpgrade();
    }
}