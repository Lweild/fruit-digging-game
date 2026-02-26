package gui.controlPane.shop.itemInShop;

import base.Item;
import base.LinearInflationItem;
import logic.GameLogic;

public class AnchorShovelUpgrade extends Item {
    public AnchorShovelUpgrade(){
        super("Anchor Upgrade",20);
    }

    public void usePower(){
        GameLogic.getInstance().setAnchorUpgrade(true);
    }

    public boolean canUse(){
        return !GameLogic.getInstance().isAnchorUpgrade();
    }
}
