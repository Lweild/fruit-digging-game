package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;
import logic.SpecialShovelMode;

public class RevealATile extends LinearInflationItem {
    public RevealATile(){
        super("Reveal Tile",0,5);
    }

    public void usePower(){
        GameLogic.getInstance().setUsingSpecial(true);
        GameLogic.getInstance().setSpecialShovelMode(SpecialShovelMode.REVEALTILE);
    }

    public boolean canUse(){
        return !GameLogic.getInstance().isUsingSpecial();
    }
}
