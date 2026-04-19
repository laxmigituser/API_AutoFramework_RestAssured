package wiremock;

import com.github.tomakehurst.wiremock.WireMockServer;
import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class MockServer {
    private static WireMockServer server;
    public static void start() {
        server = new WireMockServer(9090);
        server.start();

        configureFor("localhost", 9090);

        stubFor(post(urlEqualTo("/login"))
                .willReturn(aResponse().withStatus(200)
                        .withBody("{\"token\":\"abc123\"}")));

        stubFor(post(urlEqualTo("/orders"))
                .willReturn(aResponse()
                        .withStatus(201)
                        .withHeader("Content-Type", "application/json")
                        .withBodyFile("create-order-response.json")));

        stubFor(get(urlEqualTo("/orders"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBodyFile("get-orders-response.json")));

        stubFor(get(urlPathMatching("/orders/\\d+"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBodyFile("get-order-response.json")));

        stubFor(put(urlPathMatching("/orders/\\d+"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBodyFile("update-order-response.json")));

        stubFor(delete(urlPathMatching("/orders/\\d+"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBodyFile("cancel-order-response.json")));

    }

    public static void stop() {
        server.stop();
    }
}
