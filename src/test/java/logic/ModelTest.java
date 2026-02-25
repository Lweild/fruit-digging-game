package logic;

import base.BaseTest;
import base.GameObject;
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
    public void modelAbility(){
        //T1
        T1.onDig();
        assertEquals(300, logic.getPoints());
        assertEquals(3, logic.getCoins());
        //T2
        T2.onDig();
        assertEquals(400, logic.getPoints());
        assertEquals(4, logic.getCoins());
        T2.onDig();
        assertEquals(600, logic.getPoints());
        assertEquals(6, logic.getCoins());
        T2.onDig();
        T2.onDig();
        T2.onDig();
        assertEquals(1800, logic.getPoints());
        assertEquals(18, logic.getCoins());
        assertEquals(5, logic.getT2());
        //T3
        logic.setRandom(new Random(67));
        logic.newGame();
        logic.getGrid()[2][1].onDig();
        assertEquals(250, logic.getPoints());
        logic.getGrid()[1][5].onDig();
        assertEquals(400, logic.getPoints());
        //T4
        logic.getGrid()[1][1].onDig();
        assertTrue(logic.isPointFive());
        assertEquals(600, logic.getPoints());
        logic.getGrid()[0][0].onDig();
        assertEquals(1050, logic.getPoints());
        assertFalse(logic.isPointFive());
        //T5
        logic.getGrid()[6][0].onDig();
        assertEquals(1250, logic.getPoints());
        assertEquals(12, logic.getCoins());
        assertTrue(logic.isBombProtection());
        logic.getGrid()[2][0].onDig();
        assertFalse(logic.isBombProtection());
        //T6
        logic.getGrid()[5][0].onDig();
        assertEquals(1450, logic.getPoints());
        assertTrue(logic.isT6());
        logic.getGrid()[0][6].onDig();
        assertEquals(1950, logic.getPoints());
        assertFalse(logic.isT6());
        //T7
        logic.getGrid()[2][6].onDig();
        assertEquals(2750, logic.getPoints());
        assertTrue(logic.isHalf());
        logic.getGrid()[6][6].onDig();
        assertEquals(2900, logic.getPoints());
        assertFalse(logic.isHalf());
        assertEquals(28, logic.getCoins());
        //T8
        logic.getGrid()[0][1].onDig();
        assertEquals(4100, logic.getPoints());
    }
}
