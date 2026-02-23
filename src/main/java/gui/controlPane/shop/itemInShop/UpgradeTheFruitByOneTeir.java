package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;

public class UpgradeTheFruitByOneTeir extends LinearInflationItem {
    public UpgradeTheFruitByOneTeir(){
        super("Fruit Upgrader",4,2);
    }

    public void usePower(){

    }

    public boolean canUse(){
        return !GameLogic.getInstance().isUsingSpecial();
    }
}
