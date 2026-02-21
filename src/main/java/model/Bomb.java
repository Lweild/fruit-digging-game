package model;

import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

public class Bomb extends GameObject {
    public Bomb(int x, int y){
        super(x,y,0);
    }
    public Bomb(){
        super();
        this.points = 0;
    }

    @Override
    public void onDig() {
        if(GameLogic.getInstance().isBombProtection()){
            GameLogic.getInstance().setBombProtection(false);
            return;
        }
        GameLogic.getInstance().bombTrigger(getX(), getY());

    }

    @Override
    public SquareMark getMark() {
        return SquareMark.BOMB;
    }
}
