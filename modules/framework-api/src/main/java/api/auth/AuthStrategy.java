package api.auth;

import io.restassured.specification.RequestSpecification;

public interface AuthStrategy {
    RequestSpecification apply(RequestSpecification req);

    static AuthStrategy none() {
        return req -> req;
    }
}
