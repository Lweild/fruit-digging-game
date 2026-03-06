package base;

/**
 * An interface for items that experience price increases (inflation) upon purchase in the shop.
 */
public interface Inflationable {

    /**
     * Increases the shop price of the item when it is purchased.
     * @return The new updated price of the item.
     */
    int addPrice();
}