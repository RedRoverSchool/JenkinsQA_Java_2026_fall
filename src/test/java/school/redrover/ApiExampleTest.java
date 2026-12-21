package school.redrover;


import com.google.common.net.HttpHeaders;
import com.google.gson.Gson;
import io.restassured.RestAssured;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ApiExampleTest {

    record Pokemon (String name, String url) {}
    record Pokemons (int count, String previous, String next, List<Pokemon> results) {}

    @Test
    public void httpTest() throws IOException, URISyntaxException, InterruptedException {
        Pokemons pokemons;

        try (HttpClient httpClient = HttpClient.newHttpClient()) {
            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(new URI("https://pokeapi.co/api/v2/pokemon"))
                    .headers(HttpHeaders.USER_AGENT, "Googlebot")
                    .GET()
                    .build();

            HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            Assert.assertEquals(httpResponse.statusCode(), 200);

            String body = httpResponse.body();
            Assert.assertNotNull(body);
            Assert.assertTrue(body.startsWith("{\"count\":1351"));

            pokemons = new Gson().fromJson(body, Pokemons.class);
        }

        Assert.assertEquals(pokemons.count, 1351);
        Assert.assertNull(pokemons.previous);
        Assert.assertEquals(pokemons.next, "https://pokeapi.co/api/v2/pokemon?offset=20&limit=20");
        Assert.assertEquals(pokemons.results.size(), 20);
        Assert.assertEquals(
                pokemons.results.getFirst(),
                new Pokemon("bulbasaur", "https://pokeapi.co/api/v2/pokemon/1/"));
    }

    @Test
    public void restAssuredTest() {
        RestAssured
                .when()
                .get("https://pokeapi.co/api/v2/pokemon")
                .then()
                .statusCode(200)
                .body("count", Matchers.equalTo(1351),
                        "results.name", Matchers.hasItems("bulbasaur", "ivysaur"));
    }
}
