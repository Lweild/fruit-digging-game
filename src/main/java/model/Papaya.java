package model;

import base.Fruit;
import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

public class Papaya extends GameObject implements Fruit {
    public Papaya(int x, int y){
        super(x,y, 800);
    }
    public Papaya(){
        super();
        this.points = 800;
    }
    @Override
    public void onDig() {
        GameLogic.getInstance().pointAdd(pointAfterMulti(points));
        GameLogic.getInstance().setHalf(true);
    }

    @Override
    public SquareMark getMark() {
        return SquareMark.PAPAYA;
    }
}
