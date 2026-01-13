package core.config;

public final class Env {
    private Env() {}

    public static String get(String key, String defaultValue) {
        String env = System.getenv(key);
        if (env != null && !env.isBlank()) return env;

        String prop = System.getProperty(key);
        if (prop != null && !prop.isBlank()) return prop;

        return defaultValue;
    }

    public static boolean getBool(String key, boolean defaultValue) {
        String v = get(key, String.valueOf(defaultValue));
        return "true".equalsIgnoreCase(v) || "1".equals(v) || "yes".equalsIgnoreCase(v);
    }
}
