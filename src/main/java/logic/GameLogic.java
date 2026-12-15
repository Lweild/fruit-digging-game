package logic;

import base.GameObject;
import gui.controlPane.ControlPane;
import gui.mainGamePane.FruitSquarePane;
import model.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;
import java.util.Random;

/**
 * Core logic controller for the Fruit Digging Game.
 * <p>
 * This class follows the Singleton pattern and manages the 7x7 game grid,
 * player statistics (points, coins, turns), power-up states, and shovel mechanics.
 * </p>
 */
public class GameLogic {
    /** 2D array representing the 7x7 grid of GameObjects. */
    private GameObject[][] grid = new GameObject[7][7];
    /** 2D array storing the state (Concealed, Secured, Destroyed) of each tile. */
    private SquareState[][] squareStates = new SquareState[7][7];
    /** 2D array storing the type (Mark) of each tile for quick reference. */
    private SquareMark[][] squareMarks = new SquareMark[7][7];
    /** Reference to the UI pane for refreshing the game board. */
    private FruitSquarePane uiPane;
    /** List of all GameObjects currently on the board. */
    private ArrayList<GameObject> board;

    private int points = 0;
    private int coins = 0;
    /** Unpaid score toward the next coin in Hard mode. */
    private int coinPointRemainder = 0;
    private int turns = 0;
    /** The selected rules persist when the player restarts a run. */
    private DifficultyMode difficultyMode = DifficultyMode.NORMAL;
    /** Counter for Pomelo (T2) stack multiplier. */
    private int T2 = 0;
    /** Flag for Peach (T6) special scoring logic. */
    private boolean T6;
    /** Buff: Increases score by 1.5x (from Pineapple). */
    private boolean pointFive;
    /** Debuff: Decreases score by 0.5x (from Papaya). */
    private boolean half;
    /** Protection against bomb chain reactions (from Pear). */
    private boolean bombProtection;
    private boolean isGameEnd;
    private boolean isUsingSpecial;
    private boolean beerProtection;

    // Upgrade flags for different shovel modes
    private boolean isMinesUpgrade;
    private boolean isAnchorUpgrade;
    private boolean isTreasureUpgrade;

    /** Current active shovel tool. Defaults to MINES. */
    private ShovelMode shovelMode = ShovelMode.MINES;
    private SpecialShovelMode specialShovelMode = SpecialShovelMode.REVEALTILE;
    private static GameLogic instance = null;
    private Random random = new Random();

    /** List of active power-up identifiers for UI display. */
    private ArrayList<String> powerUpList;
    /** Summary map tracking the count of each item type found. */
    private HashMap<SquareMark, Integer> summary;

    /**
     * Constructs a new GameLogic instance and initializes a new game session.
     */
    public GameLogic(){
        newGame();
    }

    /**
     * Resets all game variables, clears power-ups, and initializes a fresh board.
     */
    public void newGame(){
        isGameEnd = pointFive = half = bombProtection = T6 = isUsingSpecial = beerProtection
                = isMinesUpgrade = isAnchorUpgrade = isTreasureUpgrade = false;
        coins = points = T2 = coinPointRemainder = 0;
        turns = difficultyMode.getStartingTurns();
        board = initializeBoard();
        powerUpList = new ArrayList<>();
        summary = new HashMap<>();
    }

    /**
     * Populates the 7x7 grid with a shuffled set of fruits and items.
     * <p>
     * Item distribution: 10 Bombs, 5 Beers, 10 Plums, 8 Pomelos, 4 Pumpkins,
     * 4 Pineapples, 3 Pears, 2 Peaches, 2 Papayas, and 1 Pomegranate.
     * </p>
     * @return A list of GameObjects used to populate the board.
     */
    public ArrayList<GameObject> initializeBoard(){
        ArrayList<GameObject> board = new ArrayList<>();
        for(int i=0;i<10;i++) board.add(new Bomb());
        for(int i=0;i<5;i++) board.add((new Beer()));
        for(int i=0;i<10;i++) board.add(new Plum());
        for(int i=0;i<8;i++) board.add(new Pomelo());
        for(int i=0;i<4;i++) board.add(new Pumpkin());
        for(int i=0;i<4;i++) board.add(new Pineapple());
        for(int i=0;i<3;i++) board.add(new Pear());
        for(int i=0;i<2;i++) board.add(new Peach());
        for(int i=0;i<2;i++) board.add(new Papaya());
        board.add(new Pomegranate());
        Collections.shuffle(board, this.random);
        int counter = 0;
        for(int i=0;i<7;i++){
            for(int j=0;j<7;j++){
                GameObject obj = board.get(counter++);
                obj.setX(i);
                obj.setY(j);
                grid[i][j] = obj;
                squareStates[i][j] = SquareState.CONCEALED;
                squareMarks[i][j] = obj.getMark();
            }
        }
        if(uiPane!=null){
            uiPane.refreshAll();
            uiPane.clearAllDraft();
            uiPane.setCursorImage();
        }
        return board;
    }

    /**
     * @return String representation of the current shovel mode.
     */
    public String getShovelModeName(){
        if(shovelMode==ShovelMode.MINES)
            return "Mines";
        else if(shovelMode==ShovelMode.ANCHOR)
            return "Anchor";
        else if(shovelMode==ShovelMode.TREASURE)
            return "Treasure";
        else return "Unknown";
    }

    /**
     * Checks if the game has reached its turn limit.
     * @return true if no turns are left.
     */
    public boolean checkGameEnd(){
        return turns <= 0;
    }

    /**
     * Upgraded Mines Mode: Highlights all bombs in the 3x3 area around (x, y).
     * @param x Grid X coordinate.
     * @param y Grid Y coordinate.
     */
    public void upgradeMinesMode(int x,int y){
        for(int i=x-1;i<=x+1;i++){
            for(int j=y-1;j<=y+1;j++){
                if(!(i==x && j==y) && ((0<=i && i<=6)&&(0<=j && j<=6))){
                    if(squareMarks[i][j] == SquareMark.BOMB){
                        uiPane.getSquare(i,j).drawDraft(SquareMark.BOMB);
                    }
                }
            }
        }
    }

    /**
     * Standard Mines Mode: Counts hidden bombs in the 3x3 area around (x, y).
     * @param x Grid X coordinate.
     * @param y Grid Y coordinate.
     * @return Total count of bombs in the proximity.
     */
    public int minesMode(int x, int y){
        int count = 0;
        for(int i=x-1;i<=x+1;i++){
            for(int j=y-1;j<=y+1;j++){
                if(!(i==x && j==y) && ((0<=i && i<=6)&&(0<=j && j<=6))){
                    if(squareMarks[i][j] == SquareMark.BOMB) count++;
                }
            }
        }
        return count;
    }

    /**
     * Upgraded Anchor Mode: Reveals drafts of all fruits in the 3x3 area.
     * @param x Grid X coordinate.
     * @param y Grid Y coordinate.
     */
    public void upgradeAnchorMode(int x,int y){
        for(int i=x-1;i<=x+1;i++){
            for(int j=y-1;j<=y+1;j++){
                if(!(i==x && j==y) && ((0<=i && i<=6)&&(0<=j && j<=6))){
                    if(!grid[i][j].isRevealed() &&
                            squareMarks[i][j]!=SquareMark.BEER && squareMarks[i][j]!=SquareMark.BOMB){
                        uiPane.getSquare(i,j).drawDraft(squareMarks[i][j]);
                    }
                }
            }
        }
    }

    /**
     * Standard Anchor Mode: Finds the coordinate of the lowest-value fruit in the 3x3 area.
     * @param x Grid X coordinate.
     * @param y Grid Y coordinate.
     * @return Point of the lowest-value fruit, or null if none found.
     */
    public Point anchorMode(int x, int y){
        Point ans = null;
        int minPoint = Integer.MAX_VALUE;
        for(int i=x-1;i<=x+1;i++){
            for(int j=y-1;j<=y+1;j++){
                if(!(i==x && j==y) && ((0<=i && i<=6)&&(0<=j && j<=6))){
                    if(!grid[i][j].isRevealed() && !squareStates[i][j].equals(SquareState.DESTROYED) &&
                            squareMarks[i][j]!=SquareMark.BEER && squareMarks[i][j]!=SquareMark.BOMB){
                        int point;
                        if(grid[i][j] instanceof Pomelo){
                            point = 100*getT2();
                        }else{
                            point = grid[i][j].getPoints();
                        }
                        if(point < minPoint){
                            minPoint = point;
                            ans = new Point(i,j);
                        }
                    }
                }
            }
        }
        return ans;
    }

    /**
     * Upgraded Treasure Mode: Finds the coordinate of the highest-value fruit in the 3x3 area.
     * @param x Grid X coordinate.
     * @param y Grid Y coordinate.
     * @return Point of the highest-value fruit, or null if none found.
     */
    public Point upgradeTreasureMode(int x,int y){
        Point ans = null;
        int maxPoint = Integer.MIN_VALUE;
        for(int i=x-1;i<=x+1;i++){
            for(int j=y-1;j<=y+1;j++){
                if(!(i==x && j==y) && ((0<=i && i<=6)&&(0<=j && j<=6))){
                    if(!grid[i][j].isRevealed() &&
                            squareMarks[i][j]!=SquareMark.BEER && squareMarks[i][j]!=SquareMark.BOMB){
                        int point = grid[i][j].getPoints();
                        if(point > maxPoint){
                            maxPoint = point;
                            ans = new Point(i,j);
                        }
                    }
                }
            }
        }
        return ans;
    }

    /**
     * Standard Treasure Mode: Identifies the type of the highest-value fruit in the 3x3 area.
     * @param x Grid X coordinate.
     * @param y Grid Y coordinate.
     * @return SquareMark of the highest-value fruit, or null if none found.
     */
    public SquareMark treasureMode(int x, int y){
        SquareMark ans = null;
        int maxPoint = -1;
        for(int i=x-1;i<=x+1;i++){
            for(int j=y-1;j<=y+1;j++){
                if(!(i==x && j==y) && ((0<=i && i<=6)&&(0<=j && j<=6))){
                    if(squareStates[i][j]==SquareState.CONCEALED &&
                            squareMarks[i][j]!=SquareMark.BEER && squareMarks[i][j]!=SquareMark.BOMB){
                        int point = grid[i][j].getPoints();
                        if(point > maxPoint){
                            maxPoint = point;
                            ans = squareMarks[i][j];
                        }
                    }
                }
            }
        }
        return ans;
    }

    /**
     * Triggers a bomb explosion at (x, y), destroying adjacent fruits.
     * @param x X coordinate of the bomb.
     * @param y Y coordinate of the bomb.
     */
    public void bombTrigger(int x, int y){
        for(int i=x-1;i<=x+1;i++){
            for(int j=y-1;j<=y+1;j++){
                if(!(i==x && j==y) && ((0<=i && i<=6)&&(0<=j && j<=6))){
                    if(!grid[i][j].isRevealed() &&
                            squareMarks[i][j]!=SquareMark.BEER && squareMarks[i][j]!=SquareMark.BOMB){
                        squareStates[i][j] = SquareState.DESTROYED;
                    }
                }
            }
        }
    }

    public void pointAdd(int n){ points+=n; }
    public void pointSub(int n){ points-=n; }

    /** Awards whole coins for scored points, retaining partial Hard-mode credit across digs. */
    public void awardCoinsForPoints(int earnedPoints) {
        if (difficultyMode == DifficultyMode.HARD) {
            int total = coinPointRemainder + earnedPoints;
            setCoins(coins + total / difficultyMode.getPointsPerCoin());
            coinPointRemainder = total % difficultyMode.getPointsPerCoin();
        } else {
            // Preserve the existing per-dig rounding in Normal and Easy.
            setCoins(coins + earnedPoints / difficultyMode.getPointsPerCoin());
        }
    }

    /**
     * Retrieves the Singleton instance of GameLogic.
     * @return The active GameLogic instance.
     */
    public static GameLogic getInstance() {
        if(instance == null){
            instance = new GameLogic();
        }
        return instance;
    }

    /**
     * Updates the state of a tile and reveals its object if secured or destroyed.
     * @param x Grid X.
     * @param y Grid Y.
     * @param state New SquareState.
     */
    public void updateState(int x, int y, SquareState state){
        squareStates[x][y] = state;
        if(state == SquareState.SECURED || state == SquareState.DESTROYED){
            if(grid[x][y]!=null) grid[x][y].setRevealed(true);
        }
    }

    // --- Getters and Setters ---

    public int getPoints() { return points; }
    public void setPoints(int points) { this.points = points; }
    public int getCoins() { return coins; }
    public int getCoinPointsTowardNext() { return coinPointRemainder; }
    public void setCoins(int coins) { this.coins = Math.max(0, coins); }
    public GameObject[][] getGrid() { return grid; }
    public void setGrid(GameObject obj,int x,int y) { this.grid[x][y] = obj; }
    public SquareState[][] getSquareStates() { return squareStates; }
    public void setSquareStates(SquareState state,int x,int y) { this.squareStates[x][y] = state; }
    public SquareMark[][] getSquareMarks() { return squareMarks; }

    /**
     * Factory method to create a new GameObject based on the mark at (x, y).
     * @param x Grid X.
     * @param y Grid Y.
     * @return New instance of the fruit/item object.
     */
    public GameObject getFruitByMarks(int x, int y) {
        SquareMark mark = squareMarks[x][y];
        return switch (mark) {
            case BEER        -> new Beer();
            case BOMB        -> new Bomb();
            case PAPAYA      -> new Papaya();
            case PEACH       -> new Peach();
            case PEAR        -> new Pear();
            case PINEAPPLE   -> new Pineapple();
            case PLUM        -> new Plum();
            case POMEGRANATE -> new Pomegranate();
            case POMELO      -> new Pomelo();
            case PUMPKIN     -> new Pumpkin();
            default          -> null;
        };
    }

    public void setSquareMarks(SquareMark mark,int x,int y) { this.squareMarks[x][y] = mark;}
    public ShovelMode getShovelMode() { return shovelMode; }
    public void setShovelMode(ShovelMode shovelMode){
        this.shovelMode = shovelMode;
        uiPane.setCursorImage();
    }
    public SpecialShovelMode getSpecialShovelMode() { return specialShovelMode; }
    public void setSpecialShovelMode(SpecialShovelMode specialShovelMode) { this.specialShovelMode = specialShovelMode; }

    /** Increments Pomelo stack counter and updates UI. */
    public void T2plus(){
        T2++;
        powerUpList.add("t2");
        ControlPane.getInstance().updatePowerUpPane();
    }
    public int getT2() { return T2; }

    public boolean isPointFive() { return pointFive; }
    public void setPointFive(boolean pointFive) {
        this.pointFive = pointFive;
        if(pointFive) { if (!powerUpList.contains("pointFive")) powerUpList.add("pointFive"); }
        else { powerUpList.remove("pointFive"); }
        ControlPane.getInstance().updatePowerUpPane();
    }

    public boolean isHalf() { return half; }
    public void setHalf(boolean half) {
        this.half = half;
        if(half) { if (!powerUpList.contains("half")) powerUpList.add("half"); }
        else { powerUpList.remove("half"); }
        ControlPane.getInstance().updatePowerUpPane();
    }

    public boolean isBombProtection() { return bombProtection; }
    public void setBombProtection(boolean bombProtection) {
        this.bombProtection = bombProtection;
        if(bombProtection) { if (!powerUpList.contains("bombProtection")) powerUpList.add("bombProtection"); }
        else { powerUpList.remove("bombProtection"); }
        ControlPane.getInstance().updatePowerUpPane();
    }

    public boolean isT6() { return T6; }
    public void setT6(boolean t6) {
        T6 = t6;
        if(!powerUpList.contains("t6")) powerUpList.add("t6");
        ControlPane.getInstance().updatePowerUpPane();
    }

    public void turnUse(){ setTurns(getTurns() - 1); }
    public void setUiPane(FruitSquarePane uiPane) { this.uiPane = uiPane; }
    public int getTurns() { return turns; }
    public void setTurns(int turns) { this.turns = Math.max(0,turns); }
    public DifficultyMode getDifficultyMode() { return difficultyMode; }
    public void setDifficultyMode(DifficultyMode difficultyMode) {
        DifficultyMode selectedMode = Objects.requireNonNull(difficultyMode);
        if (this.difficultyMode != selectedMode) coinPointRemainder = 0;
        this.difficultyMode = selectedMode;
    }
    public FruitSquarePane getUiPane() { return uiPane; }
    public ArrayList<String> getPowerUpList() { return powerUpList; }
    public void setPowerUpList(ArrayList<String> powerUpList) { this.powerUpList = powerUpList; }
    public ArrayList<GameObject> getBoard() { return board; }
    public void setBoard(ArrayList<GameObject> board) { this.board = board; }
    public boolean isUsingSpecial() { return isUsingSpecial; }
    public void setUsingSpecial(boolean usingSpecial) {
        isUsingSpecial = usingSpecial;
        uiPane.setCursorImage();
    }

    public boolean isBeerProtection() { return beerProtection; }
    public void setBeerProtection(boolean beerProtection) {
        this.beerProtection = beerProtection;
        if(!powerUpList.contains("beerProtection") && beerProtection) powerUpList.add("beerProtection");
        else powerUpList.remove("beerProtection");
        ControlPane.getInstance().updatePowerUpPane();
    }

    public void setGameEnd(boolean gameEnd) { isGameEnd = gameEnd; }
    public boolean isTreasureUpgrade() { return isTreasureUpgrade; }
    public void setTreasureUpgrade(boolean treasureUpgrade) { isTreasureUpgrade = treasureUpgrade; }
    public boolean isAnchorUpgrade() { return isAnchorUpgrade; }
    public void setAnchorUpgrade(boolean anchorUpgrade) { isAnchorUpgrade = anchorUpgrade; }
    public boolean isMinesUpgrade() { return isMinesUpgrade; }
    public void setMinesUpgrade(boolean minesUpgrade) { isMinesUpgrade = minesUpgrade; }
    public void setRandom(Random random) { this.random = random; }
    public HashMap<SquareMark, Integer> getSummary() { return summary; }
    public void setSummary(SquareMark s, int n) { this.summary.put(s, summary.getOrDefault(s,0)+n); }
}
