public class Stock extends Asset {
    final private String sector;

    public Stock(String name, Double price, String ticker, String sector, String isin){
        super(price, name, isin, ticker);
        this.sector = sector;
    }

    public String getSector(){
        return this.sector;
    }

}
