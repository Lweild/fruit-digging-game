package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import gui.mainGamePane.FruitSquare;
import logic.GameLogic;
import logic.SpecialShovelMode;
import logic.SquareState;

public class RecoverDestroyedTile extends LinearInflationItem {
    public RecoverDestroyedTile(){
        super("Recover Destroyed",2,1);
    }

    public void usePower(){
        GameLogic.getInstance().setUsingSpecial(true);
        GameLogic.getInstance().setSpecialShovelMode(SpecialShovelMode.RECOVERDESTROYEDTILE);
    }

    public boolean canUse(){
        if(GameLogic.getInstance().isUsingSpecial()) return false;
        for(int i = 0;i < 7;i++){
            for(int j = 0;j < 7;j++){
                if(GameLogic.getInstance().getSquareStates()[i][j] == SquareState.DESTROYED){
                    return true;
                }
            }
        }
        return false;
    }
}
