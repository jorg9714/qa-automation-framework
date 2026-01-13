package api.services;

import api.client.ApiClient;
import io.restassured.response.Response;

public class HttpBinService {
    private final ApiClient client;

    public HttpBinService(ApiClient client) {
        this.client = client;
    }

    public Response status(int code) {
        return client.given()
                .when()
                .get("/status/" + code)
                .then()
                .extract().response();
    }

    public Response ip() {
        return client.given()
                .when()
                .get("/ip")
                .then()
                .extract().response();
    }
}
