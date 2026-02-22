package model;

import base.Fruit;
import base.GameObject;
import logic.GameLogic;
import logic.SquareMark;
import logic.SquareState;

public class Pumpkin extends GameObject implements Fruit {
    public Pumpkin(int x, int y){
        super(x,y, 100);
    }
    public Pumpkin(){
        super();
        this.points = 100;
    }
    @Override
    public void onDig() {
        GameLogic.getInstance().pointAdd(pointAfterMulti(points));
        for(int i=x-1;i<=x+1;i++){
            for(int j=y-1;j<=y+1;j++){
                if(!(i==x && j==y) && ((0<=i && i<=6)&&(0<=j && j<=6))){
                    SquareState state = GameLogic.getInstance().getSquareStates()[i][j];
                    SquareMark mark = GameLogic.getInstance().getSquareMarks()[i][j];
                    if(state == SquareState.CONCEALED &&
                    mark!=SquareMark.BOMB&&mark!=SquareMark.BEER){
                        GameLogic.getInstance().updateState(i,j,SquareState.SECURED);
                        GameObject neighbour = GameLogic.getInstance().getGrid()[i][j];
                        if(neighbour != null){
                            GameLogic.getInstance().pointAdd(neighbour.getPoints()/2);
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override
    public SquareMark getMark() {
        return SquareMark.PUMPKIN;
    }
}
