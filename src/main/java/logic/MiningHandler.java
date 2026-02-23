package logic;

import gui.controlPane.ControlPane;

public class MiningHandler {
    private static MiningHandler instance;


    public static MiningHandler getInstance(){
        if(instance == null) instance = new MiningHandler();
        return instance;
    }
}
