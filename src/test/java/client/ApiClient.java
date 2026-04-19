package client;

import io.restassured.response.Response;

public class ApiClient {
    public static Response post(String endpoint, Object body) {
        return RequestBuilder.getRequest()
                .body(body)
                .post(endpoint);
    }

    public static Response get(String endpoint) {
        return RequestBuilder.getRequest()
                .get(endpoint);
    }

    public static Response put(String endpoint, Object body) {
        return RequestBuilder.getRequest()
                .body(body)
                .put(endpoint);
    }

    public static Response delete(String endpoint) {
        return RequestBuilder.getRequest()
                .delete(endpoint);
    }
}
