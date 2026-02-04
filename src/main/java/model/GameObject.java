package model;

public abstract class GameObject {
    protected int x,y;
    protected int points;
    protected boolean isRevealed = false;
    public GameObject(int x, int y, int points){
        this.x = x;
        this.y = y;
        this.points = points;
    }
    public abstract void onDig();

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
}
