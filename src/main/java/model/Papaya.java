package model;

import logic.GameLogic;
import logic.SquareMark;

public class Papaya extends GameObject {
    public Papaya(int x, int y){
        super(x,y, 800);
    }
    public Papaya(){
        super();
        this.points = 800;
    }
    @Override
    public void onDig() {
        int add = points;
        GameLogic.getInstance().pointAdd(add);
        GameLogic.getInstance().setHalf(true);
    }

    @Override
    public SquareMark getMark() {
        return SquareMark.PAPAYA;
    }
}
