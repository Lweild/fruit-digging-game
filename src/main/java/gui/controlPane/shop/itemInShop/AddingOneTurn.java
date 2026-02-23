package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import gui.controlPane.ControlPane;
import logic.GameLogic;

public class AddingOneTurn extends LinearInflationItem {
    public AddingOneTurn(){
        super("+1 Turn",6,3);
    }

    public void usePower(){
        GameLogic.getInstance().setTurns(GameLogic.getInstance().getTurns() + 1);
        ControlPane.getInstance().updateTurn();
    }

    public boolean canUse(){
        return true;
    }
}
