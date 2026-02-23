package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;

public class BuyPointFiveBuff extends LinearInflationItem {
    public BuyPointFiveBuff(){
        super("Pineapple Buff",4,1);
    }

    public void usePower(){
        GameLogic.getInstance().setPointFive(true);
    }

    public boolean canUse(){
        return !GameLogic.getInstance().isPointFive();
    }
}
