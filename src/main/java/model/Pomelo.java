package model;

import logic.GameLogic;
import logic.SquareMark;

public class Pomelo extends GameObject {
    public Pomelo(int x, int y){
        super(x,y, 0);
    }
    public Pomelo(){
        super();
        this.points = 0;
    }
    @Override
    public void onDig() {
        GameLogic.getInstance().pointAdd(
                pointAfterMulti(points*GameLogic.getInstance().getT2()));
    }

    @Override
    public SquareMark getMark() {
        return SquareMark.POMELO;
    }
}
