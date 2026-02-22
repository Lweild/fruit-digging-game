package model;

import base.Fruit;
import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;

import javax.sql.rowset.FilteredRowSet;

public class Pomelo extends GameObject implements Fruit {
    public Pomelo(int x, int y){
        super(x,y, 0);
    }
    public Pomelo(){
        super();
        this.points = 0;
    }
    @Override
    public void onDig() {
        GameLogic.getInstance().T2plus();
        GameLogic.getInstance().pointAdd(
                pointAfterMulti(100*GameLogic.getInstance().getT2()));
    }

    @Override
    public SquareMark getMark() {
        return SquareMark.POMELO;
    }
}
