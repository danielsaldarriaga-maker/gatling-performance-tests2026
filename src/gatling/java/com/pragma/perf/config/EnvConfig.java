package com.pragma.perf.config;

/**
 * Configuracion de ambiente. Todo entra por variables de entorno con un default seguro,
 * para no quemar URLs ni parametros de carga dentro de las simulaciones.
 */
public final class EnvConfig {

    private EnvConfig() {}

    public static String baseUrl() {
        return env("BASE_URL", "https://quickpizza.grafana.com");
    }

    public static int users() {
        return Integer.parseInt(env("USERS", "1"));
    }

    public static int rampSeconds() {
        return Integer.parseInt(env("RAMP_SECONDS", "10"));
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        return (value == null || value.isBlank()) ? defaultValue : value;
    }
}
