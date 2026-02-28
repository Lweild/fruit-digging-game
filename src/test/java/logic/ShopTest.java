package logic;

import base.BaseTest;
import base.GameObject;
import base.Item;
import gui.controlPane.shop.itemInShop.*;
import gui.mainGamePane.FruitSquare;
import model.Beer;
import model.Bomb;
import model.Plum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ShopTest extends BaseTest {
    Item AddTurn, AnUp, BeerProt, BombProt, X15,
            D05, MiUp, Recov, Reset, Reveal,
    RevealDes, TreUp, UpFruit;
    @BeforeEach
    public void setUpPower(){
    AddTurn = new AddingOneTurn();  //
    AnUp = new AnchorShovelUpgrade(); //
    BeerProt = new BuyBeerProtection(); //
    BombProt = new BuyBombProtection(); //
    X15 = new BuyPointFiveBuff(); //
    D05 = new DeleteTheDebuff(); //
    MiUp = new MinesShovelUpgrade();
    Recov = new RecoverDestroyedTile(); //
    Reset = new ResetBoard(); //
    Reveal = new RevealATile(); //
    RevealDes = new RevealDestroyedTile(); //
    TreUp = new TreasureShovelUpgrade(); //
    UpFruit = new UpgradeTheFruitByOneTier(); //

    }
    @Test
    public void testAddTurn(){
        AddTurn.usePower();
        assertEquals(16, logic.getTurns());
        logic.turnUse();
        logic.turnUse();
        AddTurn.usePower();
        assertEquals(15, logic.getTurns());
    }
    @Test
    public void testBeerProt(){
        BeerProt.usePower();
        assertTrue(logic.isBeerProtection());
        GameObject b = new Beer();
        logic.turnUse();
        b.onDig();
        assertEquals(14, logic.getTurns());
        assertFalse(logic.isBeerProtection());
    }
    @Test
    public void testBombProt(){
        BombProt.usePower();
        assertTrue(logic.isBombProtection());
        GameObject b = new Bomb();
        logic.turnUse();
        b.onDig();
        assertFalse(logic.isBombProtection());
    }
    @Test
    public void test15(){
        X15.usePower();
        assertTrue(logic.isPointFive());
        GameObject p = new Plum();
        p.onDig();
        assertEquals(450, logic.getPoints());
        assertFalse(logic.isPointFive());
    }
    @Test
    public void test05(){
        logic.setHalf(true);
        assertTrue(logic.isHalf());
        D05.usePower();
        assertFalse(logic.isHalf());
    }
    @Test
    public void testRecov(){
        logic.getGrid()[1][3].onDig();
        Recov.usePower();
        logic.getUiPane().getAllCells().get(2*7+3).onClickTest();
        assertEquals(SquareState.CONCEALED, logic.getSquareStates()[2][3]);
        logic.getUiPane().getAllCells().get(1*7+4).onClickTest();
        assertEquals(SquareState.DESTROYED, logic.getSquareStates()[1][4]);
    }
    @Test
    public void testReset(){
        logic.turnUse();
        logic.getGrid()[0][0].onDig();
        logic.updateState(0,0,SquareState.SECURED);
        assertEquals(SquareState.SECURED, logic.getSquareStates()[0][0]);
        logic.turnUse();
        logic.getGrid()[1][2].onDig();
        assertEquals(300, logic.getPoints());

        Reset.usePower();
        assertEquals(SquareState.CONCEALED, logic.getSquareStates()[0][0]);
        assertEquals(12, logic.getTurns());
        assertEquals(300, logic.getPoints());
    }
    @Test
    public void testReveal(){
        Reveal.usePower();
        logic.getUiPane().getAllCells().get(4*7+4).onClickTest();
        assertTrue(logic.getUiPane().getAllCells().get(4*7+4).isDraft());
    }
    @Test
    public void testRevealDes(){
        RevealDes.usePower();
        logic.getUiPane().getAllCells().get(4*7+4).onClickTest();
        assertFalse(logic.getUiPane().getAllCells().get(4*7+4).isDraft());
        logic.getGrid()[4][5].onDig();
        logic.getUiPane().getAllCells().get(4*7+4).onClickTest();
        assertTrue(logic.getUiPane().getAllCells().get(4*7+4).isDraft());
    }
    @Test
    public void testUpFruit(){
        UpFruit.usePower();
        logic.getUiPane().getAllCells().get(4*7+4).onClickTest();
        assertEquals(SquareMark.POMELO, logic.getSquareMarks()[4][4]);

        logic.getGrid()[4][1].onDig();
        UpFruit.usePower();
        logic.getUiPane().getAllCells().get(35).onClickTest();
        assertEquals(SquareMark.PAPAYA, logic.getSquareMarks()[5][0]);
    }
    @Test
    public void testMinesUpgrade(){
        MiUp.usePower();
        logic.setShovelMode(ShovelMode.MINES);
        logic.getUiPane().getAllCells().get(7+2).onClickTest();
        assertTrue(logic.getUiPane().getAllCells().get(2).isDraft());
        assertTrue(logic.getUiPane().getAllCells().get(3).isDraft());
        assertTrue(logic.getUiPane().getAllCells().get(10).isDraft());
    }
    @Test
    public void testAnchorUpgrade() {
        AnUp.usePower();
        logic.setShovelMode(ShovelMode.ANCHOR);
        logic.getUiPane().getAllCells().get(17).onClickTest();
        assertTrue(logic.getUiPane().getAllCells().get(11).isDraft());
        assertTrue(logic.getUiPane().getAllCells().get(23).isDraft());
        assertTrue(logic.getUiPane().getAllCells().get(24).isDraft());
        assertTrue(logic.getUiPane().getAllCells().get(25).isDraft());
    }
    @Test
    public void testTreasureUpgrade(){
        TreUp.usePower();
        logic.setShovelMode(ShovelMode.TREASURE);
        logic.getUiPane().getAllCells().get(8).onClickTest();
        assertTrue(logic.getUiPane().getAllCells().get(1).isDraft());
        assertFalse(logic.getUiPane().getAllCells().get(0).isDraft());
        assertFalse(logic.getUiPane().getAllCells().get(7).isDraft());
        assertFalse(logic.getUiPane().getAllCells().get(15).isDraft());
    }
}
