package com.pragma.perf.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Configuracion de ambiente (B1). Cada parametro se resuelve, en este orden de prioridad:
 *
 * <ol>
 *   <li>Propiedad del sistema: {@code -Dperf.baseUrl=...}</li>
 *   <li>Variable de entorno: {@code BASE_URL=...}</li>
 *   <li>Archivo del ambiente: {@code environments/<perf.env>.properties} (perf.env por defecto: public)</li>
 *   <li>Valor por defecto del codigo</li>
 * </ol>
 *
 * Asi cambiar URL, usuarios, duracion o perfil no requiere tocar codigo.
 */
public final class EnvConfig {

    private EnvConfig() {}

    private static final String ENV_NAME = System.getProperty("perf.env", valueOrNull(System.getenv("PERF_ENV")));
    private static final Properties FILE = loadEnvironmentFile();

    // --- SUT ---
    public static String envName() {
        return ENV_NAME == null ? "public" : ENV_NAME;
    }

    public static String baseUrl() {
        return get("perf.baseUrl", "BASE_URL", "https://quickpizza.grafana.com");
    }

    // --- Perfil de carga ---
    /** smoke | ramp | constant */
    public static String profile() {
        return get("perf.profile", "PROFILE", "smoke");
    }

    public static int users() {
        return Integer.parseInt(get("perf.users", "USERS", "1"));
    }

    public static int rampSeconds() {
        return Integer.parseInt(get("perf.rampSeconds", "RAMP_SECONDS", "10"));
    }

    /** Usuarios nuevos por segundo (perfil constant). */
    public static double ratePerSecond() {
        return Double.parseDouble(get("perf.ratePerSecond", "RATE_PER_SECOND", "0.5"));
    }

    public static int durationSeconds() {
        return Integer.parseInt(get("perf.durationSeconds", "DURATION_SECONDS", "60"));
    }

    // --- Datos de prueba (B3), rutas relativas a src/gatling/resources ---
    public static String usersFile() {
        return get("perf.data.users", "DATA_USERS", "data/users.csv");
    }

    public static String pizzaPreferencesFile() {
        return get("perf.data.pizzaPreferences", "DATA_PIZZA_PREFERENCES", "data/pizza-preferences.csv");
    }

    // --- SLAs (B5) ---
    public static int slaP95Millis() {
        return Integer.parseInt(get("perf.sla.p95Millis", "SLA_P95_MILLIS", "800"));
    }

    public static double slaMaxFailedPercent() {
        return Double.parseDouble(get("perf.sla.maxFailedPercent", "SLA_MAX_FAILED_PERCENT", "1.0"));
    }

    private static String get(String property, String envVar, String defaultValue) {
        String value = valueOrNull(System.getProperty(property));
        if (value == null) value = valueOrNull(System.getenv(envVar));
        if (value == null) value = valueOrNull(FILE.getProperty(property));
        return value == null ? defaultValue : value;
    }

    private static String valueOrNull(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }

    private static Properties loadEnvironmentFile() {
        Properties props = new Properties();
        String path = "environments/" + envName() + ".properties";
        try (InputStream in = EnvConfig.class.getClassLoader().getResourceAsStream(path)) {
            if (in != null) {
                props.load(in);
            } else if (ENV_NAME != null) {
                throw new IllegalStateException("No existe el archivo de ambiente '" + path
                        + "' (perf.env=" + ENV_NAME + "). Revisa src/gatling/resources/environments/.");
            }
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer el archivo de ambiente '" + path + "'", e);
        }
        return props;
    }
}
