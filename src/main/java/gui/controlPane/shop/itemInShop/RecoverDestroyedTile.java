package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;
import logic.SpecialShovelMode;

public class RecoverDestroyedTile extends LinearInflationItem {
    public RecoverDestroyedTile(){
        super("Recover Destroyed",2,1);
    }

    public void usePower(){
        GameLogic.getInstance().setUsingSpecial(true);
        GameLogic.getInstance().setSpecialShovelMode(SpecialShovelMode.RECOVERDESTROYEDTILE);
    }

    public boolean canUse(){
        return !GameLogic.getInstance().isUsingSpecial();
    }
}
