package model;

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
    public GameObject(){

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

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
