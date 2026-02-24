package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;
import logic.SpecialShovelMode;

public class UpgradeTheFruitByOneTeir extends LinearInflationItem {
    public UpgradeTheFruitByOneTeir(){
        super("Fruit Upgrader",4,2);
    }

    public void usePower(){
        GameLogic.getInstance().setUsingSpecial(true);
        GameLogic.getInstance().setSpecialShovelMode(SpecialShovelMode.UPGRADEFRUIT);
    }

    public boolean canUse(){
        return !GameLogic.getInstance().isUsingSpecial();
    }
}
