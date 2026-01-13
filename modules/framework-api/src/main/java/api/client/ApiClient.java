package api.client;

import api.auth.AuthStrategy;
import api.config.ApiSettings;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApiClient {

    private static final Logger log = LoggerFactory.getLogger(ApiClient.class);
    private final AuthStrategy auth;

    public ApiClient(AuthStrategy auth) {
        this.auth = auth == null ? AuthStrategy.none() : auth;
        RestAssured.baseURI = ApiSettings.baseUrl();
    }

    public RequestSpecification given() {
        RequestSpecification req = RestAssured.given()
                .header("Accept", "application/json")
                .header("Content-Type", "application/json");

        // Auth hook
        req = auth.apply(req);

        // Optional request logging
        if (ApiSettings.logRequests()) {
            log.info("API_LOG_REQUESTS=true -> logging requests");
            req.filter(new RequestLoggingFilter());
        }
        return req;
    }
}
