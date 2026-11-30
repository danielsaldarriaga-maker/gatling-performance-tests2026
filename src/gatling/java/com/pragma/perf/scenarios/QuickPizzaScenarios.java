package com.pragma.perf.scenarios;

import static io.gatling.javaapi.core.CoreDsl.*;

import com.pragma.perf.requests.QuickPizzaRequests;
import io.gatling.javaapi.core.ScenarioBuilder;

public final class QuickPizzaScenarios {

    private QuickPizzaScenarios() {}

    public static ScenarioBuilder browse() {
        return scenario("Navegar QuickPizza")
                .exec(QuickPizzaRequests.home())
                .pause(1)
                .exec(QuickPizzaRequests.quotes());
    }
}
