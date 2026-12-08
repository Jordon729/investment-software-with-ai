public class Stock extends Asset {
    final private String ticker;
    final private String sector;

    public Stock(String name, double price, String ticker, String sector, String isin){
        super(price, name, isin);
        this.ticker = ticker;
        this.sector = sector;
    }

    public String getTicker(){
        return this.ticker;
    }

    public String getSector(){
        return this.sector;
    }

}
