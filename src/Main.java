import java.util.ArrayList;
import java.util.Arrays;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import com.twelvedata.client.ApiClient;
import com.twelvedata.client.Twelvedata;
import com.twelvedata.client.api.MarketDataApi;
import com.twelvedata.client.api.MarketDataApi.APIGetTimeSeriesRequest;
import com.twelvedata.client.errors.TwelvedataApiException;
import com.twelvedata.client.model.GetTimeSeries200Response;
import com.twelvedata.client.model.IntervalEnum;

public class Main {
    public static void main(String[] args) throws Exception{
        connect();
        // Account a = new Account("CYrZx", "I'mgoing2");
        /*
        IO.println("hello");
        Portfolio x = new Portfolio("Jordon");
        MarketDataService marketDataService = new MarketDataService();
        x.addHolding(new Holding(2, new Stock("Apple",
                null, "AAPL", "Technology", "US0378331005")));
        for(Holding i: x.getAssets()){
            marketDataService.refreshvalue(i.getAsset());
            }
        x.sell("US0378331005", 2, marketDataService);
        IO.println(x.getCash());
        // make the sqlite database so we can use just the name to get all the data like ticker and isin etc.

         */
    }
    public static void connect() {
        try
                (
                        // create a database connection
                        Connection connection = DriverManager.getConnection("jdbc:sqlite:investment.db");
                        Statement statement = connection.createStatement();
                )
        {
            statement.setQueryTimeout(30);  // set timeout to 30 sec.

            statement.executeUpdate("drop table if exists person");
            statement.executeUpdate("create table person(id integer, name string)");
            statement.executeUpdate("insert into person values(1, 'leo')");
            statement.executeUpdate("insert into person values(2, 'yui')");
            ResultSet rs = statement.executeQuery("select * from person");
            while(rs.next())
            {
                // read the result set
                System.out.println("name = " + rs.getString("name"));
                System.out.println("id = " + rs.getInt("id"));
            }
        }
        catch(SQLException e)
        {
            // if the error message is "out of memory",
            // it probably means no database file is found
            e.printStackTrace(System.err);
        }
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