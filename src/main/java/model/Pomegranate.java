package model;

import base.Fruit;
import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

public class Pomegranate extends GameObject implements Fruit {
    public Pomegranate(int x, int y){
        super(x,y, 1200);
    }
    public Pomegranate(){
        super();
        this.points = 1200;
    }
    @Override
    public void onDig() {
        GameLogic.getInstance().pointAdd(pointAfterMulti(points));
    }

    @Override
    public SquareMark getMark() {
        return SquareMark.POMEGRANATE;
    }
}
