package logic;

import base.BaseTest;
import base.GameObject;
import gui.mainGamePane.FruitSquare;
import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class ModelTest extends BaseTest {
    GameObject T1,T2,T3,T4,T5,T6,T7,T8,Bomb,Beer;
    @BeforeEach
    public void setModel(){
        T1 = new Plum(); T2 = new Pomelo();
        T3 = new Pumpkin(); T4 = new Pineapple();
        T5 = new Pear(); T6 = new Peach();
        T7 = new Papaya(); T8 = new Pomegranate();
        Bomb = new Bomb(); Beer = new Beer();
    }
    @Test
    public void objectMark(){
        assertEquals(SquareMark.PLUM, T1.getMark());
        assertEquals(SquareMark.POMELO, T2.getMark());
        assertEquals(SquareMark.PUMPKIN, T3.getMark());
        assertEquals(SquareMark.PINEAPPLE, T4.getMark());
        assertEquals(SquareMark.PEAR, T5.getMark());
        assertEquals(SquareMark.PEACH, T6.getMark());
        assertEquals(SquareMark.PAPAYA, T7.getMark());
        assertEquals(SquareMark.POMEGRANATE, T8.getMark());
        assertEquals(SquareMark.BOMB, Bomb.getMark());
        assertEquals(SquareMark.BEER, Beer.getMark());
    }
    @Test
    public void T1Test(){
        T1.onDig();
        assertEquals(300, logic.getPoints());
        assertEquals(3, logic.getCoins());
    }
    @Test
    public void T2Test(){
        T2.onDig();
        assertEquals(100, logic.getPoints());
        assertEquals(1, logic.getCoins());
        T2.onDig();
        assertEquals(300, logic.getPoints());
        assertEquals(3, logic.getCoins());
        T2.onDig();
        T2.onDig();
        T2.onDig();
        assertEquals(1500, logic.getPoints());
        assertEquals(15, logic.getCoins());
        assertEquals(5, logic.getT2());
    }
    @Test
    public void T3Test(){
        logic.getGrid()[2][1].onDig();
        assertEquals(250, logic.getPoints());
        logic.getGrid()[1][5].onDig();
        assertEquals(400, logic.getPoints());
    }
    @Test
    public void T4Test(){
        logic.getGrid()[1][1].onDig();
        assertTrue(logic.isPointFive());
        assertEquals(200, logic.getPoints());
        logic.getGrid()[0][0].onDig();
        assertEquals(650, logic.getPoints());
        assertFalse(logic.isPointFive());
    }
    @Test
    public void T5Test(){
        T5.onDig();
        assertEquals(200, logic.getPoints());
        assertTrue(logic.isBombProtection());
        Bomb.onDig();
        assertFalse(logic.isBombProtection());
    }
    @Test
    public void T6Test(){
        T6.onDig();
        assertEquals(200, logic.getPoints());
        assertTrue(logic.isT6());
        T6.onDig();
        assertEquals(700, logic.getPoints());
    }
    @Test
    public void T7Test(){
        T7.onDig();
        assertEquals(800, logic.getPoints());
        assertTrue(logic.isHalf());
        T1.onDig();
        assertEquals(950, logic.getPoints());
        assertFalse(logic.isHalf());
        assertEquals(9, logic.getCoins());
    }
    @Test
    public void T8Test(){
        T8.onDig();
        assertEquals(1200, logic.getPoints());
    }
    @Test
    public void BeerAbility(){
        logic.turnUse();
        Beer.onDig();
        assertEquals(13, logic.getTurns());
        for(int i=0;i<4;i++){
            logic.turnUse();
            Beer.onDig();
        }
        assertEquals(5, logic.getTurns());
        logic.setTurns(1);
        logic.turnUse();
        Beer.onDig();
        assertEquals(0, logic.getTurns());
        assertTrue(logic.checkGameEnd());
        logic.setRandom(new Random(67));
        logic.newGame();
        logic.setBeerProtection(true);
        logic.turnUse();
        Beer.onDig();
        assertEquals(14, logic.getTurns());

    }
    @Test
    public void BombAbility(){
        logic.getGrid()[2][0].onDig();
        assertEquals(SquareState.DESTROYED, logic.getSquareStates()[1][0]);
        assertEquals(SquareState.DESTROYED, logic.getSquareStates()[1][1]);
        assertEquals(SquareState.DESTROYED, logic.getSquareStates()[2][1]);
        assertEquals(SquareState.CONCEALED, logic.getSquareStates()[3][0]);
        assertEquals(SquareState.CONCEALED, logic.getSquareStates()[3][1]);

        logic.setBombProtection(true);
        logic.getGrid()[0][3].onDig();
        assertEquals(SquareState.CONCEALED, logic.getSquareStates()[0][4]);
        assertEquals(SquareState.CONCEALED, logic.getSquareStates()[1][4]);
        assertFalse(logic.isBombProtection());

    }
}
