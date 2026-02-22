package gui.controlPane.shop.itemInShop;

import base.Item;
import base.LinearInflationItem;
import gui.mainGamePane.FruitSquarePane;
import logic.GameLogic;

import java.util.Collections;

public class ResetBoard extends LinearInflationItem {
    public ResetBoard(){
        super("Reset Board",500,250);
    }

    public void usePower(){
        GameLogic.getInstance().setBoard(GameLogic.getInstance().initializeBoard());
    }
}
