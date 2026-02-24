package logic;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;

public class GameLogicTest {
    private static GameLogic logic;

    @BeforeAll
    public static void setupOnce(){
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
}
