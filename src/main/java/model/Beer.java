package model;

import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

public class Beer extends GameObject {
    public Beer(int x, int y){
        super(x,y,0);
    }
    public Beer(){
        super();
        this.points = 0;
    }
    @Override
    public void onDig() {
        if(!GameLogic.getInstance().isBeerProtection()) GameLogic.getInstance().turnUse();
        GameLogic.getInstance().setBeerProtection(false);
    }

    @Override
    public SquareMark getMark() {
        return SquareMark.BEER;
    }
}
