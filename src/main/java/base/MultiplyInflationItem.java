package base;

/**
 * An abstract class for shop items that experience a multiplicative price increase (inflation)
 * after each purchase,.
 */
public abstract class MultiplyInflationItem extends Item implements Inflationable {
    /**
     * Stores the inflation rate (multiplier) of this item.
     */
    private double inflationRate;

    /**
     * Constructs a new MultiplyInflationItem by calling the superclass constructor 
     * and setting the initial inflation rate.
     * @param name The name of the item.
     * @param price The initial price of the item.
     * @param inflationRate The multiplicative rate for price increases.
     */
    public MultiplyInflationItem(String name,int price,double inflationRate){
        super(name, price);
        setInflationRate(inflationRate);
    }

    /**
     * Updates the item's price by multiplying the current price by the inflation rate, 
     * rounding the result up to the nearest integer,.
     * @return The new updated price of the item.
     */
    public int addPrice(){
        int newPrice = (int)Math.ceil((double)this.getPrice() * inflationRate);
        this.setPrice(newPrice);
        return newPrice;
    }

    /**
     * Gets the current multiplicative inflation rate.
     * @return The inflation rate multiplier.
     */
    public double getInflationRate() {
        return inflationRate;
    }

    /**
     * Sets the inflation rate for the item, ensuring it is at least 1.0 so the price 
     * does not decrease.
     * @param inflationRate The new inflation rate multiplier.
     */
    public void setInflationRate(double inflationRate) {
        this.inflationRate = Math.max(1,inflationRate);
    }
}