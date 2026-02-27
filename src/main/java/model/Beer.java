package model;

import base.GameObject;
import logic.GameLogic;
import logic.SoundLogic;
import logic.SquareMark;

public class Beer extends GameObject {
    public Beer(int x, int y){
        super(x,y,0);
    }
    public Beer(){
        super();
        this.points = 0;
    }
    @Override
    public void onDig() {
        if(!GameLogic.getInstance().isBeerProtection()){
            GameLogic.getInstance().turnUse();
            SoundLogic.getInstance().playSFX("beer.wav");
        }
        else{
            GameLogic.getInstance().setBeerProtection(false);
            SoundLogic.getInstance().playSFX("enter1.wav");
        }
    }

    @Override
    public SquareMark getMark() {
        return SquareMark.BEER;
    }
}
