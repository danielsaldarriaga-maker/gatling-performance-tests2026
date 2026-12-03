package com.pragma.perf.config;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

import io.gatling.javaapi.core.Assertion;
import io.gatling.javaapi.core.OpenInjectionStep;
import io.gatling.javaapi.http.HttpProtocolBuilder;
import java.util.List;

/**
 * Piezas comunes a todas las simulaciones: protocolo, perfil de inyeccion (B1) y
 * umbrales SLA (B5). Una simulacion nueva solo elige su flujo.
 */
public final class SimulationSupport {

    private SimulationSupport() {}

    public static HttpProtocolBuilder httpProtocol() {
        return http.baseUrl(EnvConfig.baseUrl())
                .acceptHeader("application/json, text/html")
                .userAgentHeader("gatling-performance-tests");
    }

    /** Perfil de carga elegido con perf.profile: smoke, ramp o constant. */
    public static OpenInjectionStep injection() {
        String profile = EnvConfig.profile().toLowerCase();
        switch (profile) {
            case "smoke":
                return atOnceUsers(1);
            case "ramp":
                return rampUsers(EnvConfig.users()).during(EnvConfig.rampSeconds());
            case "constant":
                return constantUsersPerSec(EnvConfig.ratePerSecond()).during(EnvConfig.durationSeconds());
            default:
                throw new IllegalArgumentException(
                        "perf.profile='" + profile + "' no es valido. Usa: smoke, ramp o constant.");
        }
    }

    /** Si alguno no se cumple, la ejecucion termina con codigo distinto de cero. */
    public static List<Assertion> slaAssertions() {
        return List.of(
                global().failedRequests().percent().lte(Slas.maxFailedPercent()),
                global().responseTime().percentile(95).lt(Slas.p95Millis()));
    }
}
