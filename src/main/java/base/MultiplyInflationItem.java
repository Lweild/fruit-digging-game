package base;

public abstract class MultiplyInflationItem extends Item implements Inflationable {
    private double inflationRate;

    public MultiplyInflationItem(String name,int price,double inflationRate){
        super(name, price);
        setInflationRate(inflationRate);
    }

    public int addPrice(){
        int newPrice = (int)Math.ceil((double)this.getPrice() * inflationRate);
        this.setPrice(newPrice);
        return newPrice;
    }

    public double getInflationRate() {
        return inflationRate;
    }

    public void setInflationRate(double inflationRate) {
        this.inflationRate = Math.max(1,inflationRate);
    }
}
