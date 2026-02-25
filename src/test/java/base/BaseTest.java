package base;

import javafx.application.Platform;
import logic.GameLogic;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import java.util.Random;

public class BaseTest {
    public static GameLogic logic;

    @BeforeAll
    public static void setupOnce(){
        try{
            Platform.startup(() -> {});
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
        logic = GameLogic.getInstance();
    }
    @BeforeEach
    public void setup(){
        logic.setRandom(new Random(67));
        logic.newGame();
    }

}
