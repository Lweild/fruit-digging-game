package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;

public class RecoverDestroyedTile extends LinearInflationItem {
    public RecoverDestroyedTile(){
        super("Recover Destroyed",2,1);
    }

    public void usePower(){

    }

    public boolean canUse(){
        return !GameLogic.getInstance().isUsingSpecial();
    }
}
