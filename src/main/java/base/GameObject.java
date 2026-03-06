package base;

import gui.controlPane.ControlPane;
import logic.GameLogic;
import logic.SquareMark;

/**
 * This is the abstract class for an object on the board in the Fruit Digging Game.
 */
public abstract class GameObject {
    /**
     * Stores the x position of an object.
     */
    protected int x;
    /**
     * Stores the y position of an object.
     */
    protected int y;
    /**
     * Stores the object’s points.
     */
    protected int points;
    /**
     * Stores whether the object is revealed.
     */
    protected boolean isRevealed = false;

    /**
     * Initializes the object’s x, y positions, and points.
     * @param x The x-coordinate of the object.
     * @param y The y-coordinate of the object.
     * @param points The points assigned to this object.
     */
    public GameObject(int x, int y, int points){
        this.x = x;
        this.y = y;
        this.points = points;
    }

    /**
     * Creates a new object without initializing the position, as it will be reassigned 
     * when the position is randomized on the board.
     */
    public GameObject(){}

    /**
     * Adds or subtracts the multiplier of the points (1.5x or 0.5x), 
     * then adds the coins gained to the GameLogic and updates the ControlPane.
     * The coins are calculated as total points divided by 100.
     * @param add The base points to be multiplied.
     * @return The total points after applying active multipliers.
     */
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

    /**
     * This method activates when an object is dug; the behavior depends on the type of the object.
     */
    public abstract void onDig();

    /**
     * Returns the SquareMark of an object, which depends on the type of the object.
     * @return The specific SquareMark of this object.
     */
    public abstract SquareMark getMark();

    /**
     * Gets the x position of the object.
     * @return The x-coordinate.
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y position of the object.
     * @return The y-coordinate.
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the points assigned to the object.
     * @return The points of the object.
     */
    public int getPoints() {
        return points;
    }

    /**
     * Checks if the object has been revealed.
     * @return True if revealed, false otherwise.
     */
    public boolean isRevealed() {
        return isRevealed;
    }

    /**
     * Sets the revealed status of the object.
     * @param revealed The new revealed status.
     */
    public void setRevealed(boolean revealed) {
        isRevealed = revealed;
    }

    /**
     * Sets the x position of the object.
     * @param x The new x-coordinate.
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Sets the y position of the object.
     * @param y The new y-coordinate.
     */
    public void setY(int y) {
        this.y = y;
    }
}