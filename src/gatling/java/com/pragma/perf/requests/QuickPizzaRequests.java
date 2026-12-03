package com.pragma.perf.requests;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

import io.gatling.javaapi.http.HttpRequestActionBuilder;

/**
 * Peticiones reutilizables contra QuickPizza (B2). Cada metodo es una peticion con sus checks (B5);
 * los flujos las combinan en scenarios/. Los valores dinamicos se correlacionan con saveAs (B4).
 */
public final class QuickPizzaRequests {

    private QuickPizzaRequests() {}

    private static final String JSON = "application/json";

    public static HttpRequestActionBuilder home() {
        return http("Home").get("/").check(status().is(200));
    }

    public static HttpRequestActionBuilder quotes() {
        return http("Obtener quotes")
                .get("/api/quotes")
                .check(status().is(200), jmesPath("quotes").exists());
    }

    /** Requiere en sesion: username, password. Guarda: token. */
    public static HttpRequestActionBuilder login() {
        return http("Login")
                .post("/api/users/token/login")
                .header("Content-Type", JSON)
                .body(ElFileBody("bodies/login.json"))
                .check(status().is(200), jmesPath("token").saveAs("token"));
    }

    /** Requiere en sesion: token y las preferencias del feeder de pizzas. Guarda: pizzaId, pizzaName. */
    public static HttpRequestActionBuilder generatePizza() {
        return http("Generar pizza")
                .post("/api/pizza")
                .header("Content-Type", JSON)
                .header("Authorization", "token #{token}")
                .body(ElFileBody("bodies/pizza-request.json"))
                .check(
                        status().is(200),
                        jmesPath("pizza.id").saveAs("pizzaId"),
                        jmesPath("pizza.name").saveAs("pizzaName"));
    }

    /** Requiere en sesion: token, pizzaId, stars. */
    public static HttpRequestActionBuilder ratePizza() {
        return http("Calificar pizza")
                .post("/api/ratings")
                .header("Content-Type", JSON)
                .header("Authorization", "token #{token}")
                .body(ElFileBody("bodies/rating.json"))
                .check(status().is(201));
    }
}
