package api.config;

import core.config.Env;

public final class ApiSettings {
    private ApiSettings() {}

    public static String baseUrl() {
        return Env.get("API_BASE_URL", "https://httpbin.org");
    }

    public static boolean logRequests() {
        // true para debug local, false en CI por defecto
        return Env.getBool("API_LOG_REQUESTS", false);
    }
}
