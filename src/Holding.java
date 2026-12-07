public class Holding {
    private int quantity;
    final private Asset asset;
    public Holding(int q, Asset s){
        this.quantity = q;
        this.asset = s;
    }
    public int getQuantity(){
        return this.quantity;
    }

    public Asset getAsset(){
        return this.asset;
    }
    protected void changeQuantity(int increase){
        this.quantity += increase;
    }
    protected void changeCurrentPrice(double p){
        this.asset.setCurrentPrice(p);
    }
}
