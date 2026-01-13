package api.tests.smoke;

import api.auth.AuthStrategy;
import api.client.ApiClient;
import api.services.HttpBinService;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("smoke")
class ApiSmokeTest {

    @Test
    void shouldReturn200() {
        HttpBinService service = new HttpBinService(new ApiClient(AuthStrategy.none()));
        assertThat(service.status(200).statusCode()).isEqualTo(200);
    }

    @Test
    void shouldReturnIp() {
        HttpBinService service = new HttpBinService(new ApiClient(AuthStrategy.none()));
        String origin = service.ip().jsonPath().getString("origin");
        assertThat(origin).isNotBlank();
    }
}
