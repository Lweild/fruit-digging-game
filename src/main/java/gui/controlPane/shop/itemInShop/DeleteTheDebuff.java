package gui.controlPane.shop.itemInShop;

import base.Item;
import base.LinearInflationItem;
import logic.GameLogic;

public class DeleteTheDebuff extends Item {
    public DeleteTheDebuff(){
        super("Delete Debuff",3);
    }

    public void usePower(){
        GameLogic.getInstance().setHalf(false);
    }

    public boolean canUse(){
        return GameLogic.getInstance().isHalf();
    }
}
