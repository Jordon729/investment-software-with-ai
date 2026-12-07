public class Bond extends Asset{
    final private double faceValue;
    final private double issuePrice;
    final private double couponRate;
    final private int maturity;

    public Bond(String n, double p, double fv, double cr, int m, String isin){
        super(p, n, isin);
        this.faceValue = fv;
        this.issuePrice = p;
        this.couponRate = cr;
        this.maturity = m;
    }


    // make getters for facevalue, issueprice, couponrate, maturity, annual coupon
    // setters for current value
}
