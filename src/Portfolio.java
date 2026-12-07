import java.util.ArrayList;

public class Portfolio {
    final String name;
    private double cash;
    private final ArrayList<Holding> assets;

    public Portfolio(String n){
        assets = new ArrayList<>();
        this.name = n;
        this.cash = 0;
    }

    public void addHolding(Holding h){
        String isin = h.getAsset().getIsin();
        for (Holding iterhol: this.assets) {
            if (isin.equals((iterhol.getAsset()).getIsin())) {
                iterhol.changeQuantity(h.getQuantity());
                return;
            }
        }

        this.assets.add(h);


    }
    public void changeCash(double increase){
        this.cash += increase;
    }

    public ArrayList<Holding> getAssets(){
        return this.assets;
    }

    public double getCash(){
        return this.cash;
    }
}


