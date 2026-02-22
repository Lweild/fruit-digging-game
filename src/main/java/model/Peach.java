package model;

import base.Fruit;
import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

public class Peach extends GameObject implements Fruit {
    public Peach(int x, int y){
        super(x,y, 200);
    }
    public Peach(){
        super();
        this.points = 200;
    }
    @Override
    public void onDig() {
        int add = points;
        if(GameLogic.getInstance().isT6()) add = 500;
        GameLogic.getInstance().pointAdd(pointAfterMulti(add));
        GameLogic.getInstance().setT6(true);
    }

    @Override
    public SquareMark getMark() {
        return SquareMark.PEACH;
    }
}
