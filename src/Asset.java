import java.time.LocalDateTime;
public abstract class Asset {
    final private String name;
    private Double currentPrice;
    final private String isin;
    private LocalDateTime lastaccessed;
    final private String ticker;
    public Asset(Double price, String name, String isin, String ticker){
        this.currentPrice = price;
        this.name = name;
        this.isin = isin;
        this.lastaccessed = LocalDateTime.now() ;
        this.ticker = ticker;
    }
    public String getTicker(){
        return this.ticker;
    }
    void setCurrentPrice(double p) {
        this.currentPrice = p;
        this.lastaccessed = LocalDateTime.now();
    }
    public String getIsin(){
        return this.isin;
    }
    public String getName(){
        return this.name;
    }
    public Double getCurrentPrice(){
        return this.currentPrice;
    }
    public LocalDateTime getLastaccessed(){
        return lastaccessed;
    }
}
