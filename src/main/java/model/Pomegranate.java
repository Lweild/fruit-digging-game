package model;

import logic.GameLogic;
import logic.SquareMark;

public class Pomegranate extends GameObject {
    public Pomegranate(int x, int y){
        super(x,y, 1200);
    }
    public Pomegranate(){
        super();
        this.points = 1200;
    }
    @Override
    public void onDig() {
        int add = points;
        GameLogic.getInstance().pointAdd(add);
    }

    @Override
    public SquareMark getMark() {
        return SquareMark.POMEGRANATE;
    }
}
