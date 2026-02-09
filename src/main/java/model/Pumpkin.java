package model;

import logic.GameLogic;
import logic.SquareMark;
import logic.SquareState;

public class Pumpkin extends GameObject {
    public Pumpkin(int x, int y){
        super(x,y, 100);
    }
    public Pumpkin(){
        super();
        this.points = 100;
    }
    @Override
    public void onDig() {
        GameLogic.getInstance().pointAdd(points);
        for(int i=x-1;i<=x+1;i++){
            for(int j=y-1;j<y+1;j++){
                if(!(i==x && j==y) && ((0<=i && i<=6)&&(0<=j && j<=6))){
                    SquareState state = GameLogic.getInstance().getSquareStates()[x][y];
                    SquareMark mark = GameLogic.getInstance().getSquareMarks()[x][y];
                    if(state == SquareState.CONCEALED &&
                    mark!=SquareMark.BOMB&&mark!=SquareMark.RUM){
                        GameLogic.getInstance().updateState(x,y,SquareState.SECURED);
                        GameObject neigbour = GameLogic.getInstance().getGrid()[x][y];
                        if(neigbour != null){
                            GameLogic.getInstance().pointAdd(neigbour.getPoints()/2);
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
