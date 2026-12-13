import java.util.ArrayList;
import com.twelvedata.client.ApiClient;
import com.twelvedata.client.Twelvedata;
import com.twelvedata.client.api.MarketDataApi;
import com.twelvedata.client.api.MarketDataApi.APIGetTimeSeriesRequest;
import com.twelvedata.client.errors.TwelvedataApiException;
import com.twelvedata.client.model.GetTimeSeries200Response;
import com.twelvedata.client.model.IntervalEnum;

public class Main {
    public static void main(String[] args) {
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
        ApiClient client = Twelvedata.newApiClient("9dd0ac876df64de8830ebc534b092b83"); // defaults to System.getenv("TWELVEDATA_API_KEY")
        MarketDataApi api = new MarketDataApi(client);

        try {
            GetTimeSeries200Response response = api.getTimeSeries(
                    APIGetTimeSeriesRequest.newBuilder()
                            .interval(IntervalEnum._1DAY)
                            .symbol("AAPL")
                            .outputsize(5L)
                            .build()
            );
            System.out.println(response);
        } catch (TwelvedataApiException e) {
            System.out.println("API error [" + e.getStatusCode() + "]: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e);
        }
    }
}
