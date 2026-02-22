package model;

import base.Fruit;
import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

public class Pear extends GameObject implements Fruit {
    public Pear(int x, int y){
        super(x,y, 200);
    }
    public Pear(){
        super();
        this.points = 200;
    }
    @Override
    public void onDig() {
        GameLogic.getInstance().pointAdd(pointAfterMulti(points));
        GameLogic.getInstance().setBombProtection(true);
    }

    @Override
    public SquareMark getMark() {
        return SquareMark.PEAR;
    }
}
