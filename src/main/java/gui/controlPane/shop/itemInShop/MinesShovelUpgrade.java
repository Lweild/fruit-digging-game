package gui.controlPane.shop.itemInShop;

import base.Item;
import logic.GameLogic;

public class MinesShovelUpgrade extends Item {
    public MinesShovelUpgrade(){
        super("Shovel Upgrade",15);
    }

    public void usePower(){
        GameLogic.getInstance().setUsingSpecial(true);

    }

    public boolean canUse(){
        return !GameLogic.getInstance().isUsingSpecial();
    }
}
