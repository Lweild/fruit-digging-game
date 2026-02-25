package logic;

import base.GameObject;
import javafx.application.Platform;
import model.Beer;
import model.Papaya;
import model.Pear;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Objects;
import java.util.Random;

public class GameLogicTest {
    private static GameLogic logic;

    @BeforeAll
    public static void setupOnce(){
        try{
            Platform.startup(() -> {});
        }
        catch (IllegalStateException e) {
            throw new RuntimeException(e);
        }

        logic = GameLogic.getInstance();
    }
    @BeforeEach
    public void setup(){
        logic.setRandom(new Random(67));
        logic.newGame();
    }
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

}
