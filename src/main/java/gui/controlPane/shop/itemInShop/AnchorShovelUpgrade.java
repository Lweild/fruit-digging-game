package gui.controlPane.shop.itemInShop;

import base.Item;
import logic.GameLogic;

/**
 * Represents a permanent upgrade for the Anchor Shovel.
 * <p>
 * This is a one-time purchase costing 20 coins.
 * </p>
 */
public class AnchorShovelUpgrade extends Item {
    /**
     * Constructs the AnchorShovelUpgrade item with a fixed price of 20.
     */
    public AnchorShovelUpgrade(){
        super("Anchor Upgrade", 20);
    }

    /**
     * Activates the Anchor Shovel upgrade in the {@link GameLogic}.
     */
    public void usePower(){
        GameLogic.getInstance().setAnchorUpgrade(true);
    }

    /**
     * The upgrade can only be purchased if it has not been acquired yet.
     * @return true if the upgrade is not yet active.
     */
    public boolean canUse(){
        return !GameLogic.getInstance().isAnchorUpgrade();
    }
}