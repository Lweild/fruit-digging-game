package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;

public class RevealDestroyedTile extends LinearInflationItem {
    public RevealDestroyedTile(){
        super("Reveal Destroyed",1,1);
    }

    public void usePower(){

    }

    public boolean canUse(){
        return !GameLogic.getInstance().isUsingSpecial();
    }
}
