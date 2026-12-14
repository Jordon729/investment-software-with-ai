import com.twelvedata.client.ApiClient;
import com.twelvedata.client.ApiException;
import com.twelvedata.client.Twelvedata;
import com.twelvedata.client.api.MarketDataApi;

import java.time.LocalDateTime;

public class MarketDataService {
    private final ApiClient client;
    private final MarketDataApi api;

    public MarketDataService(){
        this.client = Twelvedata.newApiClient("9dd0ac876df64de8830ebc534b092b83");
        this.api = new MarketDataApi(client);
    }
    public void refreshvalue(Asset a) throws ApiException {
        if (checkrefreshvalue(a)){
            runrefreshvalue(a);
        }
    }
    public Boolean checkrefreshvalue(Asset a) {
        LocalDateTime twohrsago = LocalDateTime.now().minusHours(2);
        if (a.getCurrentPrice() == null) {
            return true;
        }
        return a.getLastaccessed().isBefore(twohrsago);
    }

    public void runrefreshvalue(Asset a) throws ApiException {
        var response = api.getPrice(
                MarketDataApi.APIGetPriceRequest.newBuilder()
                        .symbol(a.getTicker())
                        .build());
        a.setCurrentPrice(Double.parseDouble(response.getPrice()));
    }
}

