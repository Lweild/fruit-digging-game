package gui.controlPane.shop.itemInShop;

import base.Item;
import gui.mainGamePane.FruitSquarePane;
import logic.GameLogic;

import java.util.Collections;

public class ResetBoard extends Item {
    public ResetBoard(){
        super("Reset Board",500);
    }

    public void usePower(){
        GameLogic.getInstance().setBoard(GameLogic.getInstance().initializeBoard());
    }
}
