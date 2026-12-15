package gui.controlPane.shop.itemInShop;

import base.LinearInflationItem;
import logic.GameLogic;
import logic.SpecialShovelMode;

/**
 * Represents a shop item that reveals the content of a hidden tile.
 * <p>
 * This item uses linear inflation, starting free in Easy and Normal or at
 * 5 coins in Hard, then increasing by 5 coins per purchase when enabled.
 * </p>
 */
public class RevealATile extends LinearInflationItem {
    /**
     * Constructs the RevealATile item using the selected mode's starting price.
     */
    public RevealATile(){
        super("Reveal Tile", GameLogic.getInstance().getDifficultyMode().getRevealTileStartingPrice(), 5);
    }

    /**
     * Sets the {@link GameLogic} to a special state using {@link SpecialShovelMode#REVEALTILE}.
     */
    public void usePower(){
        GameLogic.getInstance().setUsingSpecial(true);
        GameLogic.getInstance().setSpecialShovelMode(SpecialShovelMode.REVEALTILE);
    }

    /**
     * This item can only be used if the player is not already in a special mode.
     * @return true if no special mode is currently active.
     */
    public boolean canUse(){
        return !GameLogic.getInstance().isUsingSpecial();
    }
}
