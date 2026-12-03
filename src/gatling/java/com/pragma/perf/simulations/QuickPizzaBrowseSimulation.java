package com.pragma.perf.simulations;

import com.pragma.perf.config.SimulationSupport;
import com.pragma.perf.scenarios.QuickPizzaScenarios;
import io.gatling.javaapi.core.Simulation;

/** Flujo publico (sin login). Perfil y SLAs por configuracion: ver environments/README.md. */
public class QuickPizzaBrowseSimulation extends Simulation {
    {
        setUp(QuickPizzaScenarios.browse()
                        .injectOpen(SimulationSupport.injection())
                        .protocols(SimulationSupport.httpProtocol()))
                .assertions(SimulationSupport.slaAssertions());
    }
}
