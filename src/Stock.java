public class Stock extends Asset {
    final private String ticker;
    final private String sector;

    public Stock(String n, double p, String t, String sec, String isin){
        super(p, n, isin);
        this.ticker = t;
        this.sector = sec;
    }

    public String getTicker(){
        return this.ticker;
    }

    public String getSector(){
        return this.sector;
    }

}
