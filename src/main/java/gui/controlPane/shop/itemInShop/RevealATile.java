package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;

public class RevealATile extends LinearInflationItem {
    public RevealATile(){
        super("Reveal Tile",0,5);
    }

    public void usePower(){

    }

    public boolean canUse(){
        return !GameLogic.getInstance().isUsingSpecial();
    }
}
