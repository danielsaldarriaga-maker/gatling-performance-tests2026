package com.pragma.perf.scenarios;

import static io.gatling.javaapi.core.CoreDsl.*;

import com.pragma.perf.config.EnvConfig;
import com.pragma.perf.requests.QuickPizzaRequests;
import io.gatling.javaapi.core.ScenarioBuilder;

/** Flujos de usuario. Cada flujo nuevo reutiliza las peticiones de QuickPizzaRequests (B2). */
public final class QuickPizzaScenarios {

    private QuickPizzaScenarios() {}

    /** Flujo publico, sin autenticacion. */
    public static ScenarioBuilder browse() {
        return scenario("Navegar QuickPizza")
                .exec(QuickPizzaRequests.home())
                .pause(1)
                .exec(QuickPizzaRequests.quotes());
    }

    /** Flujo autenticado: login, pizza segun preferencias y calificacion (datos desde CSV, B3). */
    public static ScenarioBuilder pizzaRating() {
        return scenario("Login, generar y calificar pizza")
                .feed(csv(EnvConfig.usersFile()).circular())
                .feed(csv(EnvConfig.pizzaPreferencesFile()).random())
                .exec(QuickPizzaRequests.login())
                .exitHereIfFailed()
                .pause(1)
                .exec(QuickPizzaRequests.generatePizza())
                .exitHereIfFailed()
                .pause(1)
                .exec(QuickPizzaRequests.ratePizza());
    }
}
