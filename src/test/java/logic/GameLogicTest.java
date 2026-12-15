package logic;

import base.BaseTest;
import base.GameObject;
import javafx.application.Platform;
import model.Beer;
import model.Papaya;
import model.Pear;
import model.Plum;
import model.Pomelo;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Objects;
import java.util.Random;

public class GameLogicTest extends BaseTest {

    @Test
    public void testNewGame(){
        assertEquals(15, logic.getTurns());
        assertEquals(0, logic.getPoints());
        assertEquals(0, logic.getCoins());
    }
    @Test
    public void testTurn(){
        logic.turnUse();
        assertEquals(14, logic.getTurns());
        Beer o = new Beer();
        logic.turnUse();
        o.onDig();
        assertEquals(12, logic.getTurns());
        logic.setTurns(1);
        logic.turnUse();
        assertTrue(logic.checkGameEnd());
        assertEquals(0, logic.getTurns());
        logic.turnUse();
        assertEquals(0, logic.getTurns());
    }
    @Test
    public void testPointsAndCoins(){
        GameObject o = new Papaya();

        o.onDig();
        assertEquals(800, logic.getPoints());
        assertEquals(8, logic.getCoins());
    }

    @Test
    public void hardModeStartsWithTwelveTurnsAndPaysOneCoinPer125Points(){
        logic.setDifficultyMode(DifficultyMode.HARD);
        logic.newGame();
        assertEquals(12, logic.getTurns());

        GameObject fruit = new Plum();
        fruit.pointAfterMulti(100);
        assertEquals(0, logic.getCoins(), "100 points are 0.8 coin of progress in Hard mode");
        fruit.pointAfterMulti(25);
        assertEquals(1, logic.getCoins(), "Partial coin progress must carry between digs");

        logic.newGame();
        assertEquals(12, logic.getTurns());
        assertEquals(0, logic.getCoins());
        fruit.pointAfterMulti(25);
        assertEquals(0, logic.getCoins(), "Restart must clear partial coin progress");

        new Plum().onDig();
        assertEquals(300, logic.getPoints());
        assertEquals(2, logic.getCoins());
        new Pomelo().onDig();
        assertEquals(400, logic.getPoints());
        assertEquals(3, logic.getCoins());
    }

}
