package model;

import logic.SquareMark;

public class Rum extends GameObject {
    public Rum(int x, int y){
        super(x,y,0);
    }
    public Rum(){
        super();
        this.points = 0;
    }
    @Override
    public void onDig() {

    }

    @Override
    public SquareMark getMark() {
        return SquareMark.RUM;
    }
}
