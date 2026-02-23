package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;
import logic.SpecialShovelMode;

public class RevealDestroyedTile extends LinearInflationItem {
    public RevealDestroyedTile(){
        super("Reveal Destroyed",1,1);
    }

    public void usePower(){
        GameLogic.getInstance().setUsingSpecial(true);
        GameLogic.getInstance().setSpecialShovelMode(SpecialShovelMode.REVEALDESTROYEDTILE);
    }

    public boolean canUse(){
        return !GameLogic.getInstance().isUsingSpecial();
    }
}
