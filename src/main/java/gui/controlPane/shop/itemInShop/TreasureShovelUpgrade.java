package gui.controlPane.shop.itemInShop;

import base.Item;
import logic.GameLogic;

public class TreasureShovelUpgrade extends Item {
    public TreasureShovelUpgrade(){
        super("Treasure Upgrade",10);
    }

    public void usePower(){
        GameLogic.getInstance().setTreasureUpgrade(true);
    }

    public boolean canUse(){
        return !GameLogic.getInstance().isTreasureUpgrade();
    }
}
