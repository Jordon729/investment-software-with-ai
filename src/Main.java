import java.util.ArrayList;
import com.twelvedata.client.ApiClient;
import com.twelvedata.client.Twelvedata;
import com.twelvedata.client.api.MarketDataApi;
import com.twelvedata.client.api.MarketDataApi.APIGetTimeSeriesRequest;
import com.twelvedata.client.errors.TwelvedataApiException;
import com.twelvedata.client.model.GetTimeSeries200Response;
import com.twelvedata.client.model.IntervalEnum;

public class Main {
    public static void main(String[] args) throws Exception{
        IO.println("hello");
        Portfolio x = new Portfolio("Jordon");
        MarketDataService marketDataService = new MarketDataService();
        x.addHolding(new Holding(2, new Stock("Apple",
                null, "AAPL", "Technology", "US0378331005")));
        for(Holding i: x.getAssets()){
            if (marketDataService.checkrefreshvalue(i.getAsset())){
                marketDataService.refreshvalue(i.getAsset());
                IO.println(i.getAsset().getCurrentPrice());
            }
        }
        x.sell("US0378331005", 2, marketDataService);
        IO.println(x.getCash());
        // make the sqlite database so we can use just the name to get all the data like ticker and isin etc.
    }
}




/*
        Portfolio jordon = new Portfolio("jordon");
        jordon.changeCash(100);
        System.out.println(jordon.getCash());
        jordon.addHolding(new Holding(5, new Bond("NVIDIA", 100.0, 105.0, 0.05, 4, "US67066G1040")));
        ArrayList<Holding> holdings = jordon.getAssets();
        for (Holding i: holdings){
            System.out.println(Integer.toString(i.getQuantity()) + i.getAsset().getName());
        }
        jordon.addHolding(new Holding(4, new Stock("jane", 100.0, "jn", "tech", "idek")));
        for (Holding i: holdings){
            System.out.println(Integer.toString(i.getQuantity()) + i.getAsset().getName());
        }
        jordon.addHolding(new Holding(4, new Bond("idk", 100.0, 105.0, 0.05, 4, "bruh")));
        for (Holding i: holdings){
            System.out.println(Integer.toString(i.getQuantity()) + i.getAsset().getName());
        }
        jordon.addHolding(new Holding(4, new Bond("NVIDIA", 100.0, 105.0, 0.05, 4, "US67066G1040")));
        for (Holding i: holdings){
            System.out.println(Integer.toString(i.getQuantity()) + i.getAsset().getName());
        }
        */