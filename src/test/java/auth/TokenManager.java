package auth;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class TokenManager {
    private static ThreadLocal<String> token = new ThreadLocal<>();
    private static ThreadLocal<Long> expiry = new ThreadLocal<>();
    public static String getToken() {
        if (token.get() == null || System.currentTimeMillis() > expiry.get()) {
            refreshToken();
        }
        return token.get();
    }
    private static void refreshToken() {
        //mock api to get auth token
        Response res = given()
                .baseUri("http://localhost:9090")
                .post("/login");
        token.set(res.jsonPath().getString("token"));
        expiry.set(System.currentTimeMillis() + 300000);
    }
    public static void clear() {
        token.remove();
    }
}
