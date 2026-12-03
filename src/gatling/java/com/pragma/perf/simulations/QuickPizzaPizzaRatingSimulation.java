package com.pragma.perf.simulations;

import com.pragma.perf.config.SimulationSupport;
import com.pragma.perf.scenarios.QuickPizzaScenarios;
import io.gatling.javaapi.core.Simulation;

/** Flujo autenticado: login, generar pizza y calificarla. Perfil y SLAs por configuracion. */
public class QuickPizzaPizzaRatingSimulation extends Simulation {
    {
        setUp(QuickPizzaScenarios.pizzaRating()
                        .injectOpen(SimulationSupport.injection())
                        .protocols(SimulationSupport.httpProtocol()))
                .assertions(SimulationSupport.slaAssertions());
    }
}
