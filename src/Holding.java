public class Holding {
    private int quantity;
    final private Asset asset;
    public Holding(int quantity, Asset asset){
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        this.quantity = quantity;
        this.asset = asset;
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
