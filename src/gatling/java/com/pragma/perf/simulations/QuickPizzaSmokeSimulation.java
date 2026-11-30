package com.pragma.perf.simulations;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

import com.pragma.perf.config.EnvConfig;
import com.pragma.perf.config.Slas;
import com.pragma.perf.scenarios.QuickPizzaScenarios;
import io.gatling.javaapi.core.Simulation;
import io.gatling.javaapi.http.HttpProtocolBuilder;

/** Smoke: 1 usuario, valida que el flujo funciona antes de cualquier prueba de carga. */
public class QuickPizzaSmokeSimulation extends Simulation {

    private final HttpProtocolBuilder httpProtocol = http
            .baseUrl(EnvConfig.baseUrl())
            .acceptHeader("application/json, text/html")
            .userAgentHeader("gatling-performance-tests");

    {
        setUp(QuickPizzaScenarios.browse()
                        .injectOpen(atOnceUsers(1))
                        .protocols(httpProtocol))
                .assertions(
                        global().failedRequests().percent().lte(Slas.MAX_FAILED_PERCENT),
                        global().responseTime().percentile(95).lt(Slas.P95_MILLIS));
    }
}
