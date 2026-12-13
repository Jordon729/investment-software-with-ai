import java.time.LocalDateTime;
public abstract class Asset {
    final private String name;
    private double currentPrice;
    final private String isin;
    private LocalDateTime lastaccessed;
    public Asset(double price, String name, String isin){
        this.currentPrice = price;
        this.name = name;
        this.isin = isin;
        this.lastaccessed = LocalDateTime.now();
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
    public LocalDateTime getLastaccessed(){
        return lastaccessed;
    }
}
