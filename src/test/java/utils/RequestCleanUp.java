package utils;

import auth.TokenManager;
import client.RequestBuilder;

public class RequestCleanUp {
    public static void clean() {
        RequestBuilder.reset();
        TokenManager.clear();
    }
}
