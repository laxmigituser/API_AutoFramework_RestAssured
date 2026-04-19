package client;

import auth.TokenManager;
import config.ConfigReader;
import io.restassured.specification.RequestSpecification;
import utils.ExtentRestAssuredFilter;

import static io.restassured.RestAssured.given;

public class RequestBuilder {

    public static RequestSpecification getRequest() {

        try {
            return given()
                    .baseUri(ConfigReader.getPropertyValueByKey("base.url"))
                    .header("Authorization", "Bearer " + TokenManager.getToken())
                    .contentType("application/json")
                    .filter(new ExtentRestAssuredFilter()); // attach reporting
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void reset(){

    }
}
