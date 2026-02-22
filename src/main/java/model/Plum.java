package model;

import base.Fruit;
import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

public class Plum extends GameObject implements Fruit {
    public Plum(int x, int y){
        super(x,y,300);
    }
    public Plum(){
        this.points = 300;
    }
    @Override
    public void onDig() {
        GameLogic.getInstance().pointAdd(pointAfterMulti(points));
    }

    @Override
    public SquareMark getMark() {
        return SquareMark.PLUM;
    }
}
