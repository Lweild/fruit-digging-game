package base;

import gui.controlPane.ControlPane;
import logic.GameLogic;
import logic.SquareMark;

public abstract class GameObject {
    protected int x,y;
    protected int points;
    protected boolean isRevealed = false;
    public GameObject(int x, int y, int points){
        this.x = x;
        this.y = y;
        this.points = points;
    }

    public GameObject(){}

    public int pointAfterMulti(int add){

        ControlPane.getInstance().updateCoins();

        double multi = 1.0;
        if(GameLogic.getInstance().isPointFive()) {
            multi += 0.5;
            GameLogic.getInstance().setPointFive(false);
        }
        if(GameLogic.getInstance().isHalf()) {
            multi -= 0.5;
            GameLogic.getInstance().setHalf(false);
        }

        int totalPoint = (int) (add * multi);
        GameLogic.getInstance().setCoins(GameLogic.getInstance().getCoins() + totalPoint/100);
        ControlPane.getInstance().updateCoins();
        return totalPoint;
    }

    public abstract void onDig();
    public abstract SquareMark getMark();
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getPoints() {
        return points;
    }

    public boolean isRevealed() {
        return isRevealed;
    }

    public void setRevealed(boolean revealed) {
        isRevealed = revealed;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
