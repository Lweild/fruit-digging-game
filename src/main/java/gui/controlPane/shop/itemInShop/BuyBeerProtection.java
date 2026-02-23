package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;

public class BuyBeerProtection extends LinearInflationItem {
    public BuyBeerProtection(){
        super("Beer Protection",3,1);
    }

    public void usePower(){
        GameLogic.getInstance().setBeerProtection(true);
    }

    public boolean canUse(){
        return !GameLogic.getInstance().isBeerProtection();
    }
}
