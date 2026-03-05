package base;

public abstract class LinearInflationItem extends Item implements Inflationable {
    private int inflationRate;

    public LinearInflationItem(String name, int price, int inflationRate){
        super(name, price);
        setInflationRate(inflationRate);
    }

    public int addPrice(){
        int newPrice = this.getPrice() + inflationRate;
        this.setPrice(newPrice);
        return newPrice;
    }

    public int getInflationRate() {
        return inflationRate;
    }

    public void setInflationRate(int inflationRate) {
        this.inflationRate = Math.max(0, inflationRate);
    }
}
