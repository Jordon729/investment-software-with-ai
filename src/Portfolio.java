import java.util.ArrayList;

public class Portfolio {
    final String name;
    private double cash;
    private final ArrayList<Holding> assets;
    private final ArrayList<Transaction> transactions;

    public Portfolio(String name){
        this.assets = new ArrayList<>();
        this.name = name;
        this.cash = 0;
        this.transactions = new ArrayList<>();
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

    public void addTransaction(Transaction transaction){
        this.transactions.add(transaction);
    }

    public ArrayList<Transaction> getTransactions(){
        return this.transactions;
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

    public void sell(String isin, int quantity){
        for (Holding i: assets){
            if (isin.equals(i.getAsset().getIsin()) && i.getQuantity() > quantity){
                i.changeQuantity(-1 * quantity);
                this.cash += quantity * i.getAsset().getCurrentPrice();
                return;
            }
        }
        throw new RuntimeException("Asset not found");
    }
}


