public abstract class Asset {
    final private String name;
    private double currentPrice;
    private String isin;
    public Asset(double p, String n, String isin){
        this.currentPrice = p;
        this.name = n;
        this.isin = isin;
    }
    void setCurrentPrice(double p) {
        this.currentPrice = p;
    }
    String getIsin(){
        return this.isin;
    }
    public String getName(){
        return this.name;
    }
    public double getCurrentPrice(){
        return this.currentPrice;
    }
}
