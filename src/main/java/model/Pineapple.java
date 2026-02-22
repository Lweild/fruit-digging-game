package model;

import base.Fruit;
import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

public class Pineapple extends GameObject implements Fruit {
    public Pineapple(int x, int y){
        super(x,y, 200);
    }
    public Pineapple(){
        super();
        this.points = 200;
    }
    @Override
    public void onDig() {
        GameLogic.getInstance().pointAdd(pointAfterMulti(points));
        GameLogic.getInstance().setPointFive(true);
    }

    @Override
    public SquareMark getMark() {
        return SquareMark.PINEAPPLE;
    }
}
