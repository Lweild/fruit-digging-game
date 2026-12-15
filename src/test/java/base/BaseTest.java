package base;

import gui.mainGamePane.FruitSquarePane;
import javafx.application.Platform;
import logic.DifficultyMode;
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
            e.printStackTrace();
        }
        logic = GameLogic.getInstance();

    }
    @BeforeEach
    public void setup(){
        FruitSquarePane fruitSquarePane = new FruitSquarePane();
        logic.setUiPane(fruitSquarePane);
        logic.setRandom(new Random(67));
        logic.setDifficultyMode(DifficultyMode.NORMAL);
        logic.newGame();
    }

}
