import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.Map;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CoinGeckoBitcoinRestAssured {

    public static void main(String[] args) {


        // Step 1: Send GET request
        Response response = RestAssured
                .given()
                .baseUri("https://api.coingecko.com")
                .basePath("/api/v3/coins/bitcoin")
                .get();

        Assert.assertEquals(response.getStatusCode(), 200, "API response status code is not 200 OK.");

        // Step 2(a): Verify There are 3 BPIs (USD, GBP, EUR) in the response
        Map<String, Object> currentPrice = response.jsonPath().getMap("market_data.current_price");
        boolean hasUSD = currentPrice.containsKey("usd");
        boolean hasGBP = currentPrice.containsKey("gbp");
        boolean hasEUR = currentPrice.containsKey("eur");

        if (hasUSD && hasGBP && hasEUR) {
            System.out.println("All the 3 BPIs (USD, GBP, EUR) are present");
        } else {
            System.out.println(" BPIs are Missing in the response!!!");
        }

        // Step 2(b): Verify market cap and total volume in the response
        Map<String, Object> marketCap = response.jsonPath().getMap("market_data.market_cap");
        Map<String, Object> totalVolume = response.jsonPath().getMap("market_data.total_volume");

        boolean validCap = marketCap.containsKey("usd") && marketCap.containsKey("gbp") && marketCap.containsKey("eur");
        boolean validVol = totalVolume.containsKey("usd") && totalVolume.containsKey("gbp") && totalVolume.containsKey("eur");

        if (validCap && validVol) {
            System.out.println("Market cap and total volume exist for USD, GBP, EUR");
        } else {
            System.out.println(" Missing market cap or volume data in the response!!!");
        }

        // Step 2(c): Verify price change percentage over last 24 hours in the response
        Double priceChange = response.jsonPath().getDouble("market_data.price_change_percentage_24h");
        if (priceChange == null) {
            System.out.println("Price change percentage is missing!!!");
        } else {
            System.out.println("24h price change percentage is : " + priceChange);
        }

        // Step 2(d): Verify homepage URL is not empty in the response
        List<String> homepageList = response.jsonPath().getList("links.homepage");
        boolean homepageValid = homepageList != null && !homepageList.isEmpty() && homepageList.getFirst() != null && !homepageList.getFirst().isEmpty();

        if (homepageValid) {
            System.out.println("Homepage URL is present: " + homepageList.getFirst());
        } else {
            System.out.println("Homepage URL is missing in the response!!!");
        }

    }
}


