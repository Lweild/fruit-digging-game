package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;

public class BuyBombProtection extends LinearInflationItem {
    public BuyBombProtection(){
        super("Bomb Protection",3,2);
    }

    public void usePower(){
        GameLogic.getInstance().setBombProtection(true);
    }

    public boolean canUse(){
        return !GameLogic.getInstance().isBombProtection();
    }
}
