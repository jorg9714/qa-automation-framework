package api.auth;

import io.restassured.specification.RequestSpecification;

public class BearerTokenAuth implements AuthStrategy {
    private final String token;

    public BearerTokenAuth(String token) {
        this.token = token;
    }

    @Override
    public RequestSpecification apply(RequestSpecification req) {
        return req.header("Authorization", "Bearer " + token);
    }
}
