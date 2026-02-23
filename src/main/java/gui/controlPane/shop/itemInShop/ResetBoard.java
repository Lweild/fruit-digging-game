package gui.controlPane.shop.itemInShop;

import base.Item;
import base.LinearInflationItem;
import base.MultiplyInflationItem;
import gui.mainGamePane.FruitSquarePane;
import logic.GameLogic;

import java.util.Collections;

public class ResetBoard extends MultiplyInflationItem {
    public ResetBoard(){
        super("Reset Board",10,2);
    }

    public void usePower(){
        GameLogic.getInstance().setBoard(GameLogic.getInstance().initializeBoard());
    }

    public boolean canUse(){
        return true;
    }
}
