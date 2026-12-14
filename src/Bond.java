public class Bond extends Asset{
    final private double faceValue;
    final private double issuePrice;
    final private double couponRate;
    final private int maturity;

    public Bond(String n, Double p, double fv, double cr, int m, String isin, String ticker){
        super(p, n, isin, ticker);
        this.faceValue = fv;
        this.issuePrice = p;
        this.couponRate = cr;
        this.maturity = m;
    }

    public double getFaceValue() {
        return faceValue;
    }

    public double getIssuePrice() {
        return issuePrice;
    }

    public int getMaturity() {
        return maturity;
    }

    public double getCouponRate() {
        return couponRate;
    }
    public double getAnnualCoupon(){
        return couponRate * getFaceValue() / 100;
    }
}
