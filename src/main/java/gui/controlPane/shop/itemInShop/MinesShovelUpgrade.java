package gui.controlPane.shop.itemInShop;

import base.Item;
import logic.GameLogic;

/**
 * Represents a permanent upgrade for the Mines Shovel.
 * <p>
 * This is a one-time purchase costing 15 coins.
 * </p>
 */
public class MinesShovelUpgrade extends Item {
    /**
     * Constructs the MinesShovelUpgrade item with a fixed price of 15.
     */
    public MinesShovelUpgrade(){
        super("Mines Upgrade", 15);
    }

    /**
     * Activates the Mines Shovel upgrade in {@link GameLogic}.
     */
    public void usePower(){
        GameLogic.getInstance().setMinesUpgrade(true);
    }

    /**
     * The upgrade can only be purchased if it has not been acquired yet.
     * @return true if the upgrade is not yet active.
     */
    public boolean canUse(){
        return !GameLogic.getInstance().isMinesUpgrade();
    }
}