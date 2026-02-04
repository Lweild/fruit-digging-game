package logic;

import model.GameObject;

public class GameLogic {
    private GameObject[][] grid = new GameObject[7][7];
    private SquareState[][] squareStates = new SquareState[7][7];
    //private SquareMark[][] squareMarks = new SquareMark[7][7];
    private int points = 0;
    private int turns = 0;
    private boolean isGameEnd;
    private ShovelMode shovelMode = ShovelMode.MINES;
    private static GameLogic instance = null;

    public GameLogic(){

    }

    public void cycleShovelMode(){
        ShovelMode[] modes = ShovelMode.values();
        int next = (shovelMode.ordinal()+1) % modes.length;
        shovelMode = modes[next];

    }
    public String getShovelModeName(){
        if(shovelMode==ShovelMode.MINES)
            return "Mines";
        else if(shovelMode==ShovelMode.ANCHOR)
            return "Anchor";
        else if(shovelMode==ShovelMode.TREASURE)
            return "Treasure";
        else return "Unknown";
    }
    public boolean checkGameEnd(){
        return turns >= 15;
    }



    public static GameLogic getInstance() {
        if(instance == null){
            instance = new GameLogic();
        }
        return instance;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}
