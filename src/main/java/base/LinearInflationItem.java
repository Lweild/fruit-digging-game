package base;

/**
 * An abstract class for shop items that have a linear price increase (inflation) 
 * by a fixed amount after each purchase.
 */
public abstract class LinearInflationItem extends Item implements Inflationable {
    /**
     * Stores the fixed amount by which the price of this item increases per purchase.
     */
    private int inflationRate;

    /**
     * Constructs a new LinearInflationItem, initializing the item's name, 
     * initial price, and the inflation rate.
     * @param name The name of the item.
     * @param price The initial price of the item.
     * @param inflationRate The rate at which the price increases.
     */
    public LinearInflationItem(String name, int price, int inflationRate){
        super(name, price);
        setInflationRate(inflationRate);
    }

    /**
     * Increases the current price of this item by adding the fixed inflation rate.
     * Updates the item's price and returns the new value.
     * @return The updated price after applying the linear inflation.
     */
    public int addPrice(){
        int newPrice = this.getPrice() + inflationRate;
        this.setPrice(newPrice);
        return newPrice;
    }

    /**
     * Gets the current inflation rate of the item.
     * @return The inflation rate.
     */
    public int getInflationRate() {
        return inflationRate;
    }

    /**
     * Sets the inflation rate of the item, ensuring it is not negative.
     * @param inflationRate The new inflation rate to be set.
     */
    public void setInflationRate(int inflationRate) {
        this.inflationRate = Math.max(0, inflationRate);
    }
}